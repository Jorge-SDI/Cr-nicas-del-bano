package cronicasebano.excepciones;

/**
 * Se lanza cuando se intenta una acción que requiere estar vivo (atacar, usar objetos,
 * entrar a un equipo) o consultar el inventario de un personaje ya eliminado.
 */
public class CombatienteEliminadoException extends RuntimeException {
    public CombatienteEliminadoException(String mensaje) {
        super(mensaje);
    }
}
