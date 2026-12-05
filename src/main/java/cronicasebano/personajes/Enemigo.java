package cronicasebano.personajes;

//enemigo del juego, no posee inventario ni pertenece a ningún equipo
public abstract class Enemigo extends Combatiente {
    public Enemigo(String nombre, int vidaMaxima, int nivel) {
        super(nombre, vidaMaxima, nivel);
    }
}
