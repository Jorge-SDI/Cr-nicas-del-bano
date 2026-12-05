package cronicasebano.personajes;

public class Guerrero extends Personaje {
    private final int fuerza;

    public Guerrero(String nombre, int vidaMaxima, int nivel, double capacidadInventario, int fuerza) {
        super(nombre, vidaMaxima, nivel, capacidadInventario);
        if (fuerza < 0) {
            throw new IllegalArgumentException("La fuerza no puede ser negativa");
        }
        this.fuerza = fuerza;
    }

    //criterios de cada personaje para definir su propio daño
    @Override
    public int calcularAtaque() {
        return fuerza + 2 * getNivel();
    }

    public int getFuerza() {
        return fuerza;
    }

    @Override
    public String getTipo() {
        return "Guerrero";
    }
}
