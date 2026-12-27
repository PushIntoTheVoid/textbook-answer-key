/**
 * <h2>Actividad 4.6.5 — Persistencia binaria y {@code transient}</h2>
 *
 * <p><b>Modalidad:</b> Individual | <b>Nivel:</b> Intermedio-Avanzado | <b>Tiempo estimado:</b> 35 min</p>
 * <p><b>Relación:</b> Subtema 4.5 (desafío del Lab 3).</p>
 *
 * <h3>Instrucciones</h3>
 * <ol>
 *   <li>Implementa {@code ExperimentSession} con {@code Serializable}, {@code serialVersionUID = 1L}
 *       y un campo {@code private transient String apiKey}.</li>
 *   <li>Implementa {@code guardarEnArchivo} y {@code cargarDesdeArchivo} con {@code try-with-resources},
 *       manejando {@code IOException} y {@code ClassNotFoundException}.</li>
 *   <li>Verifica entre dos ejecuciones que los datos sobreviven en {@code registro.dat}
 *       mientras {@code apiKey} vuelve como {@code null}.</li>
 * </ol>
 *
 * @since Java 21
 */
public class SessionPersistenceMain {

    public static void main(String[] args) {
        // TODO: Implementar solución de la Actividad 4.6.5
    }
}
