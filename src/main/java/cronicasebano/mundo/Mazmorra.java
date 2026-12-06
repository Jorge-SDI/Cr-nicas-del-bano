package cronicasebano.mundo;

import cronicasebano.personajes.Combatiente;
import cronicasebano.personajes.Enemigo;
import cronicasebano.personajes.Personaje;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Mazmorra = donde un equipo combate por rondas contra una lista de enemigos.
 * primero cada personaje vivo ataca al primer enemigo vivo; después cada
 * enemigo vivo ataca al personaje vivo con menos vida. Cada ataque se guarda.
 * La mazmorra (partida) termina cuando muere todo el equipo o todos los enemigos y, al
 * terminar, disuelve el equipo sin eliminar a los personajes.
 */
public class Mazmorra {
    //límite para evitar peleas infinitas
    //por ejemplo rondas donde nadie se ataca
    public static final int MAXIMO_RONDAS = 100;

    /**
     * Posibles estados de la mazmorra
     */
    public enum Resultado { EN_CURSO, VICTORIA, DERROTA, SIN_VENCEDOR }

    private final String nombre;
    private final Equipo equipo;
    private final List<Personaje> participantes;
    private final List<Enemigo> enemigos;
    private final Suelo suelo;
    private final List<RegistroCombate> historial = new ArrayList<>();
    private int ronda;
    private Resultado resultado = Resultado.EN_CURSO;

    public Mazmorra(String nombre, Equipo equipo, List<Enemigo> enemigos) {
        if (equipo.estaDisuelto()) {
            throw new IllegalArgumentException("El equipo no tiene miembros");
        }
        //hay personajes pero no enemigos
        if (enemigos == null || enemigos.isEmpty()) {
            throw new IllegalArgumentException("La mazmorra necesita al menos un enemigo");
        }
        this.nombre = nombre;
        this.equipo = equipo;
        // guardamos una propia copia de los participantes porque cuando el equipo se disuelva,
        // su lista quedará vacía, pero la mazmorra debe saber quiénes pelearon.
        this.participantes = new ArrayList<>(equipo.getMiembros());
        this.enemigos = new ArrayList<>(enemigos);
        this.suelo = new Suelo(nombre);
        // cada personaje queda ubicado en el suelo de la mazmorra: ahí caerán sus objetos si muere.
        for (Personaje p : participantes) {
            p.ubicarEn(suelo);
        }
    }

    /**
     * Ejecuta una ronda completa de combate.
     */
    public List<RegistroCombate> ejecutarRonda() {
        List<RegistroCombate> deLaRonda = new ArrayList<>();
        if (estaTerminada()) {
            return deLaRonda; // ya terminó, no hay más ataques
        }
        ronda++;

        // turno del equipo: cada personaje vivo ataca al primer enemigo vivo.
        for (Personaje p : participantes) {
            Enemigo objetivo = primerEnemigoVivo();
            if (p.estaVivo() && objetivo != null) {
                deLaRonda.add(combatir(p, objetivo));
            }
        }

        // turno de los enemigos: cada enemigo vivo ataca al personaje vivo con menos vida.
        for (Enemigo e : enemigos) {
            Personaje objetivo = personajeMasDebil();
            if (e.estaVivo() && objetivo != null) {
                deLaRonda.add(combatir(e, objetivo));
            }
        }
        verificarFin();
        return deLaRonda;
    }

    //ejecutar rondas hasta que la mazmorra termine
    public Resultado ejecutar() {
        while (!estaTerminada()) {
            ejecutarRonda();
        }
        return resultado;
    }

    //ataque entre dos combatientes
    //se registra en el historial
    private RegistroCombate combatir(Combatiente atacante, Combatiente objetivo) {
        int dano = atacante.atacar(objetivo);
        RegistroCombate registro = new RegistroCombate(ronda, atacante.getNombre(), objetivo.getNombre(),
                dano, !objetivo.estaVivo());
        historial.add(registro);
        return registro;
    }

    //revisa si a algún bando ya no le quedan personajes en pie
    private void verificarFin() {
        boolean equipoVivo = false;
        for (Personaje p : participantes) {
            if (p.estaVivo()) {
                equipoVivo = true;
            }
        }
        boolean enemigosVivos = primerEnemigoVivo() != null;

        //si no quedan enemigos, se concede la victoria
        if (!enemigosVivos) {
            terminar(Resultado.VICTORIA);
        } else if (!equipoVivo) {
            //si ya no hay personajes vivos, se ha perdido la partida
            terminar(Resultado.DERROTA);
        } else if (ronda >= MAXIMO_RONDAS) {
            //si pasado las 100 rondas ambos lados siguen en pie
            //la partida termina sin un ganador
            terminar(Resultado.SIN_VENCEDOR);
        }
    }

    private void terminar(Resultado resultadoFinal) {
        resultado = resultadoFinal;
        equipo.disolver(); //se borra el equipo, pero no los personajes
    }

    //regla: atacar al primer enemigo vivo
    private Enemigo primerEnemigoVivo() {
        for (Enemigo e : enemigos) {
            if (e.estaVivo()) {
                return e;
            }
        }
        return null;
    }

    //regla: un enemigo ataca al personaje más débil
    private Personaje personajeMasDebil() {
        Personaje masDebil = null;
        for (Personaje p : participantes) {
            //toma al primer personaje como el más débil
            //después compara la vida de los restantes con el más débil inicial
            if (p.estaVivo() && (masDebil == null || p.getVidaActual() < masDebil.getVidaActual())) {
                masDebil = p;
            }
        }
        return masDebil;
    }

    //verificar si una partida ya terminó
    public boolean estaTerminada() {
        return resultado != Resultado.EN_CURSO;
    }

    //obtener el historial completo de una mazmorra
    //se devuelve un copia de la lista de los eventos originales
    public List<RegistroCombate> getHistorial() {
        return Collections.unmodifiableList(historial);
    }

    public Resultado getResultado() {
        return resultado;
    }

    public int getRonda() {
        return ronda;
    }

    public Suelo getSuelo() {
        return suelo;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    //registro de los personajes que entraron a la mazmorra
    public List<Personaje> getParticipantes() {
        return Collections.unmodifiableList(participantes);
    }

    //registro de los enemigos que entraron a la mazmorra
    public List<Enemigo> getEnemigos() {
        return Collections.unmodifiableList(enemigos);
    }

    //nombre de la mazmorra (se puede personalizar)
    public String getNombre() {
        return nombre;
    }
}
