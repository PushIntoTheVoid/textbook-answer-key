package tcp.inference.server;

import java.net.Socket;
import tcp.inference.logic.InferenceService;

/**
 * <h2>Manejador {@code InferenceClientHandler} — Actividad 7.6.4</h2>
 *
 * <p>Recibe objetos {@code PackageData}, delega el análisis a {@code InferenceService}
 * y responde con {@code nick = "MINI-IA"}.</p>
 *
 * @since Java 21
 */
public class InferenceClientHandler implements Runnable {
    private final Socket clientSocket;
    private final InferenceService inferenceService;

    public InferenceClientHandler(Socket clientSocket, InferenceService inferenceService) {
        this.clientSocket = clientSocket;
        this.inferenceService = inferenceService;
    }

    @Override
    public void run() {
        // TODO: Leer PackageData, invocar inferenceService.predict(...) y responder
    }
}
