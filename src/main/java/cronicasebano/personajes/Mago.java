package cronicasebano.personajes;

public class Mago extends Personaje {
    //maná que consume el mago por ataque
    public static final int COSTO_HECHIZO = 10;
    private final int poderMagico;
    private int mana;

    public Mago(String nombre, int vidaMaxima, int nivel, double capacidadInventario, int poderMagico, int mana) {
        super(nombre, vidaMaxima, nivel, capacidadInventario);
        if (poderMagico < 0 || mana < 0) {
            throw new IllegalArgumentException("Poder mágico y maná no pueden ser negativos");
        }
        this.poderMagico = poderMagico;
        this.mana = mana;
    }

    //criterios de cada personaje para definir su propio daño
    @Override
    public int calcularAtaque() {
        if (mana < COSTO_HECHIZO) {
            return 0;
        }
        mana -= COSTO_HECHIZO;
        return 2 * poderMagico + getNivel();
    }

    public int getMana() {
        return mana;
    }

    public int getPoderMagico() {
        return poderMagico;
    }

    @Override
    public String getTipo() {
        return "Mago";
    }

    @Override
    public String toString() {
        return super.toString() + " | maná " + mana;
    }
}
