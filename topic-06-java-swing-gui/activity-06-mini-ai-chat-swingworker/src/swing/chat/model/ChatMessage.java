package swing.chat.model;

/**
 * <h2>Modelo {@code ChatMessage} — Actividad 6.6.6</h2>
 *
 * <p>Representa un mensaje del chat con remitente ({@code "Tú"} o {@code "Mini-IA"}) y texto.</p>
 *
 * @param sender  remitente del mensaje
 * @param content contenido textual
 * @since Java 21
 */
public record ChatMessage(String sender, String content) {
}
