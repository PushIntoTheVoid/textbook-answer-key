/**
 * <h2>Clase {@code Neuron} (Neurona) — Actividad 3.8.7</h2>
 *
 * <p>
 * Encapsula {@code double[] pesos}, {@code double sesgo} y una
 * {@code ActivationFunction}
 * para calcular {@code double calcularSalida(double[] entradas)}.
 * </p>
 *
 * @since Java 21
 */
public class Neuron {
    // TODO: Implementar atributos encapsulados, constructor y
    // calcularSalida(double[] entradas)
    private double[] pesos;
    private double sesgo;
    private ActivationFunction activacion;

    public Neuron(double[] pesos, double sesgo, ActivationFunction activacion) {
        this.pesos = pesos;
        this.sesgo = sesgo;
        this.activacion = activacion;
    }

    public double calcularSalida(double[] entradas) {

        if (entradas.length != pesos.length) {
            throw new IllegalArgumentException("Las entradas deben tener la misma longitud que los pesos");
        }
        double z = sesgo;
        for (int i = 0; i < pesos.length; i++) {
            z += entradas[i] * pesos[i];
        }
        return activacion.aplicar(z);
    }
}
