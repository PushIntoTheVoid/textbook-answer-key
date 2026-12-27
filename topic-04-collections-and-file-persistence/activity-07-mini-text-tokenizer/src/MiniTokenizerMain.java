/**
 * <h2>Actividad 4.6.7 — Mini-tokenizador de texto ({@code encode} / {@code decode})</h2>
 *
 * <p><b>Modalidad:</b> Individual (Desafío IA) | <b>Nivel:</b> Integrador | <b>Tiempo estimado:</b> 40 min</p>
 * <p><b>Concepto IA/ML:</b> Los modelos de lenguaje (LLMs) procesan secuencias numéricas
 * generadas por un <b>tokenizador</b> a partir de un vocabulario.</p>
 *
 * <h3>Instrucciones</h3>
 * <ol>
 *   <li>Inicializa siempre {@code "<PAD>" -> 0} y {@code "<UNK>" -> 1} en {@code MiniTokenizer}.</li>
 *   <li>Implementa {@code entrenarVocabulario(ArrayList<String> textos)},
 *       {@code encode(String texto)} y {@code decode(ArrayList<Integer> ids)}.</li>
 *   <li><b>Reto opcional:</b> Serializa el tokenizador entrenado en {@code vocabulario.dat}
 *       y recárgalo para codificar nuevas frases sin volver a entrenar.</li>
 * </ol>
 *
 * <h3>Ejemplo de salida esperada</h3>
 * <pre>{@code
 * Vocabulario entrenado: {<PAD>=0, <UNK>=1, java=2, es=3, genial=4, rapido=5}
 * Texto entrada: "java es moderno"
 * encode -> [2, 3, 1]
 * decode -> "java es <UNK>"
 * }</pre>
 *
 * @since Java 21
 */
public class MiniTokenizerMain {

    public static void main(String[] args) {
        // TODO: Implementar solución de la Actividad 4.6.7
    }
}
