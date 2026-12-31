package dev.noxa.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;

public final class NoxaHud {
    private NoxaHud() {}

    public static void render(GuiGraphicsExtractor graphics, net.minecraft.client.DeltaTracker delta) {
        Minecraft client = Minecraft.getInstance();
        if (!NoxaClient.hudEnabled || client.player == null || client.gui.hud.isHidden()) {
            return;
        }

        int white = NoxaClient.accentColor();
        int panel = 0xA9000000;

        // Compact NOXA status panel.
        graphics.fill(10, 10, 126, 48, panel);
        graphics.fill(10, 10, 12, 48, white);
        graphics.text(client.font, Component.literal("NOXA"), 18, 15, white);
        graphics.text(client.font, Component.literal("FPS " + client.getFps()), 18, 29, 0xFFE8E8E8);

        if (client.player != null) {
            String coords = String.format("XYZ %.0f / %.0f / %.0f",
                client.player.getX(), client.player.getY(), client.player.getZ());
            graphics.text(client.font, Component.literal(coords), 10, 54, 0xFFFFFFFF);
        }

        // Minimal custom crosshair, drawn only while in-world.
        if (NoxaClient.crosshairEnabled && client.gui.screen() == null) {
            int cx = graphics.guiWidth() / 2;
            int cy = graphics.guiHeight() / 2;
            graphics.fill(cx - 7, cy, cx - 2, cy + 1, white);
            graphics.fill(cx + 2, cy, cx + 7, cy + 1, white);
            graphics.fill(cx, cy - 7, cx + 1, cy - 2, white);
            graphics.fill(cx, cy + 2, cx + 1, cy + 7, white);
        }

        // Target card: displays the entity under the crosshair when available.
        if (NoxaClient.targetHudEnabled && client.crosshairPickEntity != null) {
            String target = client.crosshairPickEntity.getName().getString();
            graphics.fill(10, 72, 150, 98, 0xB9000000);
            graphics.fill(10, 72, 12, 98, white);
            graphics.text(client.font, Component.literal("TARGET"), 18, 76, 0xFFAAAAAA);
            graphics.text(client.font, Component.literal(target), 18, 86, 0xFFFFFFFF);
        }

        if (System.currentTimeMillis() < NoxaClient.notificationUntil) {
            String message = NoxaClient.notification;
            int width = client.font.width(message) + 20;
            int x = (graphics.guiWidth() - width) / 2;
            graphics.fill(x, 12, x + width, 34, 0xD9000000);
            graphics.fill(x, 12, x + 2, 34, white);
            graphics.text(client.font, Component.literal(message), x + 10, 19, 0xFFFFFFFF);
        }
    }
}
