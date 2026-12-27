package swing.analyzer.app;

import javax.swing.SwingUtilities;
import swing.analyzer.ui.windows.AnalyzerWindow;

/**
 * <h2>Actividad 6.6.5 — Interfaz gráfica para tu analizador IA</h2>
 *
 * <p><b>Modalidad:</b> Individual | <b>Nivel:</b> Intermedio-Avanzado | <b>Tiempo estimado:</b> 35 min</p>
 * <p><b>Relación:</b> Subtemas 6.3, 6.4, 6.5.</p>
 *
 * <h3>Instrucciones</h3>
 * <ol>
 *   <li>Separa el modelo ({@code model.AnalysisResult}) y la lógica ({@code logic.SentimentService})
 *       sin ninguna importación de {@code javax.swing}.</li>
 *   <li>Implementa {@code ui.panels.AnalyzerPanel} con {@code JTextArea} en {@code JScrollPane},
 *       botones {@code "Analizar"} y {@code "Limpiar"}, y color dinámico en el resultado.</li>
 *   <li>Integra el panel en {@code ui.windows.AnalyzerWindow}.</li>
 * </ol>
 *
 * @since Java 21
 */
public class AnalyzerApp {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AnalyzerWindow().setVisible(true));
    }
}
