/**
 * <h2>Actividad 4.6.1 — Monitor de métricas ({@code ArrayList})</h2>
 *
 * <p>
 * <b>Modalidad:</b> Individual | <b>Nivel:</b> Básico | <b>Tiempo estimado:</b>
 * 25 min
 * </p>
 * <p>
 * <b>Relación:</b> Subtemas 4.1, 4.2 (base del Lab 2 — {@code GradeManager}).
 * </p>
 *
 * <h3>Instrucciones</h3>
 * <ol>
 * <li>Implementa {@code TrainingTracker} con un {@code ArrayList<Double>} y sus
 * operaciones
 * de alta, promedio, conteo de exitosas ({@code >= 0.80}) y eliminación segura
 * por índice o valor.</li>
 * <li>Agrega al menos 6 métricas y usa métodos de <i>Sequenced Collections</i>
 * (<b>Java 21</b>):
 * {@code getFirst()}, {@code getLast()} y {@code reversed()}.</li>
 * </ol>
 *
 * @since Java 21
 */
public class TrainingTrackerMain {

    public static void main(String[] args) {
        TrainingTracker tracker = new TrainingTracker();

        // 0. Verificar comportamiento con lista vacía
        System.out.printf("Promedio inicial (lista vacía): %.4f%n", tracker.calcularPromedio());
        tracker.eliminarPorIndice(0);

        // 1. Registrar al menos 6 métricas válidas (accuracy en [0.0, 1.0])
        tracker.agregarMetrica(0.62);
        tracker.agregarMetrica(0.74);
        tracker.agregarMetrica(0.81);
        tracker.agregarMetrica(0.85);
        tracker.agregarMetrica(0.90);
        tracker.agregarMetrica(0.93);

        // Validar rechazo de valores fuera de rango
        tracker.agregarMetrica(1.25);
        tracker.agregarMetrica(-0.10);

        System.out.println("Métricas registradas: " + tracker);
        System.out.printf("Promedio de accuracy: %.4f%n", tracker.calcularPromedio());
        System.out.println("Épocas exitosas (>= 0.80): " + tracker.contarExitosas(0.80));

        // 2. Uso de Sequenced Collections (Java 21): getFirst(), getLast(), reversed()
        System.out.println("\n--- Sequenced Collections (Java 21) ---");
        System.out.println("Primera métrica (getFirst): " + tracker.obtenerPrimera());
        System.out.println("Última métrica (getLast):   " + tracker.obtenerUltima());
        System.out.println("Orden inverso (reversed):   " + tracker.obtenerInvertidas());

        // 3. Eliminación segura por índice y por valor
        System.out.println("\n--- Eliminación segura ---");
        tracker.eliminarPorIndice(0);     // elimina 0.62
        tracker.eliminarPorIndice(99);    // índice fuera de rango
        tracker.eliminarPorValor(0.74);   // elimina 0.74
        tracker.eliminarPorValor(0.50);   // valor inexistente

        System.out.println("Métricas finales: " + tracker);
        System.out.printf("Nuevo promedio: %.4f%n", tracker.calcularPromedio());
        System.out.println("Épocas exitosas (>= 0.80): " + tracker.contarExitosas(0.80));
    }
}
