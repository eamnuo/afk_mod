package com.example.afk_mod.client.mixin;

import com.example.afk_mod.client.AFKModClient;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ParticleEngine.class)
abstract class ParticleEngineMixin {
	@Inject(method = "tick", at = @At("HEAD"), cancellable = true)
	private void afkMod$pauseParticles(CallbackInfo ci) {
		if (AFKModClient.isActive()) ci.cancel();
	}

	@Inject(method = {"add", "createTrackingEmitter(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/core/particles/ParticleOptions;I)V"},
		at = @At("HEAD"), cancellable = true)
	private void afkMod$skipNewParticles(CallbackInfo ci) {
		if (AFKModClient.isActive()) ci.cancel();
	}

	@Inject(method = "createParticle", at = @At("HEAD"), cancellable = true)
	private void afkMod$skipParticleCreation(CallbackInfoReturnable<Particle> cir) {
		if (AFKModClient.isActive()) cir.setReturnValue(null);
	}
}
