/**
 * <h2>Subclase {@code SigmoidFunction} (Función Sigmoide) — Actividad
 * 3.8.7</h2>
 *
 * <p>
 * Retorna {@code 1.0 / (1.0 + Math.exp(-z))}.
 * </p>
 *
 * @since Java 21
 */
public class SigmoidFunction extends ActivationFunction {

    @Override
    public double aplicar(double z) {
        return 1.0 / (1.0 + Math.exp(-z));
    }
}
