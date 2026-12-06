package cronicasebano.mundo;

import cronicasebano.objetos.Objeto;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

//aquí es donde caen los objetos que suelta un personaje al morir
public class Suelo {
    private final String lugar;
    private final List<Objeto> objetos = new ArrayList<>();

    public Suelo(String lugar) {
        this.lugar = lugar;
    }

    //la lista copiada con los objetos que soltó el personaje
    public void soltar(Collection<Objeto> caidos) {
        objetos.addAll(caidos);
    }

    //recoger un objeto del suelo (si se recogió)
    public boolean recoger(Objeto objeto) {
        return objetos.remove(objeto);
    }

    //objetos que hay tirados en el suelo
    public List<Objeto> getObjetos() {
        return Collections.unmodifiableList(objetos);
    }

    public String getLugar() {
        return lugar;
    }

    @Override
    public String toString() {
        return "Suelo de " + lugar + ": " + objetos;
    }
}
