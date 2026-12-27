package tcp.advancedchat.server;

/**
 * <h2>Actividad 7.6.6 — Chat avanzado con historial y cliente Swing (Desafío final)</h2>
 *
 * <p><b>Modalidad:</b> Individual o en parejas (Desafío integrador) | <b>Nivel:</b> Integrador | <b>Tiempo estimado:</b> 60 min</p>
 * <p><b>Relación:</b> Integra Temas 4, 6 y 7 (desafío extra del Lab 8).</p>
 *
 * <h3>Instrucciones</h3>
 * <ol>
 *   <li>Implementa {@code model.ChatRoom} con usuarios <i>thread-safe</i> e historial sincronizado
 *       de los últimos 20 mensajes.</li>
 *   <li>Soporta envío automático del historial al hacer {@code :join <sala>}, comandos
 *       {@code :users} y {@code :rooms} ({@code nick = "SERVER"}), y aviso de desconexión.</li>
 *   <li><b>Reto extra (GUI):</b> Conecta {@code ui.SwingChatClientWindow} actualizando el
 *       {@code JTextArea} mediante {@code SwingUtilities.invokeLater(...)}.</li>
 * </ol>
 *
 * @since Java 21
 */
public class AdvancedChatServer {

    public static void main(String[] args) {
        // TODO: Implementar servidor avanzado con Virtual Threads y ConcurrentHashMap<String, ChatRoom>
    }
}
