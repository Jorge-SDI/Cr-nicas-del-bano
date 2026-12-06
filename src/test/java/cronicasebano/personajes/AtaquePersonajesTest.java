package cronicasebano.personajes;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AtaquePersonajesTest {

    @Test
    //un mago sin maná suficiente lanza ataques de 0 de daño
    void magoSinMana() {
        //le damos 9 de maná , necesita al menos 10 para atacar
        Mago m = new Mago("Elyra", 70, 4, 10, 12, 9);
        assertEquals(0, m.calcularAtaque());
        assertEquals(9, m.getMana());
    }

    @Test
    //un arquero sin flechas causa 0 de daño (no puede atacar)
    void arqueroSinFlechas() {
        //solo tiene una flecha
        Arquero a = new Arquero("Kael", 80, 2, 15, 14, 1);
        //ataca una vez correctamente
        a.calcularAtaque();
        //ya no le quedan flechas para atacar
        assertEquals(0, a.calcularAtaque());
        assertEquals(0, a.getFlechas());
    }
}
