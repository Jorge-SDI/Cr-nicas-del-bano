package cronicasebano;

import cronicasebano.excepciones.CapacidadExcedidaException;
import cronicasebano.excepciones.EquipoLlenoException;
import cronicasebano.mundo.Equipo;
import cronicasebano.mundo.Mazmorra;
import cronicasebano.mundo.RegistroCombate;
import cronicasebano.objetos.Arma;
import cronicasebano.objetos.Objeto;
import cronicasebano.objetos.Pocion;
import cronicasebano.personajes.Arquero;
import cronicasebano.personajes.Dragon;
import cronicasebano.personajes.Enemigo;
import cronicasebano.personajes.Guerrero;
import cronicasebano.personajes.Mago;
import cronicasebano.personajes.Orco;
import cronicasebano.personajes.Personaje;

import java.util.List;

/**
 * Escenario de demostración de una mazmorra
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("\n 1. Creación de personajes e inventarios...");
        Guerrero guerrero = new Guerrero("Gabriel", 140, 3, 30, 16);
        Mago mago = new Mago("Astgaard", 70, 3, 10, 12, 40);
        Arquero arquero = new Arquero("Sandor", 90, 3, 15, 14, 6);

        Arma espada = new Arma("Espada de la perdición", 8, 10);
        Pocion pocionCuracionMayor = new Pocion("Poción mayor", 1, 50);
        Pocion pocionCuracionMenor = new Pocion("Poción menor", 0.5, 25);
        Arma arco = new Arma("Arco fino", 3, 4);
        Arma bastonMagico = new Arma("Bastón mágico", 2, 3);

        guerrero.getInventario().agregar(List.of(espada, pocionCuracionMayor)); // sobrecarga agregar(List)
        arquero.getInventario().agregar(arco); // sobrecarga agregar(Objeto)
        mago.getInventario().agregar(List.of(bastonMagico, pocionCuracionMenor));
        //usar un arma la equipa: su daño se sumará a los ataques.
        guerrero.usarObjeto(espada);
        arquero.usarObjeto(arco);
        mago.usarObjeto(bastonMagico);

        for (Personaje p : List.of(guerrero, mago, arquero)) {
            System.out.println("  " + p + " | inventario " + p.getInventario());
        }

        System.out.println("\n Intentando guardar un Ariete encantado (25 kg) en el inventario de " + mago.getNombre() + "...");
        try {
            mago.getInventario().agregar(new Arma("Ariete encantado", 25, 1));
        } catch (CapacidadExcedidaException e) {
            System.out.println("  [Error] " + e.getMessage());
        }

        System.out.println("\n 2. Formación del equipo...");
        Equipo equipo = new Equipo("Guardianes del bosque");
        equipo.agregar(guerrero);
        equipo.agregar(mago);
        equipo.agregar(arquero);
        System.out.println("  " + equipo);

        Guerrero miembroExtra = new Guerrero("Grom", 100, 2, 20, 12);
        try {
            equipo.agregar(miembroExtra);
        } catch (EquipoLlenoException e) {
            System.out.println("[Error de capacidad] " + e.getMessage());
        }

        List<Enemigo> enemigos = List.of(new Orco("Gremlin", 90, 3), new Dragon("Vermithraz", 260, 6));
        Mazmorra mazmorra = new Mazmorra("Cripta de Obsidiana", equipo, enemigos);
        System.out.println("Mazmorra " + mazmorra.getNombre() + " creada con: ");
        for (Enemigo e : enemigos) {
            System.out.println("    - " + e);
        }

        System.out.println("\n 3. Combate por rondas...");
        boolean pocionUsada = false;
        while (!mazmorra.estaTerminada()) {
            List<RegistroCombate> registros = mazmorra.ejecutarRonda();
            System.out.println("\n  --- Ronda " + mazmorra.getRonda() + " ---");
            for (RegistroCombate r : registros) {
                System.out.println("  " + r);
            }

            // Durante el combate, la primera vez que alguien esté a media vida o menos, bebe su poción.
            if (!pocionUsada && !mazmorra.estaTerminada()) {
                pocionUsada = intentarCurar(guerrero, pocionCuracionMayor);
                if (!pocionUsada) {
                    pocionUsada = intentarCurar(mago, pocionCuracionMenor);
                }
            }
            for (Personaje p : mazmorra.getParticipantes()) {
                System.out.println("    " + p);
            }
        }
        System.out.println("\n  Resultado: " + mazmorra.getResultado() + " en " + mazmorra.getRonda() + " rondas");

        System.out.println("\n  Personajes eliminados:");
        for (Personaje p : mazmorra.getParticipantes()) {
            if (!p.estaVivo()) {
                System.out.println("    " + p.getNombre() + " ha caído. ¿Tenía inventario? " + p.tieneInventario());
            }
        }
        System.out.println("Objetos en el suelo de " + mazmorra.getSuelo().getLugar() + ":");
        for (Objeto o : mazmorra.getSuelo().getObjetos()) {
            System.out.println("    - " + o);
        }

        System.out.println("\n 4. Después de la mazmorra...");
        System.out.println("El equipo '" + equipo.getNombre() + "' se ha disuelto ");
        //creamos un nuevo equipo para los sobrevivientes
        Equipo nuevo = new Equipo("Sobrevivientes");
        for (Personaje p : mazmorra.getParticipantes()) {
            System.out.println("  " + p.getNombre() + " sin equipo: " + (p.getEquipo() == null));
            if (p.estaVivo()) {
                nuevo.agregar(p);
            }
        }
        System.out.println("Nuevo equipo hecho con los sobrevivientes");

        System.out.println("\n 5. Historial completo de combates");
        for (RegistroCombate r : mazmorra.getHistorial()) {
            System.out.println("  " + r);
        }
    }

    //usar una poción si el personaje está vivo, la tiene en su inventario y tiene su vida reducida a la mitad
    private static boolean intentarCurar(Personaje p, Pocion pocion) {
        if (p.estaVivo() && p.getInventario().contiene(pocion) && p.getVidaActual() <= p.getVidaMaxima() / 2) {
            int antes = p.getVidaActual();
            p.usarObjeto(pocion);
            System.out.printf("  >> %s bebe %s: %d -> %d puntos de vida (la poción se consumió)%n",
                    p.getNombre(), pocion.getNombre(), antes, p.getVidaActual(), !p.getInventario().contiene(pocion));
            return true;
        }
        return false;
    }

}
