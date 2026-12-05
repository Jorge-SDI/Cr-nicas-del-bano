package cronicasebano.objetos;
import cronicasebano.personajes.Personaje;

public class Arma extends Objeto {
    private final int danoBase;

    public Arma(String nombre, double peso, int danoBase) {
        super(nombre, peso);
        if (danoBase < 0) {
            throw new IllegalArgumentException("El daño base del arma no puede ser negativo");
        }
        this.danoBase = danoBase;
    }

    @Override
    public void usar(Personaje personaje) {
        //el personaje usará el arma actual creada
        personaje.equiparArma(this);
    }

    //no desaparece tras un primer uso
    @Override
    public boolean seConsumeAlUsar() {
        return false;
    }

    public int getDanoBase() {
        return danoBase;
    }

    @Override
    public String toString() {
        return super.toString() + " +" + danoBase + " daño";
    }
}
