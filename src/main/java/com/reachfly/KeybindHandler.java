package com.reachfly;

import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.resources.Identifier;
import net.minecraft.client.KeyMapping;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.input.KeyEvent;

public class KeybindHandler {

    private static final KeyMapping.Category CATEGORY = new KeyMapping.Category(Identifier.fromNamespaceAndPath("reachfly", "main"));

    public static KeyMapping toggleReach;
    public static KeyMapping toggleFly;
    public static KeyMapping toggleEsp;
    public static KeyMapping toggleAutoHit;
    public static KeyMapping toggleLowHealthKill;
    public static KeyMapping toggleEatingAssist;
    public static KeyMapping toggleAutoKillWhenLow;
    public static KeyMapping toggleJesus;
    public static KeyMapping toggleAutoElytraSwap;
    public static KeyMapping toggleFlyToCoords;
    public static KeyMapping toggleNoFall;
    public static KeyMapping toggleFullbright;
    public static KeyMapping toggleSpeed;
    public static KeyMapping toggleWalkToCoords;
    public static KeyMapping toggleXray;
    public static KeyMapping toggleKnockback;
    public static KeyMapping toggleAutoTotem;
    public static KeyMapping toggleAutoArmor;
    public static KeyMapping toggleScaffold;
    public static KeyMapping toggleHud;
    public static KeyMapping triggerTeleport;
    public static KeyMapping openConfig;

    public static void register() {
        toggleReach = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.reachfly.toggle_reach",
                Compat.KEYBOARD_TYPE, Compat.key("r"), CATEGORY));

        toggleFly = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.reachfly.toggle_fly",
                Compat.KEYBOARD_TYPE, Compat.key("g"), CATEGORY));

        toggleEsp = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.reachfly.toggle_esp",
                Compat.KEYBOARD_TYPE, Compat.key("x"), CATEGORY));

        toggleAutoHit = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.reachfly.toggle_autohit",
                Compat.KEYBOARD_TYPE, Compat.key("v"), CATEGORY));

        toggleLowHealthKill = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.reachfly.toggle_lowhealthkill",
                Compat.KEYBOARD_TYPE, Compat.key("b"), CATEGORY));

        toggleEatingAssist = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.reachfly.toggle_eating",
                Compat.KEYBOARD_TYPE, Compat.key("n"), CATEGORY));

        toggleAutoKillWhenLow = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.reachfly.toggle_autokilllow",
                Compat.KEYBOARD_TYPE, Compat.key("k"), CATEGORY));

        toggleJesus = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.reachfly.toggle_jesus",
                Compat.KEYBOARD_TYPE, Compat.key("u"), CATEGORY));

        toggleAutoElytraSwap = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.reachfly.toggle_elytraswap",
                Compat.KEYBOARD_TYPE, Compat.key("y"), CATEGORY));

        toggleFlyToCoords = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.reachfly.toggle_flytocoords",
                Compat.KEYBOARD_TYPE, Compat.key("p"), CATEGORY));

        toggleNoFall = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.reachfly.toggle_nofall",
                Compat.KEYBOARD_TYPE, Compat.key("i"), CATEGORY));

        toggleFullbright = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.reachfly.toggle_fullbright",
                Compat.KEYBOARD_TYPE, Compat.key("l"), CATEGORY));

        toggleSpeed = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.reachfly.toggle_speed",
                Compat.KEYBOARD_TYPE, Compat.key("o"), CATEGORY));

        toggleWalkToCoords = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.reachfly.toggle_walktocoords",
                Compat.KEYBOARD_TYPE, Compat.key("semicolon"), CATEGORY));

        toggleXray = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.reachfly.toggle_xray",
                Compat.KEYBOARD_TYPE, Compat.key("z"), CATEGORY));

        toggleKnockback = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.reachfly.toggle_knockback",
                Compat.KEYBOARD_TYPE, Compat.key("j"), CATEGORY));

        toggleAutoTotem = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.reachfly.toggle_autototem",
                Compat.KEYBOARD_TYPE, Compat.key("m"), CATEGORY));

        toggleAutoArmor = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.reachfly.toggle_autoarmor",
                Compat.KEYBOARD_TYPE, Compat.key("comma"), CATEGORY));

        toggleScaffold = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.reachfly.toggle_scaffold",
                Compat.KEYBOARD_TYPE, Compat.key("period"), CATEGORY));

        toggleHud = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.reachfly.toggle_hud",
                Compat.KEYBOARD_TYPE, Compat.key("h"), CATEGORY));

        triggerTeleport = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.reachfly.trigger_teleport",
                Compat.KEYBOARD_TYPE, Compat.key("t"), CATEGORY));

        openConfig = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.reachfly.open_config",
                Compat.KEYBOARD_TYPE, Compat.key("right.shift"), CATEGORY));

        // Apply saved keybind overrides from our cross-version config
        ModConfig.applyKeybinds();
    }

    /** Returns all registered f1sch keybinds for config save/load. */
    public static KeyMapping[] allKeybinds() {
        return new KeyMapping[] {
            toggleReach, toggleFly, toggleEsp, toggleAutoHit, toggleLowHealthKill,
            toggleEatingAssist, toggleAutoKillWhenLow, toggleJesus, toggleAutoElytraSwap,
            toggleFlyToCoords, toggleNoFall, toggleFullbright, toggleSpeed, toggleWalkToCoords,
            toggleXray, toggleKnockback, toggleAutoTotem, toggleAutoArmor, toggleScaffold,
            toggleHud, triggerTeleport, openConfig
        };
    }
}
