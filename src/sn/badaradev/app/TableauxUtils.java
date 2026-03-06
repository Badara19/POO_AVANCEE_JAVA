package sn.badaradev.app;

public class TableauxUtils {
    public static <T> int indexOf(T[] tab, T cible) {
        if (tab == null) {
            throw new IllegalArgumentException("Le tableau ne peut pas être nul");
        }
        if (cible == null) {
            throw new IllegalArgumentException("La cible ne peut pas être nulle");
        }
        for (int i = 0; i < tab.length; i++) {
            if (tab[i].equals(cible)) {
                return i;
            }
        }
        return -1; // retourne -1 si la cible n'est pas trouvée
    }
}
