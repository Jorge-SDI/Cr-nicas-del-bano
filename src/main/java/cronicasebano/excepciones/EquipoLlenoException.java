package cronicasebano.excepciones;

/**
 * Se lanza al intentar agregar un cuarto personaje a un equipo (el máximo de miembros del equipo 3).
 */
public class EquipoLlenoException extends RuntimeException {
    public EquipoLlenoException(String mensaje) {
        super(mensaje);
    }
}
