
package fr.vanta;

public class VantaStreamerConfig {

    // Activation générale du Streamer Mode
    public static boolean enabled = false;

    // Options de confidentialité
    public static boolean hideCoordinates = true;
    public static boolean hideServerAddress = true;
    public static boolean hidePlayerNames = true;
    public static boolean hideWaypointNames = true;

    public static void toggle() {
        enabled = !enabled;
    }
}
