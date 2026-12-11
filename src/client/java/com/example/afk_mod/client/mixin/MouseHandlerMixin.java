package com.example.afk_mod.client.mixin;

import com.example.afk_mod.client.AFKModClient;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.input.MouseButtonInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MouseHandler.class)
abstract class MouseHandlerMixin {
	@Inject(method = "onButton", at = @At("HEAD"), cancellable = true)
	private void afkMod$onButton(long window, MouseButtonInfo button, int action, CallbackInfo ci) {
		Minecraft client = Minecraft.getInstance();
		if (action == InputConstants.PRESS && window == client.getWindow().handle()
			&& AFKModClient.handleMouse(client, button.button())) {
			ci.cancel();
		}
	}
}
