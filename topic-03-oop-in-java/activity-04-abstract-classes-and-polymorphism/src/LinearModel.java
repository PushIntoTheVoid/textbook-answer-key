/**
 * <h2>Subclase {@code LinearModel} — Actividad 3.8.4</h2>
 *
 * <p>
 * Modelo lineal que calcula {@code m * x + b}.
 * </p>
 *
 * @since Java 21
 */
public class LinearModel extends AiModel {
    private double m;
    private double b;

    public LinearModel(String nombre, double m, double b) {
        super(nombre);
        this.m = m;
        this.b = b;
    }

    @Override
    public double predecir(double x) {
        return m * x + b;
    }
}
