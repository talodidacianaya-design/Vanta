package fr.vanta;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.resources.Identifier;

public class VantaCrosshairRenderer {

    public static void initialize() {

        HudElementRegistry.replaceElement(
                VanillaHudElements.CROSSHAIR,
                (original) -> graphics -> {
                    int x = graphics.guiWidth() / 2;
                    int y = graphics.guiHeight() / 2;

                    int white = 0xFFFFFFFF;

                    switch (VantaCrosshairConfig.selectedCrosshair) {

                        case 0:
                            // CROIX
                            graphics.fill(x - 1, y - 8, x + 2, y + 9, white);
                            graphics.fill(x - 8, y - 1, x + 9, y + 2, white);
                            break;

                        case 1:
                            // CERCLE
                            graphics.fill(x - 5, y - 5, x + 6, y - 4, white);
                            graphics.fill(x - 5, y + 4, x + 6, y + 5, white);
                            graphics.fill(x - 5, y - 4, x - 4, y + 5, white);
                            graphics.fill(x + 5, y - 4, x + 6, y + 5, white);
                            break;

                        case 2:
                            // POINT
                            graphics.fill(x - 2, y - 2, x + 3, y + 3, white);
                            break;

                        case 3:
                            // ÉTOILE
                            graphics.fill(x - 1, y - 8, x + 2, y + 9, white);
                            graphics.fill(x - 8, y - 1, x + 9, y + 2, white);
                            graphics.fill(x - 5, y - 5, x - 2, y - 2, white);
                            graphics.fill(x + 2, y + 2, x + 5, y + 5, white);
                            graphics.fill(x + 2, y - 5, x + 5, y - 2, white);
                            graphics.fill(x - 5, y + 2, x - 2, y + 5, white);
                            break;

                        case 4:
                            // CARRÉ
                            graphics.fill(x - 5, y - 5, x + 6, y - 4, white);
                            graphics.fill(x - 5, y + 4, x + 6, y + 5, white);
                            graphics.fill(x - 5, y - 4, x - 4, y + 5, white);
                            graphics.fill(x + 5, y - 4, x + 6, y + 5, white);
                            break;
                    }
                }
        );
    }
}