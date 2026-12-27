package swing.counter.app;

import javax.swing.SwingUtilities;
import swing.counter.ui.CounterWindow;

/**
 * <h2>Actividad 6.6.1 — Primera ventana segura en el EDT</h2>
 *
 * <p><b>Modalidad:</b> Individual | <b>Nivel:</b> Inicial | <b>Tiempo estimado:</b> 20 min</p>
 * <p><b>Relación:</b> Subtemas 6.1, 6.5.</p>
 *
 * <h3>Instrucciones</h3>
 * <ol>
 *   <li>Inicia la interfaz gráfica dentro del <i>Event Dispatch Thread</i> (EDT) mediante
 *       {@code SwingUtilities.invokeLater(...)}.</li>
 *   <li>En {@code CounterWindow}, configura {@code EXIT_ON_CLOSE}, un {@code JPanel} con
 *       {@code BorderLayout(10, 10)}, margen interno, un {@code JLabel} ({@code "Clics: 0"})
 *       y un {@code JButton} ({@code "Incrementar"}).</li>
 *   <li>Registra un {@code ActionListener} usando una <b>expresión lambda</b>.</li>
 *   <li>Llama en orden a {@code pack()}, {@code setLocationRelativeTo(null)} y {@code setVisible(true)}.</li>
 * </ol>
 *
 * @since Java 21
 */
public class CounterApp {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CounterWindow().setVisible(true));
    }
}
