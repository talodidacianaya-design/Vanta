
package fr.vanta;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

public class VantaCPSRenderer {

    public static int leftCPS = 0;
    public static int rightCPS = 0;

    public static void initialize() {

        HudElementRegistry.addLast(
                Identifier.fromNamespaceAndPath("vanta", "cps_hud"),
                graphics -> {

                    Minecraft mc = Minecraft.getInstance();

                    if (!VantaCPSConfig.enabled
                            || mc.player == null
                            || mc.gui.hud.isHidden()) {
                        return;
                    }

                    int x = 10;
                    int y = 65;

                    graphics.text(
                            mc.font,
                            "LMB: " + leftCPS,
                            x,
                            y,
                            0xFFFFFFFF,
                            true
                    );

                    graphics.text(
                            mc.font,
                            "RMB: " + rightCPS,
                            x,
                            y + 12,
                            0xFFFFFFFF,
                            true
                    );
                }
        );
    }
}
