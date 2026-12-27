package tcp.protocol.server;

/**
 * <h2>Actividad 7.6.2 — Protocolo de objetos por red ({@code PackageData})</h2>
 *
 * <p><b>Modalidad:</b> Individual | <b>Nivel:</b> Básico-Intermedio | <b>Tiempo estimado:</b> 30 min</p>
 * <p><b>Relación:</b> Subtema 7.3 (base del Lab 8).</p>
 *
 * <h3>Instrucciones</h3>
 * <ol>
 *   <li>Intercambia objetos {@code PackageData} usando {@code ObjectOutputStream} y {@code ObjectInputStream}.</li>
 *   <li>Respeta el orden seguro para evitar <i>deadlock</i>: crea {@code ObjectOutputStream} + {@code flush()}
 *       antes de {@code ObjectInputStream}.</li>
 *   <li>Muestra en consola la salida formateada con hora, IP y usuario:
 *     <pre>{@code
 * [09:15:30] (127.0.0.1) Ana > Hola servidor TCP
 *     }</pre>
 *   </li>
 * </ol>
 *
 * @since Java 21
 */
public class ObjectProtocolServer {

    public static void main(String[] args) {
        // TODO: Implementar servidor de objetos serializados (Actividad 7.6.2)
    }
}
