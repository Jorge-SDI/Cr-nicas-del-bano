package cronicasebano.mundo;

//registro de ataques en una mazmorra
public final class RegistroCombate {
    private final int ronda;
    private final String atacante;
    private final String objetivo;
    private final int dano;
    private final boolean objetivoEliminado;

    //registra en que ronda fue un ataque, quien atacó a quién, cuanto daño causó y si eliminó al objetivo
    public RegistroCombate(int ronda, String atacante, String objetivo, int dano, boolean objetivoEliminado) {
        this.ronda = ronda;
        this.atacante = atacante;
        this.objetivo = objetivo;
        this.dano = dano;
        this.objetivoEliminado = objetivoEliminado;
    }

    public int getRonda() {
        return ronda;
    }

    public String getAtacante() {
        return atacante;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public int getDano() {
        return dano;
    }

    public boolean isObjetivoEliminado() {
        return objetivoEliminado;
    }

    @Override
    public String toString() {
        String texto = "Ronda " + ronda + ": " + atacante + " atacó a " + objetivo + " causando " + dano + " de daño";
        if (objetivoEliminado) {
            texto += " (ELIMINADO)";
        }
        return texto;
    }
}
