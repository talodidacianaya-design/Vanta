
package fr.vanta;

public class VantaConfig {

    public static final int[] HUD_COLORS = {
            0xFF55FFFF, // Cyan
            0xFFAA55FF, // Violet
            0xFFFF5555, // Rouge
            0xFF55FF55, // Vert
            0xFFFFFFFF  // Blanc
    };

    public static int currentColorIndex = 0;

    public static int getHudColor() {
        return HUD_COLORS[currentColorIndex];
    }

    public static void nextHudColor() {
        currentColorIndex++;

        if (currentColorIndex >= HUD_COLORS.length) {
            currentColorIndex = 0;
        }
    }
}
