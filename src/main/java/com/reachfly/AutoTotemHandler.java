package com.reachfly;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.Items;
import net.minecraft.world.inventory.ContainerInput;
/**
 * Auto Totem - Automatically moves totems of undying to the offhand slot.
 * Scans inventory every second for totems and swaps them in.
 */
public class AutoTotemHandler {

    private static int tickCounter = 0;

    public static void tick(Minecraft client) {
        if (!ModConfig.autoTotemEnabled) return;
        if (client.player == null || client.gameMode == null) return;
        if (client.gui.screen() != null) return;

        tickCounter++;
        if (tickCounter < 20) return; // Check once per second
        tickCounter = 0;

        LocalPlayer player = client.player;

        // Check if offhand already has a totem
        if (player.getOffhandItem().is(Items.TOTEM_OF_UNDYING)) return;

        // Search inventory for totem (slots 9-44 = main inventory + hotbar)
        int syncId = player.containerMenu.containerId;
        for (int i = 9; i < 45; i++) {
            if (player.containerMenu.getSlot(i).getItem().is(Items.TOTEM_OF_UNDYING)) {
                // Pick up totem
                client.gameMode.handleContainerInput(syncId, i, 0, ContainerInput.PICKUP, player);
                // Place in offhand (slot 45)
                client.gameMode.handleContainerInput(syncId, 45, 0, ContainerInput.PICKUP, player);
                // Put whatever was in offhand back
                if (!player.containerMenu.getCarried().isEmpty()) {
                    client.gameMode.handleContainerInput(syncId, i, 0, ContainerInput.PICKUP, player);
                }
                return;
            }
        }
    }
}
