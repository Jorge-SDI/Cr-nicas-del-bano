package cronicasebano.objetos;

import cronicasebano.excepciones.CapacidadExcedidaException;
import cronicasebano.excepciones.CombatienteEliminadoException;
import cronicasebano.mundo.Suelo;
import cronicasebano.personajes.Mago;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InventarioTest {

    @Test
    //El inventario rechaza un objeto que excede su capacidad
    void rechazaObjetoQueExcedeCapacidad() {
        Inventario inv = new Inventario(10); //capacidad de peso 10
        inv.agregar(new Arma("Daga", 4, 3)); //resta 6 de capacidad

        CapacidadExcedidaException e = assertThrows(CapacidadExcedidaException.class,
                () -> inv.agregar(new Arma("Hacha pesada", 7, 9))); //excede el peso (4+7=11)

        assertTrue(e.getMessage().contains("Hacha pesada"));
        assertEquals(4, inv.getPesoActual());
    }

    @Test
    //Al eliminar al personaje, su inventario deja de existir y sus objetos pasan al suelo
    void objetosPasanAlSueloAlMorir() {
        Suelo sueloZona = new Suelo("Bosque");
        Mago mago1 = new Mago("Elyra", 60, 2, 10, 10, 30);
        Arma vara = new Arma("Báculo", 2, 3);
        Pocion pocion = new Pocion("Poción", 1, 20);
        mago1.getInventario().agregar(List.of(vara, pocion));
        mago1.ubicarEn(sueloZona);

        mago1.recibirDano(60); //mago eliminado

        assertFalse(mago1.tieneInventario()); //no debería tener inventario
        assertThrows(CombatienteEliminadoException.class, mago1::getInventario); //error al checar su inventario
        assertEquals(List.of(vara, pocion), sueloZona.getObjetos()); //objetos que deberían estar en el suelo
    }
}
