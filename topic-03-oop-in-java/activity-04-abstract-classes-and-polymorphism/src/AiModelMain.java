/**
 * <h2>Actividad 3.8.4 — Clases abstractas y polimorfismo en modelos</h2>
 *
 * <p>
 * <b>Modalidad:</b> Individual | <b>Nivel:</b> Intermedio | <b>Tiempo
 * estimado:</b> 30 min
 * </p>
 * <p>
 * <b>Relación:</b> Subtema 3.6 (base del Lab 5).
 * </p>
 *
 * <h3>Instrucciones</h3>
 * <ol>
 * <li>Define {@code abstract class AiModel} con {@code nombre}, método
 * abstracto
 * {@code double predecir(double x)} y método concreto
 * {@code mostrarPrediccion(double x)}.</li>
 * <li>Implementa tres subclases concretas: {@code LinearModel},
 * {@code ThresholdModel} y {@code ScaleModel}.</li>
 * <li>Guarda una instancia de cada subclase en un arreglo polimórfico
 * {@code AiModel[] modelos}
 * y evalúa los tres modelos con una misma entrada {@code x} mediante un único
 * bucle {@code for}.</li>
 * </ol>
 *
 * @since Java 21
 */
public class AiModelMain {

    public static void main(String[] args) {
        AiModel[] modelos = {
                new LinearModel("Modelo lineal", 2.0, 1.0),
                new ThresholdModel("Modelo umbral", 5.0),
                new ScaleModel("Modelo de escalamiento", 10.0)
        };

        double x = 7.0;

        for (AiModel modelo : modelos) {
            modelo.mostrarPrediccion(x);
        }
    }
}
