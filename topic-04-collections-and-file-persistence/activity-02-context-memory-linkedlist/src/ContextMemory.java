import java.util.LinkedList;

/**
 * <h2>Clase {@code ContextMemory} (Memoria de contexto) — Actividad 4.6.2</h2>
 *
 * <p>
 * Implementa una ventana deslizante respaldada por {@code LinkedList<String>}
 * con capacidad máxima fija ({@code limite = 5}).
 * </p>
 *
 * <h3>Métodos requeridos</h3>
 * <ul>
 * <li>{@code agregarMensaje(String mensaje)}: agrega al final ({@code addLast})
 * y
 * descarta el más antiguo ({@code removeFirst}) si supera el límite.</li>
 * <li>{@code deshacerUltimo()}: elimina el último elemento
 * ({@code removeLast}).</li>
 * <li>{@code mostrarContexto()}: imprime los mensajes activos numerados.</li>
 * </ul>
 *
 * @since Java 21
 */
public class ContextMemory {
    private static final int LIMITE_MENSAJES = 5;

    private final LinkedList<String> memoriaMensajes;

    public ContextMemory() {
        this.memoriaMensajes = new LinkedList<>();
    }

    public boolean agregarMensaje(String mensaje) {
        if (mensaje == null || mensaje.isBlank()) {
            return false;
        }
        this.memoriaMensajes.addLast(mensaje);
        if (this.memoriaMensajes.size() > LIMITE_MENSAJES) {
            this.memoriaMensajes.removeFirst();
        }
        return true;
    }

    public String mostrarContexto() {
        if (memoriaMensajes.isEmpty()) {
            return "No hay mensajes en el contexto.";
        }
        String template = """
                ID: %d,
                Contenido: %s
                """;
        var sb = new StringBuilder();
        int id = 1;
        for (String mensaje : memoriaMensajes) {
            sb.append(String.format(template, id++, mensaje));
        }
        return sb.toString();
    }

    public boolean deshacerUltimo() {
        if (memoriaMensajes.isEmpty()) {
            return false;
        }
        memoriaMensajes.removeLast();
        return true;
    }
}
