package swing.modelconfig.model;

/**
 * <h2>Modelo {@code ModelConfig} — Actividad 6.6.3</h2>
 *
 * <p>Representa los parámetros de configuración de un modelo IA:
 * nombre, tasa de aprendizaje y número de épocas.</p>
 *
 * @param modelName    nombre del modelo
 * @param learningRate tasa de aprendizaje
 * @param epochs       cantidad de épocas
 * @since Java 21
 */
public record ModelConfig(String modelName, double learningRate, int epochs) {
}
