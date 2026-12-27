package tcp.echo.server;

/**
 * <h2>Actividad 7.6.1 — Servidor Eco TCP secuencial</h2>
 *
 * <p><b>Modalidad:</b> Individual | <b>Nivel:</b> Básico | <b>Tiempo estimado:</b> 25 min</p>
 * <p><b>Relación:</b> Subtemas 7.1, 7.2.</p>
 *
 * <h3>Instrucciones</h3>
 * <ol>
 *   <li>Escucha en el puerto {@code 3000} mediante {@code ServerSocket} y atiende a un cliente
 *       a la vez usando {@code BufferedReader} y {@code PrintWriter} dentro de {@code try-with-resources}.</li>
 *   <li>Responde {@code "ECO: <mensaje>"} por cada línea recibida y cierra la sesión al recibir {@code ":quit"}.</li>
 *   <li><b>Diagnóstico:</b> Abre dos instancias simultáneas de {@code EchoClient} para comprobar
 *       cómo el servidor secuencial bloquea al segundo cliente.</li>
 * </ol>
 *
 * @since Java 21
 */
public class EchoServer {

    public static void main(String[] args) {
        // TODO: Implementar solución del servidor Eco TCP (Actividad 7.6.1)
    }
}
