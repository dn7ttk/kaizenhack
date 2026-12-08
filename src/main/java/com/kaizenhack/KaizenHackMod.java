package com.kaizenhack;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class KaizenHackMod implements ClientModInitializer {

    public static double hitboxExpand = 0.3;
    public static int    minCps       = 10;
    public static int    maxCps       = 15;

    public static boolean autoClickerEnabled = false;
    public static boolean reachEnabled       = false;

    private static KeyBinding keyAutoClicker;
    private static KeyBinding keyReach;
    private static AutoClicker autoClicker;

    @Override
    public void onInitializeClient() {
        keyAutoClicker = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.kaizenhack.autoclicker",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_J,
            "KaizenHack"
        ));

        keyReach = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.kaizenhack.reach",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_H,
            "KaizenHack"
        ));

        autoClicker = new AutoClicker();
        autoClicker.start();

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (keyAutoClicker.wasPressed()) autoClickerEnabled = !autoClickerEnabled;
            if (keyReach.wasPressed())       reachEnabled       = !reachEnabled;
        });

        HudRenderCallback.EVENT.register((drawContext, tickCounter) ->
            HudOverlay.render(drawContext)
        );
    }
}
