package tcp.advancedchat.ui;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

/**
 * <h2>Cliente gráfico {@code SwingChatClientWindow} (Reto extra) — Actividad 7.6.6</h2>
 *
 * <p>Conecta una ventana Swing de chat con {@code AdvancedChatServer}, escuchando mensajes
 * en un hilo virtual y actualizando el {@code JTextArea} con {@code SwingUtilities.invokeLater(...)}.</p>
 *
 * @since Java 21
 */
public class SwingChatClientWindow extends JFrame {

    public SwingChatClientWindow() {
        // TODO: Implementar cliente Swing conectado al servidor TCP
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SwingChatClientWindow().setVisible(true));
    }
}
