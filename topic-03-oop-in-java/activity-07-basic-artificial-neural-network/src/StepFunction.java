/**
 * <h2>Subclase {@code StepFunction} (Función Escalón) — Actividad 3.8.7</h2>
 *
 * <p>
 * Retorna {@code 1.0} si {@code z >= 0}, de lo contrario {@code 0.0}.
 * </p>
 *
 * @since Java 21
 */
public class StepFunction extends ActivationFunction {

    // TODO: Implementar aplicar(double z)
    @Override
    public double aplicar(double z) {
        return z >= 0 ? 1.0 : 0.0;
    }
}
