
package fr.vanta;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class VantaCrosshairPreviewScreen extends Screen {

    private final int crosshairIndex;

    public VantaCrosshairPreviewScreen(int crosshairIndex) {
        super(Component.literal("APERÇU CROSSHAIR"));
        this.crosshairIndex = crosshairIndex;
    }

    @Override
    protected void init() {
        super.init();

        this.addRenderableWidget(
                Button.builder(
                                Component.literal("SORTIR"),
                                button -> Minecraft.getInstance().setScreenAndShow(
                                        new VantaCrosshairSelectionScreen(crosshairIndex)
                                )
                        )
                        .bounds(this.width / 2 - 100, this.height - 35, 200, 20)
                        .build()
        );
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {

        // Fond noir
        graphics.fill(0, 0, this.width, this.height, 0xFF000000);

        // Centre de l'écran
        int centerX = this.width / 2;
        int centerY = this.height / 2;

        // Dessiner le crosshair sélectionné
        drawCrosshair(graphics, centerX, centerY);

        super.extractRenderState(graphics);
    }

    private void drawCrosshair(
            GuiGraphicsExtractor graphics,
            int x,
            int y
    ) {
        int white = 0xFFFFFFFF;

        switch (crosshairIndex) {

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
}
