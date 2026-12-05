package cronicasebano.personajes;

/** un dragón siempre causa más daño que un orco. */
public class Dragon extends Enemigo {
    public static final int DANO_BASE = 12;

    public Dragon(String nombre, int vidaMaxima, int nivel) {
        super(nombre, vidaMaxima, nivel);
    }

    //criterios de cada personaje para definir su propio daño
    @Override
    public int calcularAtaque() {
        return DANO_BASE + 3 * getNivel();
    }

    @Override
    public String getTipo() {
        return "Dragón";
    }
}
