package swing.components.ui.config;

import java.awt.Color;

/**
 * <h2>Configuración {@code ColorPalette} — Actividad 6.6.2</h2>
 *
 * <p>Centraliza las constantes de color de la aplicación ({@code PRIMARY},
 * {@code SECONDARY}, {@code BACKGROUND}, {@code TEXT}).</p>
 *
 * @since Java 21
 */
public final class ColorPalette {
    public static final Color PRIMARY = new Color(26, 54, 93);
    public static final Color SECONDARY = new Color(43, 108, 176);
    public static final Color BACKGROUND = new Color(248, 250, 252);
    public static final Color TEXT = new Color(32, 33, 36);

    private ColorPalette() {
    }
}
