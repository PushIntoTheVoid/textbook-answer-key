package tcp.vthreads.server;

/**
 * <h2>Actividad 7.6.3 — Servidor concurrente con Virtual Threads</h2>
 *
 * <p><b>Modalidad:</b> Individual | <b>Nivel:</b> Intermedio | <b>Tiempo estimado:</b> 30 min</p>
 * <p><b>Relación:</b> Subtema 7.4.</p>
 *
 * <h3>Instrucciones</h3>
 * <ol>
 *   <li>Despacha cada conexión aceptada mediante {@code Executors.newVirtualThreadPerTaskExecutor()}
 *       y {@code ClientHandler implements Runnable}.</li>
 *   <li>Imprime {@code Thread.currentThread().isVirtual()} para confirmar ejecución en hilos virtuales.</li>
 *   <li>Ejecuta {@code LoadTestClient} con 40 clientes concurrentes para medir el tiempo total.</li>
 * </ol>
 *
 * @since Java 21
 */
public class VirtualThreadsServer {

    public static void main(String[] args) {
        // TODO: Implementar servidor TCP con Executors.newVirtualThreadPerTaskExecutor()
    }
}
