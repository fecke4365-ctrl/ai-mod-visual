package dev.fecke4365.aimodvisual;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

import net.fabricmc.loader.api.FabricLoader;

public final class VisualSettings {
	private static final Path PATH = FabricLoader.getInstance().getConfigDir().resolve("ai-mod-visual.properties");
	private static boolean hudEnabled = true;
	private static boolean particlesEnabled = true;
	private static int fov = 100;

	private VisualSettings() {
	}

	public static void load() {
		Properties properties = new Properties();
		if (Files.exists(PATH)) {
			try (InputStream input = Files.newInputStream(PATH)) {
				properties.load(input);
			} catch (IOException exception) {
				AiModVisualClient.LOGGER.warn("Could not read visual settings", exception);
			}
		}

		hudEnabled = Boolean.parseBoolean(properties.getProperty("hud", "true"));
		particlesEnabled = Boolean.parseBoolean(properties.getProperty("particles", "true"));
		try {
			fov = Math.max(30, Math.min(110, Integer.parseInt(properties.getProperty("fov", "100"))));
		} catch (NumberFormatException exception) {
			fov = 100;
		}
	}

	public static void save() {
		Properties properties = new Properties();
		properties.setProperty("hud", Boolean.toString(hudEnabled));
		properties.setProperty("particles", Boolean.toString(particlesEnabled));
		properties.setProperty("fov", Integer.toString(fov));

		try {
			Files.createDirectories(PATH.getParent());
			try (OutputStream output = Files.newOutputStream(PATH)) {
				properties.store(output, null);
			}
		} catch (IOException exception) {
			AiModVisualClient.LOGGER.warn("Could not save visual settings", exception);
		}
	}

	public static boolean isHudEnabled() {
		return hudEnabled;
	}

	public static void setHudEnabled(boolean enabled) {
		hudEnabled = enabled;
	}

	public static boolean isParticlesEnabled() {
		return particlesEnabled;
	}

	public static void setParticlesEnabled(boolean enabled) {
		particlesEnabled = enabled;
	}

	public static int getFov() {
		return fov;
	}

	public static void setFov(int value) {
		fov = Math.max(30, Math.min(110, value));
	}
}
