package swing.chat.app;

import javax.swing.SwingUtilities;
import swing.chat.ui.windows.ChatWindow;

/**
 * <h2>Actividad 6.6.6 — Mini-Chat IA sin bloqueo con {@code SwingWorker} (Desafío)</h2>
 *
 * <p><b>Modalidad:</b> Individual (Desafío) | <b>Nivel:</b> Integrador | <b>Tiempo estimado:</b> 45 min</p>
 * <p><b>Relación:</b> Integra subtemas 6.1–6.5.</p>
 *
 * <h3>Instrucciones</h3>
 * <ol>
 *   <li>Separa {@code model.ChatMessage}, {@code logic.ChatResponseService},
 *       {@code worker.AiResponseWorker}, {@code ui.panels.ChatPanel} y {@code ui.windows.ChatWindow}.</li>
 *   <li>Al enviar un mensaje, deshabilita el botón, activa {@code JProgressBar} indeterminada
 *       y ejecuta {@code AiResponseWorker} en segundo plano (1.5 s).</li>
 *   <li>Actualiza el historial y rehabilita controles en {@code done()} sin congelar la ventana.</li>
 * </ol>
 *
 * @since Java 21
 */
public class MiniAiChatApp {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ChatWindow().setVisible(true));
    }
}
