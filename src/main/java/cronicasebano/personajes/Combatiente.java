package cronicasebano.personajes;

import cronicasebano.excepciones.CombatienteEliminadoException;

/**
 * Base común de todo lo que pelea (personajes y enemigos).
 * herencia propuesta en el examen
 */
public abstract class Combatiente {

    private final String nombre;
    private final int vidaMaxima;
    private int vidaActual;
    private final int nivel;

    public Combatiente(String nombre, int vidaMaxima, int nivel) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (vidaMaxima <= 0) {
            throw new IllegalArgumentException("La vida máxima debe ser mayor que 0");
        }
        if (nivel < 1) {
            throw new IllegalArgumentException("El nivel mínimo es 1");
        }
        this.nombre = nombre;
        this.vidaMaxima = vidaMaxima;
        this.vidaActual = vidaMaxima;
        this.nivel = nivel;
    }

    //calcula el daño base del ataque
    public abstract int calcularAtaque();

    //daño extra por equipo adicional del personaje
    protected int danoAdicional() {
        return 0;
    }

    // Ataca a otro combatiente con un ataque normal.
    public int atacar(Combatiente objetivo) {
        return atacar(objetivo, 0);
    }

    // ataca a otro combatiente con un bonus en el ataque
    public int atacar(Combatiente objetivo, int bonus) {
        if (objetivo == null) {
            throw new IllegalArgumentException("El objetivo no puede ser nulo");
        }
        if (bonus < 0) {
            throw new IllegalArgumentException("El bonus no puede ser negativo");
        }
        if (!estaVivo()) {
            throw new CombatienteEliminadoException(nombre + " está eliminado y no puede realizar ataques");
        }
        int dano = calcularAtaque() + danoAdicional() + bonus;
        objetivo.recibirDano(dano);
        return dano;
    }

    //recibir ataque, modifica su vida según la cantidad de este
    public void recibirDano(int dano) {
        if (dano < 0) {
            throw new IllegalArgumentException("El daño no puede ser negativo");
        }
        if (!estaVivo()) {
            return;
        }
        //resta la vida actual con el daño, y asigna el valor mayor entre 0 y el restante
        //evitando que la vida baje de cero
        vidaActual = Math.max(0, vidaActual - dano);
        if (vidaActual == 0) {
            alSerEliminado();
        }
    }

    //restaura la vida sin pasar de su vida maxima
    public int restaurarVida(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException("La vida curada no puede ser negativa");
        }
        if (!estaVivo()) {
            throw new CombatienteEliminadoException(nombre + " está eliminado y no puede curarse");
        }
        int anterior = vidaActual;
        vidaActual = Math.min(vidaMaxima, vidaActual + cantidad);
        return vidaActual - anterior;
    }

    /** se ejecuta cuando la vida llega a 0. */
    protected void alSerEliminado() {
        // Personaje lo sobrescribe para soltar sus objetos.
    }

    public boolean estaVivo() {
        return vidaActual > 0;
    }

    public String getNombre() {
        return nombre;
    }

    public int getVidaActual() {
        return vidaActual;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public int getNivel() {
        return nivel;
    }

    //obtener el tipo de combatiente (guerrero, mago, orco, etc)
    public abstract String getTipo();

    @Override
    public String toString() {
        return String.format("%s (%s, nv %d) %d/%d puntos de vida", nombre, getTipo(), nivel, vidaActual, vidaMaxima);
    }
}
