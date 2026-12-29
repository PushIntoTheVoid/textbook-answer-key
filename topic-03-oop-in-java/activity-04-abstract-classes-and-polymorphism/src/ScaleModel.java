/**
 * <h2>Subclase {@code ScaleModel} — Actividad 3.8.4</h2>
 *
 * <p>
 * Modelo de escalamiento que retorna {@code x / maximo}.
 * </p>
 *
 * @since Java 21
 */
public class ScaleModel extends AiModel {
    private double maximo;

    public ScaleModel(String nombre, double maximo) {
        super(nombre);
        this.maximo = maximo;
    }

    @Override
    public double predecir(double x) {
        if (maximo == 0)
            throw new IllegalArgumentException("El máximo no puede ser cero.");
        return x / maximo;
    }
}
