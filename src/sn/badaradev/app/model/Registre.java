package sn.badaradev.app.model;

public class Registre<T extends Identifiable> {

    private final T[] elements;
    private int taille;

    @SuppressWarnings("unchecked")
    public Registre(int capacite) {
        // Cast contrôlé : Java interdit new T[n] à cause de l'effacement de type.
        // On crée un Object[] et on le cast en T[]. Sûr ici car ce tableau
        // n'est jamais exposé à l'extérieur — seul Registre y accède.
        this.elements = (T[]) new Object[capacite];
        this.taille = 0;
    }

    public void ajouter(T e) {
        if (e == null) {
            throw new IllegalArgumentException("Élément null interdit.");
        }
        if (taille >= elements.length) {
            throw new IllegalStateException("Registre plein.");
        }
        // Refus des doublons par identifiant
        for (int i = 0; i < taille; i++) {
            if (elements[i].identifiant().equals(e.identifiant())) {
                throw new IllegalArgumentException(
                    "Doublon détecté : identifiant '" + e.identifiant() + "' déjà présent."
                );
            }
        }
        elements[taille++] = e;
    }

    public T chercherParId(String id) {
        if (id == null) return null;
        for (int i = 0; i < taille; i++) {
            if (elements[i].identifiant().equals(id)) {
                return elements[i];
            }
        }
        return null;
    }

    public int taille() {
        return taille;
    }
}
