import java.util.Arrays;

/**
 * <h2>Actividad 3.8.7 — Red neuronal artificial básica (ANN)</h2>
 *
 * <p>
 * <b>Modalidad:</b> Individual (Desafío POO) | <b>Nivel:</b> Integrador |
 * <b>Tiempo estimado:</b> 40 min
 * </p>
 * <p>
 * <b>Inspiración:</b> <i>Inteligencia Artificial para desarrolladores:
 * Conceptos e implementación en Java</i>
 * (Virginie Mathivet, Ediciones ENI).
 * </p>
 * <p>
 * <b>Concepto IA/ML:</b> Una <b>Red Neuronal Artificial (ANN)</b> conecta
 * neuronas organizadas
 * en capas. En esta actividad se implementa la <b>propagación hacia adelante
 * (forward propagation)</b>.
 * </p>
 *
 * <h3>Instrucciones</h3>
 * <ol>
 * <li><b>Polimorfismo:</b> Implementa {@code ActivationFunction} con subclases
 * {@code StepFunction} y {@code SigmoidFunction}.</li>
 * <li><b>Encapsulamiento:</b> Implementa {@code Neuron} ({@code pesos},
 * {@code sesgo},
 * {@code ActivationFunction}, {@code calcularSalida(double[] entradas)}).</li>
 * <li><b>Composición:</b> Implementa {@code Layer} ({@code Neuron[]},
 * {@code propagar(double[])})
 * y {@code NeuralNetwork} ({@code Layer[]}, {@code predecir(double[])}).</li>
 * <li><b>Prueba práctica:</b> Construye una red de 1 capa y 1 neurona con
 * {@code StepFunction},
 * {@code pesos = {1.0, 1.0}} y {@code sesgo = -1.5} (compuerta {@code AND}) y
 * evalúa
 * {@code {0,0}}, {@code {0,1}}, {@code {1,0}}, {@code {1,1}}.</li>
 * <li><b>Reto opcional:</b> Prueba {@code SigmoidFunction} o arma una red de 2
 * capas para {@code XOR}.</li>
 * </ol>
 *
 * <h3>Ejemplo de salida esperada</h3>
 * 
 * <pre>{@code
 * === RED NEURONAL BÁSICA (AND) ===
 * [0.0, 0.0] -> 0.0
 * [0.0, 1.0] -> 0.0
 * [1.0, 0.0] -> 0.0
 * [1.0, 1.0] -> 1.0
 * }</pre>
 *
 * @since Java 21
 */
public class NeuralNetworkMain {

    public static void main(String[] args) {
        double[][] entradas = {
                { 0.0, 0.0 },
                { 0.0, 1.0 },
                { 1.0, 0.0 },
                { 1.0, 1.0 }
        };

        double[] pesos = { 1.0, 1.0 };
        double sesgo = -1.5;

        ActivationFunction activacion = new StepFunction();
        // Neuron neurona = new Neuron(pesos, sesgo, activacion);
        Layer andLayer = new Layer(1, pesos, sesgo, activacion);
        Layer orLayer = new Layer(1, pesos, -0.5, activacion);

        NeuralNetwork andNeuralNetwork = new NeuralNetwork(new Layer[] { andLayer });

        NeuralNetwork orNeuralNetwork = new NeuralNetwork(new Layer[] { orLayer });

        System.out.printf("Entrada | AND | OR\n");
        for (double[] entrada : entradas) {
            double[] out = andNeuralNetwork.predecir(entrada);
            double[] out2 = orNeuralNetwork.predecir(entrada);

            System.out.printf(
                    "%.0f , %.0f | %s | %s%n",
                    entrada[0],
                    entrada[1],
                    Arrays.toString(out), Arrays.toString(out2));
        }

        // XOR - RED NEURONAL MULTICAPA
        Layer hiddenLayer = new Layer(new Neuron[] {
                new Neuron(pesos, -0.5, activacion), // OR
                new Neuron(new double[] { -1, -1 }, 1.5, activacion) // NAND
        });
        Layer outputLayer = new Layer(new Neuron[] {
                new Neuron(pesos, -1.5, activacion), // AND
        });

        NeuralNetwork xorNeuralNetwork = new NeuralNetwork(new Layer[] { hiddenLayer, outputLayer });

        System.out.printf("Entrada | XOR\n");
        for (double[] entrada : entradas) {
            double[] out = xorNeuralNetwork.predecir(entrada);

            System.out.printf(
                    "%.0f , %.0f | %s%n",
                    entrada[0],
                    entrada[1],
                    Arrays.toString(out));
        }
    }
}
