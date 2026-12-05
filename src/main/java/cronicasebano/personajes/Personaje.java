package cronicasebano.personajes;

import cronicasebano.excepciones.CombatienteEliminadoException;
import cronicasebano.excepciones.ObjetoNoEncontradoException;
import cronicasebano.mundo.Equipo;
import cronicasebano.mundo.Suelo;
import cronicasebano.objetos.Arma;
import cronicasebano.objetos.Inventario;
import cronicasebano.objetos.Objeto;

import java.util.List;

public abstract class Personaje extends Combatiente {
    private Inventario inventario;
    private Equipo equipo;
    private Suelo suelo;
    private Arma armaEquipada;

    public Personaje(String nombre, int vidaMaxima, int nivel, double capacidadInventario) {
        super(nombre, vidaMaxima, nivel);
        this.inventario = new Inventario(capacidadInventario);
    }

    //usar objeto del inventario
    //el objeto a usar debe estar en el inventario
    public void usarObjeto(Objeto objeto) {
        Inventario inv = getInventario();
        if (!inv.contiene(objeto)) {
            throw new ObjetoNoEncontradoException(objeto.getNombre() + " no está en el inventario de " + getNombre());
        }
        //usar el objeto del parametro
        objeto.usar(this);
        //si es de uso unico, se elimina tras su uso, ej: pociones
        if (objeto.seConsumeAlUsar()) {
            inv.quitar(objeto);
        }
    }

    //equipar una arma que está dentro del inventario
    public void equiparArma(Arma arma) {
        if (!getInventario().contiene(arma)) {
            throw new ObjetoNoEncontradoException(arma.getNombre() + " no está en el inventario de " + getNombre());
        }
        this.armaEquipada = arma;
    }

    //obtener el arma que posee nuestro personaje
    public Arma getArmaEquipada() {
        // Si el arma ya no está en el inventario (se quitó o tiró), deja de estar equipada.
        if (armaEquipada != null && inventario != null && !inventario.contiene(armaEquipada)) {
            armaEquipada = null;
        }
        return armaEquipada;
    }

    /** El daño del arma equipada se suma a cada ataque; sin arma no suma nada. */
    @Override
    protected int danoAdicional() {
        Arma arma = getArmaEquipada();
        if (arma == null) {
            return 0;
        }
        return arma.getDanoBase();
    }

    /**
     * Al morir, el inventario deja de existir y sus objetos caen al suelo.
     * el personaje sigue existiendo, pero ya sin inventario.
     */
    @Override
    protected void alSerEliminado() {
        //sacamos todos los objetos del inventario (los objetos siguen existiendo).
        List<Objeto> Itemscaidos = inventario.vaciar();
        // los objetos quedan en el suelo donde está el personaje (los suelta).
        if (suelo != null) {
            suelo.soltar(Itemscaidos);
        }
        // el inventario deja de existir (una demostración de composición)
        inventario = null;
        armaEquipada = null;
    }

    //obtener el inventario del personaje
    public Inventario getInventario() {
        if (inventario == null) {
            throw new CombatienteEliminadoException("El inventario de " + getNombre() + " ya no existe");
        }
        return inventario;
    }

    public boolean tieneInventario() {
        return inventario != null;
    }

    //coloca al personaje en un suelo (mapa o mazmorra) donde caerán sus objetos al morir.
    public void ubicarEn(Suelo suelo) {
        this.suelo = suelo;
    }

    //donde está ubicado el personaje
    public Suelo getSuelo() {
        return suelo;
    }

    //equipo en donde está el personaje (si no está en ninguno, devuelve null)
    public Equipo getEquipo() {
        return equipo;
    }


    public void asignarEquipo(Equipo nuevo) {
        // estas validaciones evitan que el personaje y el equipo "no estén de acuerdo"
        // (por ejemplo, que el personaje diga que está en un equipo que no lo tiene en su lista).
        if (nuevo != null && !nuevo.contiene(this)) {
            throw new IllegalStateException("Use Equipo.agregar(personaje) para unirse a un equipo");
        }
        if (nuevo == null && equipo != null && equipo.contiene(this)) {
            throw new IllegalStateException("Use Equipo.quitar(personaje) para salir del equipo");
        }
        this.equipo = nuevo;
    }

    @Override
    public String toString() {
        return super.toString() + (estaVivo() ? "" : " [ELIMINADO]");
    }
}
