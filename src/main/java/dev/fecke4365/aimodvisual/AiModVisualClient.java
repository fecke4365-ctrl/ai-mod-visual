package dev.fecke4365.aimodvisual;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AiModVisualClient implements ClientModInitializer {
	public static final String MOD_ID = "ai_mod_visual";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitializeClient() {
		LOGGER.info("AI Visual initialized");
	}
}
