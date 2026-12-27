package tcp.multiroom.server;

import java.net.Socket;

/**
 * <h2>Manejador {@code ChatClientHandler} — Actividad 7.6.5</h2>
 *
 * <p>Procesa comandos {@code :join <sala>}, {@code :quit} y mensajes normales de un cliente,
 * garantizando limpieza en un bloque {@code finally}.</p>
 *
 * @since Java 21
 */
public class ChatClientHandler implements Runnable {
    private final Socket clientSocket;
    private final RoomManager roomManager;

    public ChatClientHandler(Socket clientSocket, RoomManager roomManager) {
        this.clientSocket = clientSocket;
        this.roomManager = roomManager;
    }

    @Override
    public void run() {
        // TODO: Implementar lectura de PackageData, comandos :join/:quit y cierre en finally
    }
}
