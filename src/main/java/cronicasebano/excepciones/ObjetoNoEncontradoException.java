package cronicasebano.excepciones;

/**
 * Se lanza cuando un personaje intenta usar un objeto que no está en su inventario.
 */
public class ObjetoNoEncontradoException extends RuntimeException {
    public ObjetoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
