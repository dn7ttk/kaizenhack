package com.kaizenhack;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class HudOverlay {

    public static void render(DrawContext ctx) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null)        return;
        if (mc.options.hudHidden)     return;
        if (mc.currentScreen != null) return;

        int x = 5;
        int y = 5;

        int colorAC = KaizenHackMod.autoClickerEnabled ? 0x55FF55 : 0xFF5555;
        ctx.drawTextWithShadow(
            mc.textRenderer,
            "[J] AutoClick: " + (KaizenHackMod.autoClickerEnabled
                ? KaizenHackMod.minCps + "-" + KaizenHackMod.maxCps + " CPS"
                : "OFF"),
            x, y, colorAC
        );

        y += 10;
        int colorR = KaizenHackMod.reachEnabled ? 0x55FF55 : 0xFF5555;
        ctx.drawTextWithShadow(
            mc.textRenderer,
            "[H] Hitbox: " + (KaizenHackMod.reachEnabled
                ? "+" + KaizenHackMod.hitboxExpand
                : "OFF"),
            x, y, colorR
        );
    }
}
