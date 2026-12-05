package cronicasebano.objetos;
import cronicasebano.personajes.Personaje;

public class Pocion extends Objeto {
    private final int vidaRestaurada;

    public Pocion(String nombre, double peso, int vidaRestaurada) {
        super(nombre, peso);
        if (vidaRestaurada <= 0) {
            throw new IllegalArgumentException("La poción debe restaurar mínimo 1 de vida");
        }
        this.vidaRestaurada = vidaRestaurada;
    }

    //consumir la pocion
    @Override
    public void usar(Personaje personaje) {
        personaje.restaurarVida(vidaRestaurada);
    }

    //si desaparece tras un primer uso
    @Override
    public boolean seConsumeAlUsar() {
        return true;
    }

    public int getVidaRestaurada() {
        return vidaRestaurada;
    }

    @Override
    public String toString() {
        return super.toString() + " +" + vidaRestaurada + " PV";
    }
}
