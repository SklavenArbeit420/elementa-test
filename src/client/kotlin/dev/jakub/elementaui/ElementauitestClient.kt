package dev.jakub.elementaui

import net.fabricmc.api.ClientModInitializer
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper
import net.minecraft.client.KeyMapping
import com.mojang.blaze3d.platform.InputConstants
import org.lwjgl.glfw.GLFW

object ElementauitestClient : ClientModInitializer {
	private val openGuiKeyBinding = KeyMapping(
		"key.elementaui.opengui",
		InputConstants.Type.KEYSYM,
		GLFW.GLFW_KEY_RIGHT_SHIFT,
		KeyMapping.Category.MISC
	)

	override fun onInitializeClient() {
		KeyBindingHelper.registerKeyBinding(openGuiKeyBinding)
		ClientTickEvents.END_CLIENT_TICK.register { client ->
			if (openGuiKeyBinding.consumeClick()) {
				client.setScreen(TestGui())
			}
		}
	}
}