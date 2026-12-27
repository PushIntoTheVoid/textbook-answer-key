/**
 * <h2>Excepción personalizada {@code ModelNotFoundException} — Actividad 4.6.4</h2>
 *
 * <p>Se lanza cuando se busca, actualiza o elimina un código de modelo inexistente.</p>
 *
 * @since Java 21
 */
public class ModelNotFoundException extends Exception {
    public ModelNotFoundException(String message) {
        super(message);
    }
}
