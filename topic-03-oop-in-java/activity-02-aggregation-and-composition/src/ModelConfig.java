/**
 * <h2>Entidad {@code ModelConfig} (Configuración de Modelo) — Actividad
 * 3.8.2</h2>
 *
 * <p>
 * Representa la configuración interna cuyo ciclo de vida pertenece
 * exclusivamente
 * a {@code AiExperiment} (relación de <b>composición</b>).
 * </p>
 *
 * <h3>Atributos requeridos</h3>
 * <ul>
 * <li>{@code nombreModelo} ({@code String})</li>
 * <li>{@code tasaAprendizaje} ({@code double})</li>
 * <li>{@code epocas} ({@code int})</li>
 * </ul>
 *
 * @since Java 21
 */
public class ModelConfig {
    private String nombreModelo;
    private double tasaAprendizaje;
    private int epocas;

    public ModelConfig(String nombreModelo, double tasaAprendizaje, int epocas) {
        this.nombreModelo = nombreModelo;
        this.tasaAprendizaje = tasaAprendizaje;
        this.epocas = epocas;
    }

    public int getEpocas() {
        return epocas;
    }

    public void setEpocas(int epocas) {
        this.epocas = epocas;
    }

    public String getNombreModelo() {
        return nombreModelo;
    }

    public void setNombreModelo(String nombreModelo) {
        this.nombreModelo = nombreModelo;
    }

    public double getTasaAprendizaje() {
        return tasaAprendizaje;
    }

    public void setTasaAprendizaje(double tasaAprendizaje) {
        this.tasaAprendizaje = tasaAprendizaje;
    }
}
