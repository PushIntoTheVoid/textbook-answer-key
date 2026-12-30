/**
 * <h2>Clase abstracta {@code Agent} — Actividad 3.8.6</h2>
 *
 * <p>
 * Define la estructura base de un agente inteligente con {@code nombre},
 * {@code energia} (acotada a {@code [0, 100]}), los métodos protegidos
 * {@code consumirEnergia(int)} y {@code recuperarEnergia(int)}, y el método
 * abstracto {@code actuar(String evento)}.
 * </p>
 *
 * @since Java 21
 */
public abstract class Agent {
    private String nombre;
    private int energia;

    public Agent(String nombre, int energia) {
        this.nombre = nombre;
        this.energia = Math.max(0, Math.min(100, energia));
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEnergia() {
        return energia;
    }

    public void setEnergia(int energia) {
        this.energia = Math.max(0, Math.min(100, energia));
    }

    protected void consumirEnergia(int cantidad) {
        setEnergia(this.energia - cantidad);
    }

    protected void recuperarEnergia(int cantidad) {
        setEnergia(this.energia + cantidad);
    }

    public abstract void actuar(String evento);
}
