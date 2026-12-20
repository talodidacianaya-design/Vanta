
package fr.vanta;

import net.fabricmc.api.ClientModInitializer;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;

import net.minecraft.resources.Identifier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.components.Button;

public class VantaClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {

        // Charger les paramètres sauvegardés
        VantaStorage.loadSettings();
        VantaStorage.loadStreamerSettings();
        VantaStorage.loadCrosshairSettings();
        VantaStorage.loadThemeSettings();

        // Initialiser les fonctionnalités
        VantaWaypointRenderer.initialize();
        VantaCrosshairRenderer.initialize();
        VantaArmorRenderer.initialize();
        VantaCPSRenderer.initialize();
        VantaCPSTracker.initialize();
        VantaKeystrokesRenderer.initialize();

        // Charger les waypoints quand on rejoint un monde
        ClientPlayConnectionEvents.JOIN.register((handler, sender, client) -> {

            String worldKey = VantaWorldStorage.getWorldKey();

            if (worldKey != null) {
                VantaStorage.loadWaypoints(worldKey);
            }
        });

        // Sauvegarder les waypoints quand on quitte un monde
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> {

            VantaWaypointManager.saveCurrentWorld();
            VantaWaypointManager.WAYPOINTS.clear();
        });

        // HUD VANTA
        HudElementRegistry.addLast(
                Identifier.fromNamespaceAndPath("vanta", "hud"),
                graphics -> {

                    Minecraft mc = Minecraft.getInstance();

                    if (mc.player == null || mc.gui.hud.isHidden()) {
                        return;
                    }

                    int color = VantaConfig.getHudColor();

                    graphics.text(
                            mc.font,
                            "VANTA - HUD ACTIVE",
                            10,
                            10,
                            color,
                            true
                    );

                    graphics.text(
                            mc.font,
                            "FPS: " + mc.getFps(),
                            10,
                            25,
                            color,
                            true
                    );

                    // Masquer les coordonnées en Streamer Mode
                    if (!VantaStreamerConfig.enabled
                            || !VantaStreamerConfig.hideCoordinates) {

                        String coords = String.format(
                                "XYZ: %.1f / %.1f / %.1f",
                                mc.player.getX(),
                                mc.player.getY(),
                                mc.player.getZ()
                        );

                        graphics.text(
                                mc.font,
                                coords,
                                10,
                                40,
                                color,
                                true
                        );
                    }
                }
        );

        // Boutons VANTA dans les menus
        ScreenEvents.AFTER_INIT.register((client, screen, width, height) -> {

            if (screen instanceof TitleScreen || screen instanceof PauseScreen) {

                Screens.getWidgets(screen).add(
                        Button.builder(
                                        net.minecraft.network.chat.Component.literal("VANTA SETTINGS"),
                                        button -> client.gui.setScreen(new VantaSettingsScreen())
                                )
                                .bounds(width / 2 - 100, height - 35, 200, 20)
                                .build()
                );
            }
        });
    }
}
