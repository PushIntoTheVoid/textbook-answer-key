package swing.modelconfig.app;

import javax.swing.SwingUtilities;
import swing.modelconfig.ui.windows.ModelConfigWindow;

/**
 * <h2>Actividad 6.6.3 — Diseño adaptable con <i>Layout Managers</i></h2>
 *
 * <p><b>Modalidad:</b> Individual | <b>Nivel:</b> Básico-Intermedio | <b>Tiempo estimado:</b> 30 min</p>
 * <p><b>Relación:</b> Subtema 6.3.</p>
 *
 * <h3>Instrucciones</h3>
 * <ol>
 *   <li>Separa el modelo de datos ({@code model.ModelConfig}), el panel ({@code ui.panels.ModelConfigPanel})
 *       y la ventana ({@code ui.windows.ModelConfigWindow}).</li>
 *   <li>Construye el diseño <b>sin {@code setLayout(null)}</b> usando {@code BorderLayout},
 *       {@code GridLayout(3, 2, 10, 10)} y {@code FlowLayout(FlowLayout.RIGHT)}.</li>
 *   <li>Implementa {@code "Limpiar"} y {@code "Guardar"} (mostrando resumen en {@code JOptionPane}).</li>
 * </ol>
 *
 * @since Java 21
 */
public class ModelConfigApp {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ModelConfigWindow().setVisible(true));
    }
}
