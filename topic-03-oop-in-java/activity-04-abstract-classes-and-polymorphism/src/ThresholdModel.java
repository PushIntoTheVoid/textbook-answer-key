/**
 * <h2>Subclase {@code ThresholdModel} — Actividad 3.8.4</h2>
 *
 * <p>
 * Modelo de umbral que retorna {@code 1.0} si {@code x >= umbral}, o
 * {@code 0.0} en caso contrario.
 * </p>
 *
 * @since Java 21
 */
public class ThresholdModel extends AiModel {
    private double umbral;

    public ThresholdModel(String nombre, double umbral) {
        super(nombre);
        this.umbral = umbral;
    }

    @Override
    public double predecir(double x) {
        return x >= umbral ? 1.0 : 0.0;
    }
}
