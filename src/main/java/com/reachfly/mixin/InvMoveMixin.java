package com.reachfly.mixin;

import com.reachfly.ModConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.ClientInput;
import net.minecraft.world.entity.player.Input;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * InvMove: Allows player movement while inventory/GUI screens are open.
 *
 * ClientInput.tick() normally produces empty movement input while a screen is
 * shown. This re-populates {@code keyPresses} from the live key states at the
 * end of tick() so the player keeps moving, except on the chat screen where
 * the keys should be used for typing.
 */
@Mixin(ClientInput.class)
public abstract class InvMoveMixin {

    @Shadow public Input keyPresses;

    @Inject(method = "tick", at = @At("TAIL"))
    private void reachfly$invMove(CallbackInfo ci) {
        if (!ModConfig.invMoveEnabled) return;

        Minecraft client = Minecraft.getInstance();
        if (client.player == null) return;

        Screen screen = client.gui.screen();
        if (screen == null) return;              // no screen open: vanilla input is fine
        if (screen instanceof ChatScreen) return; // typing in chat: leave input alone

        Options o = client.options;
        boolean forward = o.keyUp.isDown();
        boolean backward = o.keyDown.isDown();
        boolean left = o.keyLeft.isDown();
        boolean right = o.keyRight.isDown();
        boolean jump = o.keyJump.isDown();
        boolean sneak = o.keyShift.isDown();
        boolean sprint = o.keySprint.isDown();

        this.keyPresses = new Input(forward, backward, left, right, jump, sneak, sprint);

        if (sprint && forward) {
            client.player.setSprinting(true);
        }
    }
}
