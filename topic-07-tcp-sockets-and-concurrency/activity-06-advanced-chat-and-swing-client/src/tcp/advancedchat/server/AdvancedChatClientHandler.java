package tcp.advancedchat.server;

import java.net.Socket;

/**
 * <h2>Manejador {@code AdvancedChatClientHandler} — Actividad 7.6.6</h2>
 *
 * <p>Procesa {@code :join <sala>} (enviando historial), {@code :users}, {@code :rooms},
 * {@code :quit} y avisa {@code "<nick> ha salido del chat"} al desconectarse.</p>
 *
 * @since Java 21
 */
public class AdvancedChatClientHandler implements Runnable {
    private final Socket clientSocket;

    public AdvancedChatClientHandler(Socket clientSocket) {
        this.clientSocket = clientSocket;
    }

    @Override
    public void run() {
        // TODO: Implementar flujo de comandos avanzados y limpieza en finally
    }
}
