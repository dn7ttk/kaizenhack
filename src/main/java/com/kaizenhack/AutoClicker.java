package com.kaizenhack;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Hand;

import java.util.Random;

public class AutoClicker extends Thread {

    private final Random rng = new Random();

    public AutoClicker() {
        setDaemon(true);
        setName("KaizenHack-AutoClicker");
    }

    @Override
    public void run() {
        while (!Thread.interrupted()) {
            try {
                if (!KaizenHackMod.autoClickerEnabled) {
                    Thread.sleep(50);
                    continue;
                }

                MinecraftClient mc = MinecraftClient.getInstance();

                if (mc.player == null || mc.world == null || mc.isPaused()) {
                    Thread.sleep(50);
                    continue;
                }

                if (!mc.options.attackKey.isPressed()) {
                    Thread.sleep(10);
                    continue;
                }

                int cps = KaizenHackMod.minCps
                        + rng.nextInt(KaizenHackMod.maxCps - KaizenHackMod.minCps + 1);
                long delay = Math.max(20, 1000L / cps + (rng.nextInt(31) - 15));

                mc.execute(() -> {
                    if (mc.player == null) return;
                    if (mc.targetedEntity instanceof LivingEntity target) {
                        mc.interactionManager.attackEntity(mc.player, target);
                        mc.player.swingHand(Hand.MAIN_HAND);
                    }
                });

                Thread.sleep(delay);

            } catch (InterruptedException e) {
                break;
            } catch (Exception ignored) {}
        }
    }
}
