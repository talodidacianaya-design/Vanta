
package fr.vanta;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class VantaCrosshairSelectionScreen extends Screen {

    private final int crosshairIndex;

    public VantaCrosshairSelectionScreen(int crosshairIndex) {
        super(Component.literal("VANTA CROSSHAIR"));
        this.crosshairIndex = crosshairIndex;
    }

    @Override
    protected void init() {
        super.init();

        this.addRenderableWidget(
                Button.builder(
                                Component.literal("APERÇU"),
                                button -> Minecraft.getInstance().setScreenAndShow(
                                        new VantaCrosshairPreviewScreen(crosshairIndex)
                                )
                        )
                        .bounds(this.width / 2 - 100, this.height / 2 + 10, 200, 20)
                        .build()
        );

        this.addRenderableWidget(
                Button.builder(
                                Component.literal("ÉQUIPER"),
                                button -> {
                                    VantaCrosshairConfig.selectedCrosshair = crosshairIndex;
                                    VantaStorage.saveCrosshairSettings();

                                    Minecraft.getInstance().setScreenAndShow(
                                            new VantaCrosshairScreen()
                                    );
                                }
                        )
                        .bounds(this.width / 2 - 100, this.height / 2 + 40, 200, 20)
                        .build()
        );

        this.addRenderableWidget(
                Button.builder(
                                Component.literal("RETOUR"),
                                button -> Minecraft.getInstance().setScreenAndShow(
                                        new VantaCrosshairScreen()
                                )
                        )
                        .bounds(this.width / 2 - 100, this.height / 2 + 70, 200, 20)
                        .build()
        );
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {

        graphics.fill(0, 0, this.width, this.height, 0xFF101820);

        graphics.centeredText(
                this.font,
                Component.literal(
                        "CROSSHAIR : " +
                                VantaCrosshairConfig.CROSSHAIR_NAMES[crosshairIndex]
                ),
                this.width / 2,
                this.height / 2 - 40,
                0xFFFFFFFF
        );

        super.extractRenderState(graphics);
    }
}
