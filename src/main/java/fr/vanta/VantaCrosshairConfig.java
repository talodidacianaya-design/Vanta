
package fr.vanta;

public class VantaCrosshairConfig {

    // 0 = Croix
    // 1 = Cercle
    // 2 = Point
    // 3 = Étoile
    // 4 = Carré

    public static int selectedCrosshair = 0;

    public static final String[] CROSSHAIR_NAMES = {
            "Croix",
            "Cercle",
            "Point",
            "Étoile",
            "Carré"
    };

    public static void nextCrosshair() {
        selectedCrosshair++;

        if (selectedCrosshair >= CROSSHAIR_NAMES.length) {
            selectedCrosshair = 0;
        }

        VantaStorage.saveCrosshairSettings();
    }

    public static void previousCrosshair() {
        selectedCrosshair--;

        if (selectedCrosshair < 0) {
            selectedCrosshair = CROSSHAIR_NAMES.length - 1;
        }

        VantaStorage.saveCrosshairSettings();
    }
}
