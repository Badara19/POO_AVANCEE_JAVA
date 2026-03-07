package sn.badaradev.app.model;
import java.util.ArrayList;
import java.util.List;

public class Registre<T extends Identifiable> {

    private final List<T> elements;
    private final int capacite; // capacité maximale du registre

     public Registre(int capacite) {
        this.capacite = capacite; // ✅ On utilise le paramètre
        this.elements = new ArrayList<>(capacite);
    }

    public void ajouter(T e) {
        if (e == null)
            throw new IllegalArgumentException("Élément null interdit.");
        if (elements.size() >= capacite)
            throw new IllegalStateException("Registre plein.");
        for (T el : elements) {
            if (el.identifiant().equals(e.identifiant()))
                throw new IllegalArgumentException("Doublon : " + e.identifiant());
        }
        elements.add(e);
    }

    public T chercherParId(String id) {
        if (id == null) return null;
        for (T e : elements)
            if (e.identifiant().equals(id)) return e;
        return null;
    }

    public int taille() { return elements.size();

     }
}