package com.example.afk_mod.client

import com.mojang.blaze3d.platform.InputConstants
import net.fabricmc.api.ClientModInitializer
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents
import net.minecraft.client.KeyMapping
import net.minecraft.client.Minecraft
import net.minecraft.client.input.KeyEvent

object AFKModClient : ClientModInitializer {
	private var active = false
	private lateinit var toggle: KeyMapping

	@JvmStatic
	fun isActive(): Boolean = active

	override fun onInitializeClient() {
		toggle = KeyMappingHelper.registerKeyMapping(
			KeyMapping("key.afk_mod.toggle", InputConstants.KEY_X, KeyMapping.Category.MULTIPLAYER)
		)

		ClientPlayConnectionEvents.DISCONNECT.register { _, _ -> active = false }
	}

	@JvmStatic
	fun handleKey(client: Minecraft, event: KeyEvent): Boolean =
		toggle.matches(event) && toggleAfk(client)

	@JvmStatic
	fun handleMouse(client: Minecraft, button: Int): Boolean =
		toggle.matches(InputConstants.Type.MOUSE.getOrCreate(button)) && toggleAfk(client)

	private fun toggleAfk(client: Minecraft): Boolean {
		if (!canToggle(client) || (!active && (client.gui.screen() != null || client.gui.overlay() != null))) return false

		active = !active
		return true
	}

	private fun canToggle(client: Minecraft): Boolean =
		!client.hasSingleplayerServer() && client.connection != null && client.level != null && client.player != null
}
