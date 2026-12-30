/**
 * <h2>Actividad 3.8.6 — Mini-simulador de agentes (Desafío)</h2>
 *
 * <p><b>Modalidad:</b> Individual (Desafío) | <b>Nivel:</b> Integrador | <b>Tiempo estimado:</b> 35 min</p>
 * <p><b>Relación:</b> Integra subtemas 3.1–3.7.</p>
 *
 * <h3>Instrucciones</h3>
 * <ol>
 *   <li>Crea {@code abstract class Agent} ({@code nombre}, {@code energia} en {@code [0, 100]},
 *       {@code protected consumirEnergia(int)}, {@code protected recuperarEnergia(int)} y
 *       {@code actuar(String evento)}).</li>
 *   <li>Implementa {@code ExplorerAgent}, {@code ClassifierAgent} y {@code AlertAgent} respondiendo
 *       de forma distinta a {@code "DATO_NUEVO"}, {@code "ANOMALIA"} y {@code "REPOSO"}.</li>
 *   <li>Crea {@code Simulator} con un arreglo {@code Agent[]} y el método {@code ejecutarRonda(String evento)}.</li>
 *   <li>Ejecuta varias rondas de simulación mostrando el comportamiento polimórfico.</li>
 * </ol>
 *
 * @since Java 21
 */
public class AgentSimulatorMain {

    public static void main(String[] args) {
        Agent[] agentes = {
                new ExplorerAgent("Scout-01", 80),
                new ClassifierAgent("Labeler-02", 90),
                new AlertAgent("Watchdog-03", 85)
        };

        Simulator simulator = new Simulator(agentes);
        String[] eventos = { "DATO_NUEVO", "ANOMALIA", "REPOSO" };

        for (String evento : eventos) {
            simulator.ejecutarRonda(evento);
        }
    }
}
