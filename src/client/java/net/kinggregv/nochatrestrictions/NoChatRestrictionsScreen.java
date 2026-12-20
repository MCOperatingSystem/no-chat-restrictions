package net.kinggregv.nochatrestrictions;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.components.MultiLineTextWidget;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/** No Chat Restrictions' settings, from Mod Menu. */
public final class NoChatRestrictionsScreen extends Screen {
	private final Screen parent;

	public NoChatRestrictionsScreen(Screen parent) {
		super(Component.translatable("nochatrestrictions.title"));
		this.parent = parent;
	}

	@Override
	protected void init() {
		int w = 310;
		int left = (width - w) / 2;
		int y = height / 2 - 60;
		int titleWidth = font.width(getTitle());
		addRenderableWidget(new StringWidget((width - titleWidth) / 2, y, titleWidth, 12, getTitle(), font));
		addRenderableWidget(CycleButton.onOffBuilder(NoChatRestrictions.multiplayer())
			.create(left, y + 20, w, 20, Component.translatable("nochatrestrictions.option.multiplayer"),
				(b, v) -> NoChatRestrictions.set(v, NoChatRestrictions.chat())));
		addRenderableWidget(CycleButton.onOffBuilder(NoChatRestrictions.chat())
			.create(left, y + 42, w, 20, Component.translatable("nochatrestrictions.option.chat"),
				(b, v) -> NoChatRestrictions.set(NoChatRestrictions.multiplayer(), v)));
		MultiLineTextWidget explain = new MultiLineTextWidget(Component.translatable("nochatrestrictions.explain"), font);
		explain.setMaxWidth(w);
		explain.setPosition(left, y + 70);
		addRenderableWidget(explain);
		addRenderableWidget(Button.builder(Component.translatable("gui.done"), b -> onClose())
			.bounds(left, y + 115, w, 20).build());
	}

	@Override
	public void onClose() {
		if (minecraft != null) NoChatRestrictions.setScreen(minecraft, parent);
	}
}
