package cronicasebano.objetos;

import cronicasebano.personajes.Guerrero;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class VidaYPocionTest {

    @Test
    //recibirDano no deja la vida por debajo de 0
    void vidaNoBajaDeCero() {
        Guerrero g = new Guerrero("Thorgar", 50, 1, 20, 10);
        g.recibirDano(999);
        assertEquals(0, g.getVidaActual());
        assertFalse(g.estaVivo());
    }

    @Test
    //La poción no excede la vida máxima y se consume al usarse
    void pocionNoExcedeMaximoYSeConsume() {
        Guerrero g = new Guerrero("Thorgar", 100, 1, 20, 10);
        Pocion pocion = new Pocion("Poción mayor", 1, 50);
        g.getInventario().agregar(pocion);
        g.recibirDano(20);

        g.usarObjeto(pocion);

        assertEquals(100, g.getVidaActual());
        assertFalse(g.getInventario().contiene(pocion));
    }
}
