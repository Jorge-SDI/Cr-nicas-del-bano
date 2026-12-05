package cronicasebano.personajes;

public class Orco extends Enemigo {
    public static final int DANO_BASE = 5;

    public Orco(String nombre, int vidaMaxima, int nivel) {
        super(nombre, vidaMaxima, nivel);
    }

    //criterios de cada personaje para definir su propio daño
    @Override
    public int calcularAtaque() {
        return DANO_BASE + 2 * getNivel();
    }

    @Override
    public String getTipo() {
        return "Orco";
    }
}
