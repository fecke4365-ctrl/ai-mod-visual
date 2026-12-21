package dev.fecke4365.aimodvisual;

import java.util.function.Consumer;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public class PurpleButton extends AbstractWidget {
	private final Consumer<PurpleButton> action;

	public PurpleButton(int x, int y, int width, int height, Component message, Consumer<PurpleButton> action) {
		super(x, y, width, height, message);
		this.action = action;
	}

	@Override
	protected void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float tickProgress) {
		int color = !active ? 0xFF352A40 : isHoveredOrFocused() ? 0xFF7A3BC0 : 0xFF4B1F6F;
		graphics.fill(getX(), getY(), getRight(), getBottom(), color);
		graphics.outline(getX(), getY(), getWidth(), getHeight(), 0xFFB06CFF);
		graphics.centeredText(Minecraft.getInstance().font, getMessage(), getX() + getWidth() / 2, getY() + getHeight() / 2 - 4, 0xFFF0E0FF);
	}

	@Override
	public void onClick(MouseButtonEvent event, boolean doubled) {
		if (active) {
			action.accept(this);
			playDownSound(Minecraft.getInstance().getSoundManager());
		}
	}

	@Override
	protected void updateWidgetNarration(NarrationElementOutput output) {
		defaultButtonNarrationText(output);
	}
}
