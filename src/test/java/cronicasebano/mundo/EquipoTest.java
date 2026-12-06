package cronicasebano.mundo;

import cronicasebano.excepciones.EquipoLlenoException;
import cronicasebano.personajes.Arquero;
import cronicasebano.personajes.Guerrero;
import cronicasebano.personajes.Mago;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EquipoTest {

    private final Guerrero guerrero = new Guerrero("Thorgar", 100, 2, 20, 12);
    private final Mago mago = new Mago("Elyra", 70, 2, 10, 10, 30);
    private final Arquero arquero = new Arquero("Kael", 80, 2, 15, 12, 5);

    @Test
    //El equipo rechaza al cuarto miembro
    void rechazaCuartoMiembro() {
        //creamos los 3 miembros del equipo y al equipo
        Equipo equipo = new Equipo("Alba");
        equipo.agregar(guerrero);
        equipo.agregar(mago);
        equipo.agregar(arquero);

        //creación de un cuarto miembro
        Guerrero cuarto = new Guerrero("Grom", 90, 1, 20, 10);
        //excepción, no se puede agregar
        assertThrows(EquipoLlenoException.class, () -> equipo.agregar(cuarto));
        assertEquals(3, equipo.getMiembros().size()); //el equipo sigue con 3 miembros
        assertNull(cuarto.getEquipo()); //el 4to miembro no tiene equipo
    }

    @Test
    //Disolver el equipo conservando a los personajes
    void disolverConservaPersonajes() {
        Equipo equipo = new Equipo("Alba");
        equipo.agregar(guerrero);
        equipo.agregar(mago);

        equipo.disolver(); //se disuelve el equipo

        assertTrue(equipo.estaDisuelto());
        //los personajes están vivos fuera del equipo
        assertTrue(guerrero.estaVivo());
        assertTrue(mago.estaVivo());
        assertNull(guerrero.getEquipo());
        assertNull(mago.getEquipo());
    }
}
