package swing.components.app;

import javax.swing.SwingUtilities;
import swing.components.ui.windows.ComponentsDemoWindow;

/**
 * <h2>Actividad 6.6.2 — Componentes personalizados modulares</h2>
 *
 * <p><b>Modalidad:</b> Individual | <b>Nivel:</b> Básico | <b>Tiempo estimado:</b> 25 min</p>
 * <p><b>Relación:</b> Subtema 6.2 (base del Lab 7 — {@code TextField}, {@code Button}, {@code ColorConfig}).</p>
 *
 * <h3>Instrucciones</h3>
 * <ol>
 *   <li>Centraliza los colores en {@code ui.config.ColorPalette}.</li>
 *   <li>Implementa los componentes reutilizables en {@code ui.components}
 *       ({@code CustomTextField}, {@code PrimaryButton}, {@code TitleLabel}).</li>
 *   <li>Ensambla la ventana de prueba en {@code ui.windows.ComponentsDemoWindow}.</li>
 * </ol>
 *
 * @since Java 21
 */
public class ComponentsDemoApp {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ComponentsDemoWindow().setVisible(true));
    }
}
