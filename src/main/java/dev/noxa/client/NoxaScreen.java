package dev.noxa.client;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class NoxaScreen extends Screen {
    private long openedAt;

    public NoxaScreen() {
        super(Component.literal("NOXA CLIENT"));
    }

    @Override
    protected void init() {
        openedAt = System.currentTimeMillis();
        int center = this.width / 2;
        int top = this.height / 2 - 58;

        this.addRenderableWidget(Button.builder(
            Component.literal("HUD: " + (NoxaClient.hudEnabled ? "ON" : "OFF")),
            button -> {
                NoxaClient.hudEnabled = !NoxaClient.hudEnabled;
                NoxaClient.notify("HUD " + (NoxaClient.hudEnabled ? "ENABLED" : "DISABLED"));
                this.rebuildWidgets();
            }).bounds(center - 105, top, 210, 20).build());

        this.addRenderableWidget(Button.builder(
            Component.literal("CROSSHAIR: " + (NoxaClient.crosshairEnabled ? "ON" : "OFF")),
            button -> {
                NoxaClient.crosshairEnabled = !NoxaClient.crosshairEnabled;
                NoxaClient.notify("CROSSHAIR UPDATED");
                this.rebuildWidgets();
            }).bounds(center - 105, top + 25, 210, 20).build());

        this.addRenderableWidget(Button.builder(
            Component.literal("TARGET HUD: " + (NoxaClient.targetHudEnabled ? "ON" : "OFF")),
            button -> {
                NoxaClient.targetHudEnabled = !NoxaClient.targetHudEnabled;
                NoxaClient.notify("TARGET HUD UPDATED");
                this.rebuildWidgets();
            }).bounds(center - 105, top + 50, 210, 20).build());

        this.addRenderableWidget(Button.builder(
            Component.literal("THEME: " + themeName()),
            button -> {
                NoxaClient.themeIndex = (NoxaClient.themeIndex + 1) % 4;
                NoxaClient.notify("THEME: " + themeName());
                this.rebuildWidgets();
            }).bounds(center - 105, top + 75, 210, 20).build());

        this.addRenderableWidget(Button.builder(
            Component.literal("CLOSE"),
            button -> this.onClose()
        ).bounds(center - 105, top + 105, 210, 20).build());
    }

    private static String themeName() {
        return switch (NoxaClient.themeIndex) {
            case 1 -> "ICE";
            case 2 -> "ROSE";
            case 3 -> "MINT";
            default -> "MONOCHROME";
        };
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        long elapsed = System.currentTimeMillis() - openedAt;
        int slide = (int) Math.max(0, 12 - Math.min(12, elapsed / 18));
        int left = this.width / 2 - 125;
        int top = this.height / 2 - 94 + slide;

        graphics.fill(0, 0, this.width, this.height, 0x99000000);
        graphics.fill(left, top, left + 250, top + 226, 0xF00A0A0A);
        graphics.fill(left, top, left + 250, top + 2, NoxaClient.accentColor());
        graphics.fill(left, top, left + 1, top + 226, 0xFF555555);
        graphics.text(this.font, Component.literal("NOXA"), left + 16, top + 13, NoxaClient.accentColor());
        graphics.text(this.font, Component.literal("CLIENT CONTROL CENTER"), left + 16, top + 29, 0xFFAAAAAA);
        graphics.text(this.font, Component.literal("RIGHT SHIFT  /  TOGGLE MENU"), left + 16, top + 207, 0xFF777777);
        super.extractRenderState(graphics, mouseX, mouseY, partialTick);
    }
}
