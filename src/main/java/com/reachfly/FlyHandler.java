package com.reachfly;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;

/**
 * Handles survival fly logic each tick.
 * Allows flying in survival/adventure mode when enabled.
 */
public class FlyHandler {

    private static boolean wasFlying = false;

    /**
     * Called every client tick to manage fly state and speed.
     */
    public static void tick(Minecraft client) {
        LocalPlayer player = client.player;
        if (player == null) return;

        // Don't override creative mode flight
        if (player.getAbilities().instabuild) return;

        if (ModConfig.flyEnabled) {
            wasFlying = true;

            // Enable flight ability (client-side)
            player.getAbilities().mayfly = true;
            player.getAbilities().setFlyingSpeed(0.05f * ModConfig.flySpeed);

            // In singleplayer/LAN: also set server-side abilities to prevent kick
            setServerFlightAllowed(client, player, true);

            // Prevent fall damage while flying by resetting fall distance
            if (player.getAbilities().flying) {
                player.fallDistance = 0.0f;
            }
        } else {
            // Only disable if we previously enabled it (don't touch spectator/creative)
            if (!player.isSpectator()) {
                if (wasFlying) {
                    wasFlying = false;
                    if (!player.onGround()) {
                        player.sendOverlayMessage(
                            net.minecraft.network.chat.Component.literal("\u00a7c[f1sch] \u00a7eFly disabled! You are falling - brace for landing!"));
                    } else {
                        player.sendOverlayMessage(
                            net.minecraft.network.chat.Component.literal("\u00a7c[f1sch] \u00a7aFly disabled. Safe on the ground."));
                    }

                    // In singleplayer/LAN: disable server-side flight too
                    setServerFlightAllowed(client, player, false);
                }
                player.getAbilities().mayfly = false;
                player.getAbilities().flying = false;
            }
        }
    }

    /**
     * Set allowFlying on the server-side player entity.
     * Only works in singleplayer/LAN where the integrated server is accessible.
     * On dedicated servers, the FeatureSyncPayload handles this instead.
     */
    private static void setServerFlightAllowed(Minecraft client, LocalPlayer player, boolean allowed) {
        MinecraftServer server = client.getSingleplayerServer();
        if (server == null) return; // Dedicated server - handled by server addon

        ServerPlayer serverPlayer = server.getPlayerList().getPlayer(player.getUUID());
        if (serverPlayer == null) return;

        if (allowed) {
            serverPlayer.getAbilities().mayfly = true;
            serverPlayer.getAbilities().setFlyingSpeed(0.05f * ModConfig.flySpeed);
        } else {
            if (!serverPlayer.isCreative() && !serverPlayer.isSpectator()) {
                serverPlayer.getAbilities().mayfly = false;
                serverPlayer.getAbilities().flying = false;
                serverPlayer.getAbilities().setFlyingSpeed(0.05f);
            }
        }
        serverPlayer.onUpdateAbilities();
    }
}
