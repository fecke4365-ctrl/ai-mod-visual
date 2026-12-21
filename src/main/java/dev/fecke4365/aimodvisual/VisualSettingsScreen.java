package dev.fecke4365.aimodvisual;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class VisualSettingsScreen extends Screen {
	public VisualSettingsScreen() {
		super(Minecraft.getInstance(), Minecraft.getInstance().font, Component.literal("AI Visual"));
	}

	@Override
	protected void init() {
		int buttonWidth = 220;
		int x = (width - buttonWidth) / 2;
		int y = height / 2 - 70;

		addRenderableWidget(new PurpleButton(x, y, buttonWidth, 20, toggleLabel("HUD", VisualSettings.isHudEnabled()), button -> {
			VisualSettings.setHudEnabled(!VisualSettings.isHudEnabled());
			VisualSettings.save();
			button.setMessage(toggleLabel("HUD", VisualSettings.isHudEnabled()));
		}));

		addRenderableWidget(new PurpleButton(x, y + 28, buttonWidth, 20, toggleLabel("Purple particles", VisualSettings.isParticlesEnabled()), button -> {
			VisualSettings.setParticlesEnabled(!VisualSettings.isParticlesEnabled());
			VisualSettings.save();
			button.setMessage(toggleLabel("Purple particles", VisualSettings.isParticlesEnabled()));
		}));

		addRenderableWidget(new PurpleButton(x, y + 56, buttonWidth, 20, Component.literal("FOV: " + VisualSettings.getFov()), button -> {
			int current = VisualSettings.getFov();
			int next = current == 100 ? 80 : current == 80 ? 60 : 100;
			VisualSettings.setFov(next);
			VisualSettings.save();
			AiModVisualClient.applyFov();
			button.setMessage(Component.literal("FOV: " + VisualSettings.getFov()));
		}));

		addRenderableWidget(new PurpleButton(x, y + 96, buttonWidth, 20, Component.literal("Close"), button -> VisualSettingsScreen.this.onClose()));
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float tickProgress) {
		graphics.fillGradient(0, 0, width, height, 0xFF120018, 0xFF2B0B3A);
		graphics.fill(0, 0, width, 3, 0xFF8A2BE2);
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float tickProgress) {
		super.extractRenderState(graphics, mouseX, mouseY, tickProgress);
		graphics.centeredText(font, title, width / 2, 24, 0xFFF0D0FF);
		graphics.centeredText(font, Component.literal("F7 or Esc to close"), width / 2, height - 28, 0xFFC0A0D0);
	}

	private static Component toggleLabel(String name, boolean enabled) {
		return Component.literal(name + ": " + (enabled ? "ON" : "OFF"));
	}
}
