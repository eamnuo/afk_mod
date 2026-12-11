package com.example.afk_mod.client.mixin;

import com.example.afk_mod.client.AFKModClient;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.mojang.renderpearl.api.device.GpuSurface;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
abstract class MinecraftMixin {
	@Unique
	private boolean afkMod$skipRender;

	@Inject(method = "renderFrame", at = @At("HEAD"))
	private void afkMod$beginFrame(boolean tick, CallbackInfo ci) {
		// Use the same decision for surface acquisition, extraction, and rendering.
		afkMod$skipRender = AFKModClient.isActive();
	}

	@WrapWithCondition(method = "renderFrame", at = @At(value = "INVOKE",
		target = "Lcom/mojang/renderpearl/api/device/GpuSurface;acquireNextTexture()V"))
	private boolean afkMod$acquireSurface(GpuSurface surface) {
		return !afkMod$skipRender;
	}

	@WrapWithCondition(method = "renderFrame", at = @At(value = "INVOKE",
		target = "Lnet/minecraft/client/renderer/GameRenderer;extract(Lnet/minecraft/client/DeltaTracker;Z)V"))
	private boolean afkMod$extractFrame(GameRenderer renderer, DeltaTracker delta, boolean tick) {
		return !afkMod$skipRender;
	}

	@WrapWithCondition(method = "renderFrame", at = @At(value = "INVOKE",
		target = "Lnet/minecraft/client/renderer/GameRenderer;render()V"))
	private boolean afkMod$renderFrame(GameRenderer renderer) {
		return !afkMod$skipRender;
	}

	@ModifyExpressionValue(method = "renderFrame", at = @At(value = "INVOKE",
		target = "Lcom/mojang/blaze3d/platform/FramerateLimitTracker;getFramerateLimit()I"))
	private int afkMod$limitFrameRate(int limit) {
		return afkMod$skipRender ? Math.min(limit, 30) : limit;
	}
}
