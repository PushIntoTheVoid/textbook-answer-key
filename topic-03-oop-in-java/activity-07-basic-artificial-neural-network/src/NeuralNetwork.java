/**
 * <h2>Clase {@code NeuralNetwork} (Red Neuronal) — Actividad 3.8.7</h2>
 *
 * <p>
 * Composición en cadena de {@code Layer[] capas} que ejecuta la propagación
 * hacia adelante
 * mediante {@code double[] predecir(double[] entradas)}.
 * </p>
 *
 * @since Java 21
 */
public class NeuralNetwork {
    // TODO: Implementar arreglo Layer[] y predecir(double[] entradas)
    private Layer[] capas;

    public NeuralNetwork(Layer[] capas) {
        this.capas = capas;
    }

    public double[] predecir(double[] entradas) {
        double[] salidas = entradas;
        for (Layer capa : capas) {
            salidas = capa.propagar(salidas);
        }
        return salidas;
    }
}
