package swing.login.model;

/**
 * <h2>Modelo {@code LoginCredentials} — Actividad 6.6.4</h2>
 *
 * <p>Encapsula el usuario y contraseña ingresados en el formulario de inicio de sesión.</p>
 *
 * @param username nombre de usuario
 * @param password contraseña ingresada
 * @since Java 21
 */
public record LoginCredentials(String username, String password) {
}
