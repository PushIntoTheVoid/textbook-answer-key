package tcp.vthreads.server;

import java.net.Socket;

/**
 * <h2>Manejador {@code ClientHandler} — Actividad 7.6.3</h2>
 *
 * <p>Atiende una conexión TCP individual en un hilo virtual, verificando
 * {@code Thread.currentThread().isVirtual()} y cerrando el socket con {@code try-with-resources}.</p>
 *
 * @since Java 21
 */
public class ClientHandler implements Runnable {
    private final Socket clientSocket;

    public ClientHandler(Socket clientSocket) {
        this.clientSocket = clientSocket;
    }

    @Override
    public void run() {
        // TODO: Atender cliente y reportar Thread.currentThread().isVirtual()
    }
}
