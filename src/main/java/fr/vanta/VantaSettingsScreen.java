
package fr.vanta;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.Minecraft;

public class VantaSettingsScreen extends Screen {

    private static final int BUTTON_WIDTH = 200;
    private static final int BUTTON_HEIGHT = 24;
    private static final int GAP_X = 10;
    private static final int GAP_Y = 10;

    public VantaSettingsScreen() {
        super(Component.literal("VANTA SETTINGS"));
    }

    private int buttonX(int column) {
        int totalWidth = BUTTON_WIDTH * 2 + GAP_X;
        int startX = (this.width - totalWidth) / 2;
        return startX + column * (BUTTON_WIDTH + GAP_X);
    }

    private int buttonY(int row) {
        int totalHeight = BUTTON_HEIGHT * 4 + GAP_Y * 3;
        int startY = (this.height - totalHeight) / 2 - 10;
        return startY + row * (BUTTON_HEIGHT + GAP_Y);
    }

    @Override
    protected void init() {
        super.init();

        this.addRenderableWidget(
                Button.builder(
                        Component.literal("COULEUR HUD"),
                        button -> {
                            VantaConfig.nextHudColor();
                            VantaStorage.saveSettings();
                        }
                ).bounds(buttonX(0), buttonY(0),
                        BUTTON_WIDTH, BUTTON_HEIGHT).build()
        );

        this.addRenderableWidget(
                Button.builder(
                        Component.literal("VANTA WAYPOINTS"),
                        button -> Minecraft.getInstance().setScreenAndShow(
                                new VantaWaypointScreen()
                        )
                ).bounds(buttonX(1), buttonY(0),
                        BUTTON_WIDTH, BUTTON_HEIGHT).build()
        );

        this.addRenderableWidget(
                Button.builder(
                        Component.literal(
                                "STREAMER : " +
                                        (VantaStreamerConfig.enabled ? "ON" : "OFF")
                        ),
                        button -> {
                            VantaStreamerConfig.toggle();
                            VantaStorage.saveStreamerSettings();
                            Minecraft.getInstance().setScreenAndShow(
                                    new VantaSettingsScreen()
                            );
                        }
                ).bounds(buttonX(0), buttonY(1),
                        BUTTON_WIDTH, BUTTON_HEIGHT).build()
        );

        this.addRenderableWidget(
                Button.builder(
                        Component.literal(
                                "MODE SOMBRE : " +
                                        (VantaThemeConfig.darkMode ? "ON" : "OFF")
                        ),
                        button -> {
                            VantaThemeConfig.toggle();
                            VantaStorage.saveThemeSettings();
                            Minecraft.getInstance().setScreenAndShow(
                                    new VantaSettingsScreen()
                            );
                        }
                ).bounds(buttonX(1), buttonY(1),
                        BUTTON_WIDTH, BUTTON_HEIGHT).build()
        );

        this.addRenderableWidget(
                Button.builder(
                        Component.literal("VANTA CROSSHAIR"),
                        button -> Minecraft.getInstance().setScreenAndShow(
                                new VantaCrosshairScreen()
                        )
                ).bounds(buttonX(0), buttonY(2),
                        BUTTON_WIDTH, BUTTON_HEIGHT).build()
        );

        this.addRenderableWidget(
                Button.builder(
                        Component.literal(
                                "ARMOR HUD : " +
                                        (VantaArmorConfig.enabled ? "ON" : "OFF")
                        ),
                        button -> {
                            VantaArmorConfig.toggle();
                            Minecraft.getInstance().setScreenAndShow(
                                    new VantaSettingsScreen()
                            );
                        }
                ).bounds(buttonX(1), buttonY(2),
                        BUTTON_WIDTH, BUTTON_HEIGHT).build()
        );

        this.addRenderableWidget(
                Button.builder(
                        Component.literal(
                                "CPS : " +
                                        (VantaCPSConfig.enabled ? "ON" : "OFF")
                        ),
                        button -> {
                            VantaCPSConfig.toggle();
                            Minecraft.getInstance().setScreenAndShow(
                                    new VantaSettingsScreen()
                            );
                        }
                ).bounds(buttonX(0), buttonY(3),
                        BUTTON_WIDTH, BUTTON_HEIGHT).build()
        );

        this.addRenderableWidget(
                Button.builder(
                        Component.literal(
                                "KEYSTROKES : " +
                                        (VantaKeystrokesConfig.enabled ? "ON" : "OFF")
                        ),
                        button -> {
                            VantaKeystrokesConfig.toggle();
                            Minecraft.getInstance().setScreenAndShow(
                                    new VantaSettingsScreen()
                            );
                        }
                ).bounds(buttonX(1), buttonY(3),
                        BUTTON_WIDTH, BUTTON_HEIGHT).build()
        );

        this.addRenderableWidget(
                Button.builder(
                                Component.literal("RETOUR AU MENU PRINCIPAL"),
                                button -> Minecraft.getInstance().disconnect(
                                        new TitleScreen(),
                                        false
                                )
                        )
                        .bounds(
                                this.width / 2 - 150,
                                this.height - 40,
                                300,
                                25
                        )
                        .build()
        );
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {

        if (VantaThemeConfig.darkMode) {
            graphics.fill(
                    0, 0,
                    this.width, this.height,
                    VantaThemeConfig.BACKGROUND_COLOR
            );
        }

        super.extractRenderState(graphics);

        if (VantaThemeConfig.darkMode) {

            String[] labels = {
                    "COULEUR HUD",
                    "VANTA WAYPOINTS",
                    "STREAMER : " + (VantaStreamerConfig.enabled ? "ON" : "OFF"),
                    "MODE SOMBRE : " + (VantaThemeConfig.darkMode ? "ON" : "OFF"),
                    "VANTA CROSSHAIR",
                    "ARMOR HUD : " + (VantaArmorConfig.enabled ? "ON" : "OFF"),
                    "CPS : " + (VantaCPSConfig.enabled ? "ON" : "OFF"),
                    "KEYSTROKES : " + (VantaKeystrokesConfig.enabled ? "ON" : "OFF")
            };

            for (int i = 0; i < labels.length; i++) {
                drawNightButton(
                        graphics,
                        buttonX(i % 2),
                        buttonY(i / 2),
                        labels[i],
                        BUTTON_WIDTH,
                        BUTTON_HEIGHT
                );
            }

            drawNightButton(
                    graphics,
                    this.width / 2 - 150,
                    this.height - 40,
                    "RETOUR AU MENU PRINCIPAL",
                    300,
                    25
            );
        }
    }

    private void drawNightButton(
            GuiGraphicsExtractor graphics,
            int x,
            int y,
            String label,
            int width,
            int height
    ) {

        graphics.fill(
                x, y,
                x + width,
                y + height,
                VantaThemeConfig.BUTTON_COLOR
        );

        graphics.centeredText(
                this.font,
                Component.literal(label),
                x + width / 2,
                y + (height - 9) / 2,
                VantaThemeConfig.TEXT_COLOR
        );
    }
}
