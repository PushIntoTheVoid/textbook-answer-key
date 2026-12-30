/**
 * <h2>Clase {@code Simulator} — Actividad 3.8.6</h2>
 *
 * <p>Administra un arreglo polimórfico {@code Agent[]} y ejecuta rondas de eventos
 * mediante {@code ejecutarRonda(String evento)}.</p>
 *
 * @since Java 21
 */
public class Simulator {
    private final Agent[] agentes;
    private int ronda = 0;

    public Simulator(Agent[] agentes) {
        this.agentes = agentes;
    }

    public void ejecutarRonda(String evento) {
        ronda++;
        System.out.printf("%n================ RONDA %d: %s ================%n", ronda, evento);
        for (Agent agente : agentes) {
            agente.actuar(evento);
        }
    }
}
