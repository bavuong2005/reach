package com.reachfly;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/**
 * Small compatibility shim for the handful of Minecraft APIs that differ
 * between 26.2 and 26.3, so a single build runs on both versions.
 *
 *  - Keyboard input type: 26.2 calls it {@code InputConstants.Type.KEYSYM};
 *    26.3 renamed it to {@code KEYBOARD}.
 *  - Swing animation: 26.2 has {@code LivingEntity.swing(InteractionHand)};
 *    26.3 replaced it with {@code swing(InteractionHand, SwingAnimation, boolean)}.
 *
 * Everything here is resolved reflectively by official (Mojang) names, which is
 * the namespace mods run in on 26.x, so it binds correctly on either version.
 */
public final class Compat {

    private Compat() {}

    /** The keyboard key type ({@code KEYSYM} on 26.2, {@code KEYBOARD} on 26.3). */
    public static final InputConstants.Type KEYBOARD_TYPE = resolveKeyboardType();

    /**
     * GLFW keyboard key code for a Minecraft key name (e.g. "r", "semicolon",
     * "right.shift"). Resolved through Minecraft's own {@code InputConstants}
     * so the mod does not need the LWJGL GLFW classes on its compile classpath
     * (they are not exposed on 26.3).
     */
    public static int key(String name) {
        return InputConstants.getKey("key.keyboard." + name).getValue();
    }

    private static InputConstants.Type resolveKeyboardType() {
        for (String name : new String[] {"KEYSYM", "KEYBOARD"}) {
            try {
                return InputConstants.Type.valueOf(name);
            } catch (IllegalArgumentException ignored) {
                // try the next name
            }
        }
        return InputConstants.Type.values()[0];
    }

    private static boolean swingInit = false;
    private static Method swingSimple;   // 26.2: swing(InteractionHand)
    private static Method swingAnimated; // 26.3: swing(InteractionHand, SwingAnimation, boolean)
    private static Object swingDefault;  // 26.3: SwingAnimation.DEFAULT

    /** Plays the hand-swing animation on either 26.2 or 26.3. */
    public static void swing(LivingEntity entity, InteractionHand hand) {
        if (entity == null) return;
        if (!swingInit) initSwing();
        try {
            if (swingSimple != null) {
                swingSimple.invoke(entity, hand);
            } else if (swingAnimated != null) {
                swingAnimated.invoke(entity, hand, swingDefault, false);
            }
        } catch (ReflectiveOperationException ignored) {
            // Swing is cosmetic; never fail the caller over it.
        }
    }

    private static synchronized void initSwing() {
        if (swingInit) return;
        try {
            swingSimple = LivingEntity.class.getMethod("swing", InteractionHand.class);
        } catch (NoSuchMethodException e) {
            try {
                Class<?> swingAnim = Class.forName("net.minecraft.world.item.component.SwingAnimation");
                swingDefault = swingAnim.getField("DEFAULT").get(null);
                swingAnimated = LivingEntity.class.getMethod(
                        "swing", InteractionHand.class, swingAnim, boolean.class);
            } catch (ReflectiveOperationException ignored) {
                // Neither form found; swing() becomes a no-op.
            }
        }
        swingInit = true;
    }

    /**
     * True if the item is an axe. 26.3 removed the dedicated {@code AxeItem}
     * class (tools became data-driven), so match on the registry id, which
     * works the same on 26.2 and 26.3.
     */
    public static boolean isAxe(Item item) {
        if (item == null) return false;
        Identifier id = BuiltInRegistries.ITEM.getKey(item);
        return id != null && id.getPath().endsWith("_axe");
    }

    private static boolean swingFieldInit = false;
    private static Field swingingField; // 26.2: LivingEntity.swinging

    /**
     * Suppresses or sets the swing flag (used by NoSwing). 26.2 exposes a
     * public {@code swinging} field; 26.3 reworked the swing system and no
     * longer has it, in which case this is a best-effort no-op.
     */
    public static void setSwinging(LivingEntity entity, boolean value) {
        if (entity == null) return;
        if (!swingFieldInit) {
            try {
                swingingField = LivingEntity.class.getField("swinging");
            } catch (NoSuchFieldException ignored) {
                // 26.3: no public swinging field.
            }
            swingFieldInit = true;
        }
        if (swingingField != null) {
            try {
                swingingField.setBoolean(entity, value);
            } catch (IllegalAccessException ignored) {
            }
        }
    }
}
