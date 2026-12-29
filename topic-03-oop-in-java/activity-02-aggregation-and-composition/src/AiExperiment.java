/**
 * <h2>Clase {@code AiExperiment} (Experimento IA) — Actividad 3.8.2</h2>
 *
 * <p>
 * Combina <b>agregación</b> (recibe un {@code Researcher} externo) y
 * <b>composición</b> (construye su propia instancia de {@code ModelConfig} en
 * el constructor).
 * </p>
 *
 * <h3>Métodos requeridos</h3>
 * <ul>
 * <li>Constructor que recibe {@code Researcher} y los parámetros de
 * configuración.</li>
 * <li>{@code mostrarFicha()}: imprime todos los datos del experimento.</li>
 * </ul>
 *
 * @since Java 21
 */
public class AiExperiment {
    private Researcher researcher;
    private ModelConfig config;

    public AiExperiment(Researcher researcher, String nombreModelo, double tasaAprendizaje, int epocas) {
        this.researcher = researcher;
        this.config = new ModelConfig(nombreModelo, tasaAprendizaje, epocas);
    }

    public void mostrarFicha() {

        System.out.println("=== MODEL CONFIGURATION ===");
        System.out.println("Nombre del modelo: " + config.getNombreModelo());
        System.out.println("Tasa de aprendizaje: " + config.getTasaAprendizaje());
        System.out.println("Épocas: " + config.getEpocas());
        System.out.println("=== RESEARCHER===");
        System.out.println("Nombre del investigador: " + researcher.getNombre());
        System.out.println("Especialidad: " + researcher.getEspecialidad());
    }
}
