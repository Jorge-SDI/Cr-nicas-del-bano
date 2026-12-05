package cronicasebano.objetos;
import cronicasebano.excepciones.CapacidadExcedidaException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Inventario con capacidad máxima de peso, lo crea el
 * propio personaje y deja de existir cuando este muere. Los objetos que guarda no dependen de este para existir
 * y pueden caer al suelo.
 */
public class Inventario {
    private final double capacidadMaxima;
    //en esta lista almacenará cada objeto guardado
    private final List<Objeto> objetos = new ArrayList<>();

    public Inventario(double capacidadMaxima) {
        if (capacidadMaxima <= 0) {
            throw new IllegalArgumentException("La capacidad del inventario debe ser mayor a 0");
        }
        this.capacidadMaxima = capacidadMaxima;
    }

    //añadir un objeto al inventario
    public void agregar(Objeto objeto) {
        if (objeto == null) {
            throw new IllegalArgumentException("El objeto no puede ser nulo");
        }
        if (objetos.contains(objeto)) {
            return; // si ya está agregado, se descarta su agregación al inventario
        }
        //verificamos que al agregar un objeto nuevo, su peso más el ya contenido por el inventario no se exceda
        double pesoResultante = getPesoActual() + objeto.getPeso();
        if (pesoResultante > capacidadMaxima) {
            throw new CapacidadExcedidaException(String.format(
                    "No cabe '%s' (%.1f kg): peso actual %.1f kg + %.1f kg supera la capacidad de %.1f kg",
                    objeto.getNombre(), objeto.getPeso(), getPesoActual(), objeto.getPeso(), capacidadMaxima));
        }
        objetos.add(objeto);
    }

    //agregar varios objetos de golpe
    public void agregar(List<Objeto> nuevos) {
        // primero sumamos el peso de lo que se va a agregar, sin agregar nada todavía.
        double pesoNuevo = 0;
        for (Objeto o : nuevos) {
            if (o == null) {
                throw new IllegalArgumentException("La lista no puede contener nulos");
            }
            //si el objeto no está agregado, agrega su peso al peso total de la combinacion agregada
            if (!objetos.contains(o)) {
                pesoNuevo += o.getPeso();
            }
        }
        //si el peso actual del inventario + el peso de los nuevos objetos agregados excede el limite
        if (getPesoActual() + pesoNuevo > capacidadMaxima) {
            throw new CapacidadExcedidaException(String.format(
                    "No caben %d objetos (%.1f kg): peso actual %.1f kg, capacidad %.1f kg",
                    nuevos.size(), pesoNuevo, getPesoActual(), capacidadMaxima));
        }
        // si llegamos aquí, no hay problemas por el peso, se agregan uno por uno al inventario
        for (Objeto o : nuevos) {
            agregar(o);
        }
    }

    //devuelve si el objeto se eliminó correctamente
    public boolean quitar(Objeto objeto) {
        return objetos.remove(objeto);
    }

    //verificar que un objeto esté en el inventario
    public boolean contiene(Objeto objeto) {
        return objetos.contains(objeto);
    }

    //obtener el peso de todos los objetos en el inventario al momento
    public double getPesoActual() {
        double total = 0;
        for (Objeto o : objetos) {
            total += o.getPeso();
        }
        return total;
    }

    public double getCapacidadMaxima() {
        return capacidadMaxima;
    }

    //ver objetos guardados en el inventario
    //devolvemos una lista de respaldo (prevenimos fuga de encapsulamiento)
    public List<Objeto> listar() {
        return Collections.unmodifiableList(objetos);
    }

    //eliminar todos los objetos del inventario, y los devolvemos en una nueva lista
    //cuando el personaje muere (tipo loot)
    public List<Objeto> vaciar() {
        //copiamos los objetos a una lista nueva antes de vaciar la original.
        //esta serán los objetos lanzados al morir
        List<Objeto> todos = new ArrayList<>(objetos);
        objetos.clear();
        return todos;
    }

    @Override
    public String toString() {
        return String.format("%.1f/%.1f kg %s", getPesoActual(), capacidadMaxima, objetos);
    }
}
