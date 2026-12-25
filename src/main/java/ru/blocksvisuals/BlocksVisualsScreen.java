package ru.blocksvisuals;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class BlocksVisualsScreen extends Screen {
    private boolean texturesEnabled = true;
    private int textureStrength = 70;

    public BlocksVisualsScreen() {
        super(Component.literal("Blocks Visuals"));
    }

    @Override
    protected void init() {
        int panelWidth = 300;
        int left = (this.width - panelWidth) / 2;
        int top = (this.height - 210) / 2;

        addRenderableWidget(Button.builder(textureButtonText(), button -> {
            texturesEnabled = !texturesEnabled;
            button.setMessage(textureButtonText());
        }).bounds(left + 24, top + 70, panelWidth - 48, 24).build());

        addRenderableWidget(Button.builder(strengthText(), button -> {
            textureStrength += 10;
            if (textureStrength > 100) textureStrength = 0;
            button.setMessage(strengthText());
        }).bounds(left + 24, top + 108, panelWidth - 48, 24).build());

        addRenderableWidget(Button.builder(Component.literal("Закрыть"), button -> onClose())
                .bounds(left + 24, top + 158, panelWidth - 48, 24).build());
    }

    private Component textureButtonText() {
        return Component.literal("Текстуры: " + (texturesEnabled ? "ВКЛ" : "ВЫКЛ"));
    }

    private Component strengthText() {
        return Component.literal("Сила текстур: " + textureStrength + "%  (нажми, чтобы изменить)");
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        renderBackground(graphics, mouseX, mouseY, delta);
        int panelWidth = 340;
        int panelHeight = 230;
        int left = (this.width - panelWidth) / 2;
        int top = (this.height - panelHeight) / 2;

        graphics.fill(left, top, left + panelWidth, top + panelHeight, 0xEE101A18);
        graphics.fill(left, top, left + panelWidth, top + 3, 0xFF45D483);
        graphics.drawCenteredString(this.font, Component.literal("BLOCKS VISUALS"), this.width / 2, top + 22, 0xFFFFFFFF);
        graphics.drawCenteredString(this.font, Component.literal("Современная панель визуальных настроек"), this.width / 2, top + 43, 0xFF9AB7A8);
        super.render(graphics, mouseX, mouseY, delta);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
