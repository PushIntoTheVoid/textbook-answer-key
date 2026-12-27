package tcp.multiroom.server;

/**
 * <h2>Actividad 7.6.5 — Chat multi-sala <i>thread-safe</i> en red local</h2>
 *
 * <p><b>Modalidad:</b> En parejas (Cliente / Servidor) | <b>Nivel:</b> Avanzado | <b>Tiempo estimado:</b> 45 min</p>
 * <p><b>Relación:</b> Subtema 7.5 (corazón del Lab 8 modernizado a Java 21).</p>
 *
 * <h3>Instrucciones</h3>
 * <ol>
 *   <li>Gestiona las salas en {@code RoomManager} usando {@code ConcurrentHashMap} y {@code CopyOnWriteArrayList}.</li>
 *   <li>Procesa {@code :join <sala>}, {@code :quit} y <i>broadcast</i> en {@code ChatClientHandler}.</li>
 *   <li>Despacha cada cliente con <b>Virtual Threads</b> y prueba en red local con al menos 2 clientes.</li>
 * </ol>
 *
 * @since Java 21
 */
public class MultiRoomChatServer {

    public static void main(String[] args) {
        // TODO: Implementar servidor de chat multi-sala con Virtual Threads (Actividad 7.6.5)
    }
}
