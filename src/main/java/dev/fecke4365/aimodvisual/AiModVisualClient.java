package dev.fecke4365.aimodvisual;

import com.mojang.blaze3d.platform.InputConstants;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.Identifier;

import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AiModVisualClient implements ClientModInitializer {
	public static final String MOD_ID = "ai_mod_visual";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	private static KeyMapping settingsKey;

	@Override
	public void onInitializeClient() {
		VisualSettings.load();
		settingsKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
			"key.ai_mod_visual.settings",
			InputConstants.Type.KEYSYM,
			GLFW.GLFW_KEY_F7,
			KeyMapping.Category.MISC
		));

		HudElementRegistry.addLast(Identifier.fromNamespaceAndPath(MOD_ID, "info"), VisualHud::render);
		ClientTickEvents.END_CLIENT_TICK.register(AiModVisualClient::onEndTick);
		applyFov();
		LOGGER.info("AI Visual initialized");
	}

	private static void onEndTick(Minecraft client) {
		while (settingsKey.consumeClick()) {
			if (client.gui.screen() instanceof VisualSettingsScreen) {
				client.gui.setScreen(null);
			} else {
				client.gui.setScreen(new VisualSettingsScreen());
			}
		}

		if (VisualSettings.isParticlesEnabled() && client.player != null && client.level != null) {
			spawnParticles(client);
		}
	}

	private static void spawnParticles(Minecraft client) {
		for (int index = 0; index < 2; index++) {
			double angle = client.player.getRandom().nextDouble() * Math.PI * 2;
			double radius = 0.4 + client.player.getRandom().nextDouble() * 0.3;
			double x = client.player.getX() + Math.cos(angle) * radius;
			double y = client.player.getY() + 0.2 + client.player.getRandom().nextDouble() * 1.6;
			double z = client.player.getZ() + Math.sin(angle) * radius;
			client.level.addParticle(ParticleTypes.PORTAL, x, y, z, 0, 0.01, 0);
		}
	}

	public static void applyFov() {
		Minecraft client = Minecraft.getInstance();
		if (client.options != null) {
			client.options.fov().set(VisualSettings.getFov());
		}
	}
}
