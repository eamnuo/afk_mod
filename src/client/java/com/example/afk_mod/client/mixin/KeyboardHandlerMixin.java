package com.example.afk_mod.client.mixin;

import com.example.afk_mod.client.AFKModClient;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.input.KeyEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardHandler.class)
abstract class KeyboardHandlerMixin {
	@Inject(method = "keyPress", at = @At("HEAD"), cancellable = true)
	private void afkMod$onKey(long window, int action, KeyEvent event, CallbackInfo ci) {
		Minecraft client = Minecraft.getInstance();
		if (action == InputConstants.PRESS && window == client.getWindow().handle()
			&& AFKModClient.handleKey(client, event)) {
			ci.cancel();
		}
	}
}
