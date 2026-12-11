package com.example.afk_mod.client.mixin;

import com.example.afk_mod.client.AFKModClient;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ClientLevel.class)
abstract class ClientLevelMixin {
	// Keep passenger traversal so the local player still ticks while riding.
	@WrapWithCondition(method = "tickNonPassenger", at = {
		@At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;commonTick()V"),
		@At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;tick()V")
	})
	private boolean afkMod$tickEntity(Entity entity) {
		return !AFKModClient.isActive() || entity == Minecraft.getInstance().player;
	}

	@WrapWithCondition(method = "tickPassenger", at = {
		@At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;commonTick()V"),
		@At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;rideTick()V")
	})
	private boolean afkMod$tickPassenger(Entity passenger) {
		return !AFKModClient.isActive() || passenger == Minecraft.getInstance().player;
	}
}
