import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * <h2>Clase {@code TrainingTracker} (Monitor de entrenamiento) — Actividad
 * 4.6.1</h2>
 *
 * <p>
 * Encapsula un {@code ArrayList<Double>} para registrar métricas de precisión
 * (<i>accuracy</i> en {@code [0.0, 1.0]}) por época.
 * </p>
 *
 * <h3>Métodos requeridos</h3>
 * <ul>
 * <li>{@code agregarMetrica(Double valor)} con validación en
 * {@code [0.0, 1.0]}.</li>
 * <li>{@code calcularPromedio()} (retorna {@code 0.0} si está vacía).</li>
 * <li>{@code contarExitosas(double umbral)} (métricas {@code >= 0.80}).</li>
 * <li>{@code eliminarPorIndice(int indice)} y
 * {@code eliminarPorValor(Double valor)}.</li>
 * </ul>
 *
 * @since Java 21
 */
public class TrainingTracker {
    private final ArrayList<Double> metricas;

    public TrainingTracker() {
        this.metricas = new ArrayList<>();
    }

    public boolean agregarMetrica(Double valor) {
        if (valor != null && valor >= 0.0 && valor <= 1.0) {
            this.metricas.add(valor);
            return true;
        }
        System.err.println("Error: El valor de la métrica debe estar entre 0.0 y 1.0 (recibido: " + valor + ").");
        return false;
    }

    public double calcularPromedio() {
        if (metricas.isEmpty()) {
            return 0.0;
        }
        double suma = 0.0;
        for (double metrica : metricas) {
            suma += metrica;
        }

        // Nota didáctica (alternativa con Streams):
        // return metricas.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);

        return suma / metricas.size();
    }

    public int contarExitosas(double umbral) {
        int contador = 0;
        for (double metrica : metricas) {
            if (metrica >= umbral) {
                contador++;
            }
        }

        // Nota didáctica (alternativa con Streams):
        // return (int) metricas.stream().filter(x -> x >= umbral).count();

        return contador;
    }

    public boolean eliminarPorIndice(int indice) {
        if (metricas.isEmpty()) {
            System.err.println("Error: No hay métricas registradas para eliminar.");
            return false;
        }
        if (indice >= 0 && indice < metricas.size()) {
            metricas.remove(indice);
            return true;
        }
        System.err.println("Error: El índice " + indice + " está fuera del rango [0, " + (metricas.size() - 1) + "].");
        return false;
    }

    public boolean eliminarPorValor(Double valor) {
        if (valor == null) {
            System.err.println("Error: No se puede eliminar un valor nulo.");
            return false;
        }
        boolean eliminado = metricas.remove(valor);
        if (!eliminado) {
            System.err.println("Aviso: No se encontró la métrica " + valor + " para eliminar.");
        }
        return eliminado;
    }

    public Double obtenerPrimera() {
        if (metricas.isEmpty()) {
            return null;
        }
        return metricas.getFirst();
    }

    public Double obtenerUltima() {
        if (metricas.isEmpty()) {
            return null;
        }
        return metricas.getLast();
    }

    public List<Double> obtenerInvertidas() {
        return List.copyOf(metricas.reversed());
    }

    public List<Double> getMetricas() {
        return Collections.unmodifiableList(metricas);
    }

    @Override
    public String toString() {
        return metricas.toString();
    }
}
