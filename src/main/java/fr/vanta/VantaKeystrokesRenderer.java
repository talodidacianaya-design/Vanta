package fr.vanta;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

public class VantaKeystrokesRenderer {

    public static void initialize() {

        HudElementRegistry.addLast(
                Identifier.fromNamespaceAndPath("vanta", "keystrokes_hud"),
                graphics -> {

                    Minecraft mc = Minecraft.getInstance();

                    if (!VantaKeystrokesConfig.enabled
                            || mc.player == null
                            || mc.gui.hud.isHidden()) {
                        return;
                    }

                    int x = 20;
                    int y = graphics.guiHeight() - 115;

                    int activeColor = 0xFF2878A8;
                    int inactiveColor = 0xFF183044;
                    int textColor = 0xFFFFFFFF;

                    // Z
                    drawKey(graphics, mc, "Z",
                            x + 24, y, mc.options.keyUp.isDown(),
                            activeColor, inactiveColor, textColor);

                    // Q
                    drawKey(graphics, mc, "Q",
                            x, y + 24, mc.options.keyLeft.isDown(),
                            activeColor, inactiveColor, textColor);

                    // S
                    drawKey(graphics, mc, "S",
                            x + 24, y + 24, mc.options.keyDown.isDown(),
                            activeColor, inactiveColor, textColor);

                    // D
                    drawKey(graphics, mc, "D",
                            x + 48, y + 24, mc.options.keyRight.isDown(),
                            activeColor, inactiveColor, textColor);

                    // ESPACE
                    drawKey(graphics, mc, "SPACE",
                            x, y + 48, mc.options.keyJump.isDown(),
                            activeColor, inactiveColor, textColor);

                    // CLIC GAUCHE
                    drawKey(graphics, mc, "LMB",
                            x, y + 72, mc.options.keyAttack.isDown(),
                            activeColor, inactiveColor, textColor);

                    // CLIC DROIT
                    drawKey(graphics, mc, "RMB",
                            x + 48, y + 72, mc.options.keyUse.isDown(),
                            activeColor, inactiveColor, textColor);
                }
        );
    }

    private static void drawKey(
            net.minecraft.client.gui.GuiGraphicsExtractor graphics,
            Minecraft mc,
            String text,
            int x,
            int y,
            boolean pressed,
            int activeColor,
            int inactiveColor,
            int textColor
    ) {

        int color = pressed ? activeColor : inactiveColor;

        graphics.fill(x, y, x + 44, y + 20, color);

        graphics.centeredText(
                mc.font,
                text,
                x + 22,
                y + 6,
                textColor
        );
    }
}