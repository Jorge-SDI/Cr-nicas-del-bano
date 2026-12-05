package cronicasebano.objetos;
import cronicasebano.personajes.Personaje;

//objeto que puede guardarse en un inventario
//posee nombre y peso
public abstract class Objeto {
    private final String nombre;
    private final double peso;

    protected Objeto(String nombre, double peso) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (peso < 0) {
            throw new IllegalArgumentException("El peso no puede ser negativo");
        }
        this.nombre = nombre;
        this.peso = peso;
    }

    //permite al objeto ser usado por un personaje
    public abstract void usar(Personaje personaje);

    //devuelve true si desaparece despues de usarse (uso único o instantaneo como una pocion)
    public abstract boolean seConsumeAlUsar();

    public String getNombre() {
        return nombre;
    }

    public double getPeso() {
        return peso;
    }

    @Override
    public String toString() {
        return String.format("%s (%.1f kg)", nombre, peso);
    }
}
