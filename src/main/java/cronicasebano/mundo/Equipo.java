package cronicasebano.mundo;

import cronicasebano.excepciones.CombatienteEliminadoException;
import cronicasebano.excepciones.EquipoLlenoException;
import cronicasebano.personajes.Personaje;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Equipo {
    public static final int MAXIMO_MIEMBROS = 3;
    private final String nombre;
    private final List<Personaje> miembros = new ArrayList<>();

    public Equipo(String nombre) {
        this.nombre = nombre;
    }

    //agregar un personaje al equipo, si ya estaba en otro, primero se sale de ese para unirse al nuevo
    public void agregar(Personaje personaje) {
        //si el personaje ya está en el equipo
        if (miembros.contains(personaje)) {
            return;
        }
        //si el personaje está muerto
        if (!personaje.estaVivo()) {
            throw new CombatienteEliminadoException(personaje.getNombre() + " está eliminado y no puede unirse a un equipo");
        }
        //si se agrega un cuarto miembro
        if (miembros.size() >= MAXIMO_MIEMBROS) {
            throw new EquipoLlenoException(String.format(
                    "El equipo '%s' ya tiene %d miembros; no se puede agregar a %s",
                    nombre, MAXIMO_MIEMBROS, personaje.getNombre()));
        }
        //si ya estaba en otro equipo, primero sale de el (cambio de equipo)
        Equipo anterior = personaje.getEquipo();
        if (anterior != null) {
            anterior.quitar(personaje);
        }
        miembros.add(personaje);
        personaje.asignarEquipo(this);
    }

    //sacar del equipo al personaje
    public boolean quitar(Personaje personaje) {
        boolean estaba = miembros.remove(personaje);
        if (estaba) {
            personaje.asignarEquipo(null);
        }
        return estaba;
    }

    //eliminar el equipo
    //los personajes siguen existiendo fuera del equipo (agregación)
    public void disolver() {
        // creamos y recorremos una copia porque quitar() modifica la lista original mientras avanzamos
        List<Personaje> copia = new ArrayList<>(miembros);
        for (Personaje p : copia) {
            quitar(p);
        }
    }

    //verificar si el personaje está en el equipo
    public boolean contiene(Personaje personaje) {
        return miembros.contains(personaje);
    }

    //obtenemos los miembros del equipo actual
    //devolvemos una copia de la lista original para evitar fugas de encapsulamiento
    public List<Personaje> getMiembros() {
        return Collections.unmodifiableList(miembros);
    }

    //verificar si el equipo se eliminó correctamente
    public boolean estaDisuelto() {
        return miembros.isEmpty();
    }

    //verificar si aún hay miembros vivos del equipo
    public boolean hayMiembrosVivos() {
        for (Personaje p : miembros) {
            if (p.estaVivo()) {
                return true;
            }
        }
        return false;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        // arma un texto como: Equipo 'Alba' [Thorgar, Elyra]
        String texto = "Equipo '" + nombre + "' [";
        for (int i = 0; i < miembros.size(); i++) {
            if (i > 0) {
                texto += ", ";
            }
            texto += miembros.get(i).getNombre();
        }
        return texto + "]";
    }
}
