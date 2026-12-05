package cronicasebano.excepciones;

/**
 * Se lanza cuando agregar un objeto haría que el inventario supere su capacidad máxima de peso.
 */
public class CapacidadExcedidaException extends RuntimeException {

    public CapacidadExcedidaException(String mensaje) {
        super(mensaje);
    }
}
