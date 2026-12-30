/**
 * <h2>Clase {@code Layer} (Capa) — Actividad 3.8.7</h2>
 *
 * <p>
 * Composición de un arreglo privado {@code Neuron[] neuronas} que implementa
 * {@code double[] propagar(double[] entradas)}.
 * </p>
 *
 * @since Java 21
 */
public class Layer {
    // TODO: Implementar arreglo Neuron[] y propagar(double[] entradas)
    private Neuron[] neuronas;

    public Layer(int numNeuronas, double[] pesos, double sesgo, ActivationFunction activacion) {
        this.neuronas = new Neuron[numNeuronas];
        for (int i = 0; i < numNeuronas; i++) {
            this.neuronas[i] = new Neuron(pesos, sesgo, activacion);
        }
    }

    public Layer(Neuron[] neuronas) {
        this.neuronas = neuronas;
    }

    public double[] propagar(double[] entradas) {
        double[] salidas = new double[neuronas.length];
        for (int i = 0; i < neuronas.length; i++) {
            salidas[i] = neuronas[i].calcularSalida(entradas);
        }
        return salidas;
    }
}
