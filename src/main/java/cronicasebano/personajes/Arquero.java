package cronicasebano.personajes;

public class Arquero extends Personaje {
    private final int punteria;
    private int flechas;

    public Arquero(String nombre, int vidaMaxima, int nivel, double capacidadInventario, int punteria, int flechas) {
        super(nombre, vidaMaxima, nivel, capacidadInventario);
        if (punteria < 0 || flechas < 0) {
            throw new IllegalArgumentException("Puntería y flechas no pueden ser negativas");
        }
        this.punteria = punteria;
        this.flechas = flechas;
    }

    //criterios de cada personaje para definir su propio daño
    @Override
    public int calcularAtaque() {
        if (flechas == 0) {
            return 0;
        }
        //gasta una flecha por ataque
        flechas--;
        return punteria + getNivel();
    }

    public int getFlechas() {
        return flechas;
    }

    public int getPunteria() {
        return punteria;
    }

    @Override
    public String getTipo() {
        return "Arquero";
    }

    @Override
    public String toString() {
        return super.toString() + " | flechas " + flechas;
    }
}
