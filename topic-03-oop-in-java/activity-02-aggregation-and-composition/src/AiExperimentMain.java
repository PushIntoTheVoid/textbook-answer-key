/**
 * <h2>Actividad 3.8.2 — Agregación y composición en {@code ExperimentoIA}</h2>
 *
 * <p>
 * <b>Modalidad:</b> Individual | <b>Nivel:</b> Básico | <b>Tiempo estimado:</b>
 * 25 min
 * </p>
 * <p>
 * <b>Relación:</b> Subtema 3.4.
 * </p>
 *
 * <h3>Instrucciones</h3>
 * <ol>
 * <li>Crea {@code Researcher} ({@code nombre}, {@code especialidad}) con ciclo
 * de vida independiente.</li>
 * <li>Crea {@code ModelConfig} ({@code nombreModelo}, {@code tasaAprendizaje},
 * {@code epocas})
 * cuyo ciclo de vida pertenezca al experimento.</li>
 * <li>Crea {@code AiExperiment} que reciba un {@code Researcher} externo
 * (<b>agregación</b>),
 * construya internamente su {@code ModelConfig} (<b>composición</b>) e incluya
 * {@code mostrarFicha()}.</li>
 * <li>En esta clase principal, demuestra que dos experimentos pueden compartir
 * el mismo
 * {@code Researcher}, manteniendo cada uno su propia {@code ModelConfig}.</li>
 * </ol>
 *
 * @since Java 21
 */
public class AiExperimentMain {

    public static void main(String[] args) {
        // Agregación: el investigador existe independientemente de los experimentos
        Researcher researcher = new Researcher("Dra. Ana Flores", "Procesamiento de Lenguaje Natural");

        // Composición: cada experimento construye y posee su propia ModelConfig
        AiExperiment exp1 = new AiExperiment(researcher, "BERT-Mini", 0.001, 10);
        AiExperiment exp2 = new AiExperiment(researcher, "GPT-Tiny", 0.0005, 25);

        System.out.println("--- Experimento 1 ---");
        exp1.mostrarFicha();

        System.out.println("\n--- Experimento 2 ---");
        exp2.mostrarFicha();

        // Demostración de agregación: actualizar el investigador compartido se refleja en ambos
        researcher.setEspecialidad("IA Generativa y NLP");
        System.out.println("\n--- Tras actualizar la especialidad del investigador compartido ---");
        System.out.println("Experimento 1:");
        exp1.mostrarFicha();
        System.out.println("\nExperimento 2:");
        exp2.mostrarFicha();
    }
}
