/**
 * <h2>Actividad 4.6.2 — Memoria de contexto ({@code LinkedList})</h2>
 *
 * <p>
 * <b>Modalidad:</b> Individual | <b>Nivel:</b> Básico-Intermedio | <b>Tiempo
 * estimado:</b> 25 min
 * </p>
 * <p>
 * <b>Relación:</b> Subtema 4.2
 * </p>
 *
 * <h3>Instrucciones</h3>
 * <ol>
 * <li>Implementa {@code ContextMemory} con {@code LinkedList<String>} y límite
 * de 5 mensajes.</li>
 * <li>Inserta 7 mensajes consecutivos, verifica que solo permanecen los 5 más
 * recientes
 * y prueba {@code deshacerUltimo()}.</li>
 * </ol>
 *
 * @since Java 21
 */
public class ContextMemoryMain {

    public static void main(String[] args) {
        var cm = new ContextMemory();

        // Verificar comportamiento con memoria vacía y mensaje inválido
        System.out.println("Contexto inicial: " + cm.mostrarContexto());
        System.out.println("Deshacer en vacío: " + cm.deshacerUltimo());
        System.out.println("Agregar mensaje en blanco: " + cm.agregarMensaje("   "));
        System.out.println("-----------------------------------");

        // Insertar 7 mensajes consecutivos (solo deben permanecer los últimos 5)
        cm.agregarMensaje("Hola");
        cm.agregarMensaje("¿Cómo estás?");
        cm.agregarMensaje("¿Qué haces?");
        cm.agregarMensaje("¿Dónde estás?");
        cm.agregarMensaje("¿Por qué estás aquí?");
        cm.agregarMensaje("¿Qué quieres?");
        cm.agregarMensaje("¿Qué necesitas?");
        System.out.println(cm.mostrarContexto());

        cm.deshacerUltimo();
        System.out.println("-----------------------------------");
        System.out.println(cm.mostrarContexto());
    }
}
