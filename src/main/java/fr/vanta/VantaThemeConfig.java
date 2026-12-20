
package fr.vanta;

public class VantaThemeConfig {

    public static boolean darkMode = true;

    public static final int BACKGROUND_COLOR = 0xFF101820;
    public static final int BUTTON_COLOR = 0xFF183044;
    public static final int TEXT_COLOR = 0xFFFFFFFF;
    public static final int HIGHLIGHT_COLOR = 0xFF2878A8;
    public static final int SLOT_COLOR = 0xFF142536;
    public static final int SLOT_BORDER_COLOR = 0xFF31516B;

    public static void toggle() {
        darkMode = !darkMode;
    }
}
