
package fr.vanta;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.client.Minecraft;

public class VantaCrosshairScreen extends Screen {

    private int selectedPreview = -1;

    private static final String[] CROSSHAIRS = {
            "Croix",
            "Cercle",
            "Point",
            "Étoile",
            "Carré"
    };

    public VantaCrosshairScreen() {
        super(Component.literal("VANTA CROSSHAIR"));
    }

    @Override
    protected void init() {
        super.init();

        int columns = 3;
        int buttonWidth = 100;
        int buttonHeight = 65;
        int gap = 10;

        int totalWidth = columns * buttonWidth + (columns - 1) * gap;
        int startX = (this.width - totalWidth) / 2;
        int startY = this.height / 2 - 100;

        for (int i = 0; i < CROSSHAIRS.length; i++) {

            final int index = i;

            int x = startX + (i % columns) * (buttonWidth + gap);
            int y = startY + (i / columns) * (buttonHeight + gap);

            this.addRenderableWidget(
                    Button.builder(
                                    Component.literal(
                                            CROSSHAIRS[i] +
                                                    (selectedPreview == i ? " ✓" : "")
                                    ),
                                    button -> {
                                        selectedPreview = index;
                                        Minecraft.getInstance().setScreenAndShow(
                                                new VantaCrosshairSelectionScreen(index)
                                        );
                                    }
                            )
                            .bounds(x, y, buttonWidth, buttonHeight)
                            .build()
            );
        }

        this.addRenderableWidget(
                Button.builder(
                                Component.literal("RETOUR"),
                                button -> Minecraft.getInstance().setScreenAndShow(
                                        new VantaSettingsScreen()
                                )
                        )
                        .bounds(this.width / 2 - 100, this.height - 35, 200, 20)
                        .build()
        );
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {

        graphics.fill(0, 0, this.width, this.height, 0xFF101820);

        graphics.centeredText(
                this.font,
                Component.literal("VANTA CROSSHAIR"),
                this.width / 2,
                25,
                0xFFFFFFFF
        );

        super.extractRenderState(graphics);
    }
}
