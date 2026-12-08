package com.kaizenhack.mixin;

import com.kaizenhack.KaizenHackMod;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Box;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public class HitboxMixin {

    @Inject(method = "getBoundingBox", at = @At("RETURN"), cancellable = true)
    private void expandHitbox(CallbackInfoReturnable<Box> cir) {
        if (!KaizenHackMod.reachEnabled) return;

        net.minecraft.client.MinecraftClient mc = net.minecraft.client.MinecraftClient.getInstance();
        if (mc.player == null) return;
        if ((Object) this == mc.player) return;

        Box original = cir.getReturnValue();
        if (original == null) return;

        cir.setReturnValue(original.expand(KaizenHackMod.hitboxExpand));
    }
}
