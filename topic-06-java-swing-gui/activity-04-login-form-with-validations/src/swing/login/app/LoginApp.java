package swing.login.app;

import javax.swing.SwingUtilities;
import swing.login.ui.windows.LoginWindow;

/**
 * <h2>Actividad 6.6.4 — Formulario de Login con validaciones</h2>
 *
 * <p><b>Modalidad:</b> Individual | <b>Nivel:</b> Intermedio | <b>Tiempo estimado:</b> 35 min</p>
 * <p><b>Relación:</b> Subtemas 6.2, 6.4 (corazón del Lab 7 — {@code LoginPanel} y {@code MainWindow}).</p>
 *
 * <h3>Instrucciones</h3>
 * <ol>
 *   <li>Implementa los componentes personalizados en {@code ui.components} y {@code ui.config}.</li>
 *   <li>Implementa {@code model.LoginCredentials} y las reglas de validación en {@code logic.AuthValidator}
 *       (sin campos vacíos y contraseña de al menos 6 caracteres).</li>
 *   <li>Construye {@code ui.panels.LoginPanel} con {@code JPasswordField}, lambda y {@code JOptionPane}.</li>
 *   <li>Integra el panel en {@code ui.windows.LoginWindow}.</li>
 * </ol>
 *
 * @since Java 21
 */
public class LoginApp {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginWindow().setVisible(true));
    }
}
