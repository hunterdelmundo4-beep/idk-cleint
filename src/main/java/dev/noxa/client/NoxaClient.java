package dev.noxa.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public final class NoxaClient implements ClientModInitializer {
    public static final String MOD_ID = "noxa";

    public static boolean hudEnabled = true;
    public static boolean crosshairEnabled = true;
    public static boolean targetHudEnabled = true;
    public static int themeIndex = 0;
    public static String notification = "NOXA CLIENT READY";
    public static long notificationUntil = System.currentTimeMillis() + 3500L;

    private static KeyMapping openMenuKey;

    public static int accentColor() {
        return switch (themeIndex) {
            case 1 -> 0xFFB7D7FF; // ice
            case 2 -> 0xFFFF7777; // rose
            case 3 -> 0xFFB8FFB8; // mint
            default -> 0xFFFFFFFF; // monochrome
        };
    }

    public static void notify(String message) {
        notification = message;
        notificationUntil = System.currentTimeMillis() + 2400L;
    }

    @Override
    public void onInitializeClient() {
        KeyMapping.Category category = KeyMapping.Category.register(
            Identifier.fromNamespaceAndPath(MOD_ID, "main")
        );

        openMenuKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
            "key.noxa.open_menu",
            InputConstants.Type.KEYBOARD,
            InputConstants.KEY_RIGHT_SHIFT,
            category
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.consumeClick()) {
                client.gui.setScreen(new NoxaScreen());
            }
        });

        HudElementRegistry.addLast(
            Identifier.fromNamespaceAndPath(MOD_ID, "client_hud"),
            NoxaHud::render
        );
    }
}
