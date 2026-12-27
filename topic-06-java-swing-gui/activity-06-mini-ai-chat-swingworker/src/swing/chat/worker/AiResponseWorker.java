package swing.chat.worker;

import javax.swing.SwingWorker;

/**
 * <h2>Worker {@code AiResponseWorker} — Actividad 6.6.6</h2>
 *
 * <p>Ejecuta la espera simulada (1.5 s) y el llamado a {@code ChatResponseService}
 * en segundo plano ({@code doInBackground}) para no congelar el EDT, y entrega
 * la respuesta al finalizar ({@code done}).</p>
 *
 * @since Java 21
 */
public class AiResponseWorker extends SwingWorker<String, Void> {
    @Override
    protected String doInBackground() throws Exception {
        // TODO: Simular espera de 1.5s y generar respuesta en segundo plano
        return "";
    }

    @Override
    protected void done() {
        // TODO: Actualizar la vista de forma segura en el EDT
    }
}
