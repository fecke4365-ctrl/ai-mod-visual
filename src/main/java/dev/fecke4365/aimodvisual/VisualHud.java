package dev.fecke4365.aimodvisual;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.core.BlockPos;

public final class VisualHud {
	private VisualHud() {
	}

	public static void render(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker) {
		Minecraft client = Minecraft.getInstance();
		if (!VisualSettings.isHudEnabled() || client.player == null || client.gui.hud.isHidden()) {
			return;
		}

		BlockPos position = client.player.blockPosition();
		graphics.fill(8, 8, 228, 64, 0xCC160020);
		graphics.outline(8, 8, 220, 56, 0xFF8A2BE2);
		graphics.text(client.font, "AI Visual", 14, 13, 0xFFF0D0FF);
		graphics.text(client.font, "FPS: " + client.getFps(), 14, 28, 0xFFE0C0F0);
		graphics.text(client.font, "XYZ: " + position.getX() + " " + position.getY() + " " + position.getZ(), 14, 42, 0xFFE0C0F0);
	}
}
