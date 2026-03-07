package sn.badaradev.app;

import sn.badaradev.app.model.*;
import sn.badaradev.app.model.Module;

public class Main {

    public static void main(String[] args) {
        // ── Polymorphisme & Downcasting ─────────────────────────────────
        // p1 est déclaré de type Personne (parent) mais pointe vers un Etudiant (enfant)
        // → Upcasting automatique : pas besoin de cast explicite
        Personne p1 = new Etudiant("Badara", "badaralo455@gmail.com", "GRGRGRGR");

        // Downcasting : on vérifie d'abord avec instanceof pour éviter une ClassCastException
        // sans ce test, un cast direct pourrait planter à l'exécution si p1 n'était pas un Etudiant
        if (p1 instanceof Etudiant) {
            // Cast explicite Personne → Etudiant pour accéder aux méthodes spécifiques à Etudiant
            Etudiant el = (Etudiant) p1;
            // identite(prefixe) est propre à Etudiant, accessible seulement après le cast
            System.out.println(el.identite("Mat"));
            // carte() est final dans Personne : format garanti, contenu personnalisé par Etudiant
            System.out.println(el.carte());
        }

        // ── Tableau polymorphique via interface Affichable ──────────────
        // Le tableau accepte Etudiant et Module car les deux implémentent Affichable
        // → traitement uniforme sans connaître le type réel de chaque élément
        Affichable[] elements = {
            new Etudiant("Badara", "badara@gmail.com", "GRG123"),
            new Module("INF101", "Programmation Orientée Objet")
        };

        // La JVM choisit à l'exécution la bonne version de afficher() / test()
        // selon le type réel de l'objet → dispatch dynamique (late binding)
        for (Affichable element : elements) {
            System.out.println(element.afficher());
            System.out.println(element.test());
        }

        // ── Notes : association Etudiant + Module + valeur ──────────────
        Module m1 = new Module("INF101", "Programmation Orientée Objet");
        Etudiant e1 = new Etudiant("Badara", "badara@gmail.com", "GRG123");

        // Tableau de notes liées au même étudiant et au même module
        Note[] notes = new Note[]{
            new Note(e1, m1, 15.0),
            new Note(e1, m1, 14.0),
            new Note(e1, m1, 13.0)
        };

        // Affichage combiné : identité de l'étudiant, module, note et mention associée
        for (Note note : notes) {
            System.out.println(e1.identite() + " - " + m1.afficher()
                + " - Note: " + note.getValeur()
                + " - " + note.mention(note.getValeur()));
        }

        // ── equals / hashCode sur Note ──────────────────────────────────
        // Deux notes avec le même module et la même valeur mais des étudiants différents
        // → equals() doit retourner false car les matricules diffèrent
        Etudiant e2 = new Etudiant("Fatima", "Fatima@exemple.com", "GRG124");
        Note n1 = new Note(e1, m1, 15.0);
        Note n2 = new Note(e2, m1, 15.0);
        System.out.println("n1.hashCode() : " + n1.hashCode());
        System.out.println("n2.hashCode() : " + n2.hashCode());
        System.out.println("n1.equals(n2) : " + n1.equals(n2)); // false : e1 ≠ e2 (matricules différents)

        // ── Duo générique : paire de deux types quelconques ─────────────
        // Duo<A, B> : A et B sont des paramètres de type → remplacés à la compilation
        Duo<Module, Double> duo1 = new Duo<>(m1, 13.0); // A = Module, B = Double
        System.out.println("duo1 : " + duo1);

        Duo<String, Etudiant> duo2 = new Duo<>("Hello", e1); // A = String, B = Etudiant
        System.out.println("clé : " + duo2.getA() + ", valeur : " + duo2.getB().identite());

        Duo<Etudiant, String> duo3 = new Duo<>(e1, "Bonjour"); // A = Etudiant, B = String
        System.out.println("clé : " + duo3.getA().identite() + ", valeur : " + duo3.getB());

        // ── TableauxUtils.indexOf : méthode générique de recherche ──────
        // Fonctionne avec n'importe quel type T via equals() → pas de cast, pas de Collections

        // Recherche dans un tableau d'Etudiant
        Etudiant[] etudiants = new Etudiant[]{
            new Etudiant("ousmane", "ousmane@gmail.com", "tddcj"),
            new Etudiant("Khadija", "Khadija@exemple.com", "gether")
        };
        System.out.println(TableauxUtils.indexOf(etudiants, etudiants[0])); // 0
        System.out.println(TableauxUtils.indexOf(etudiants, etudiants[1])); // 1

        // Recherche dans un tableau de Module
        Module[] modules = new Module[]{
            new Module("INF101", "Programmation Orientée Objet"),
            new Module("ANG", "langue anglaise")
        };
        System.out.println(TableauxUtils.indexOf(modules, modules[0])); // 0
        System.out.println(TableauxUtils.indexOf(modules, modules[1])); // 1

        // Recherche dans un tableau de String
        String[] mots = new String[]{"Bonjour", "Hello", "Hola"};
        System.out.println(TableauxUtils.indexOf(mots, "Hello")); // 1
        System.out.println(TableauxUtils.indexOf(mots, "Hola"));  // 2
        System.out.println(TableauxUtils.indexOf(mots, "Salut")); // -1 : absent

        // ── Registre<Etudiant> : stockage typé avec contrôle d'unicité ──
        // Registre<T extends Identifiable> : T doit implémenter Identifiable
        // → garantit l'accès à identifiant() pour détecter les doublons
        System.out.println("\n── Tests Registre<Etudiant> ──");
        
        Registre<Etudiant> regEtu = new Registre<>(5);

        Etudiant re1 = new Etudiant("Alice", "alice@mail.com", "E001");
        Etudiant re2 = new Etudiant("Bob",   "bob@mail.com",   "E002");
        Etudiant re3 = new Etudiant("Clone", "clone@mail.com", "E001"); // même matricule que re1 → doublon

        regEtu.ajouter(re1);
        regEtu.ajouter(re2);
        System.out.println("Taille : " + regEtu.taille()); // 2

        // chercherParId parcourt le tableau interne et compare via identifiant()
        Etudiant trouve = regEtu.chercherParId("E002");
        System.out.println("Trouvé : " + trouve.getnom()); // Bob
        System.out.println("Absent : " + regEtu.chercherParId("E999")); // null : pas dans le registre

        // re3 a le même matricule que re1 → le registre doit lever une exception
        try {
            regEtu.ajouter(re3);
            System.out.println("ERREUR : doublon accepté !");
        } catch (IllegalArgumentException ex) {
            System.out.println("Doublon refusé  : " + ex.getMessage());
        }

        // null interdit : un élément sans référence ne peut pas avoir d'identifiant()
        try {
            regEtu.ajouter(null);
        } catch (IllegalArgumentException ex) {
            System.out.println("Null refusé  : " + ex.getMessage());
        }

        // ── Registre<Module> : même logique, type différent ─────────────
        // Preuve que Registre est réellement générique : fonctionne sans réécriture
        System.out.println("\n── Tests Registre<Module> ──");
        Registre<Module> regMod = new Registre<>(3);

        Module rm1 = new Module("POO",  "INF301");
        Module rm2 = new Module("Algo", "INF201");
        Module rm3 = new Module("Web",  "INF301"); // même code que rm1 → doublon

        regMod.ajouter(rm1);
        regMod.ajouter(rm2);
        System.out.println("Module trouvé : " + regMod.chercherParId("Algo").getLibelle()); // Algo

        // rm3 partage le code "INF301" avec rm1 → rejet attendu
        try {
            regMod.ajouter(rm3);
            System.out.println("ERREUR : doublon accepté !");
        } catch (IllegalArgumentException ex) {
            System.out.println("Doublon module refusé ✅ : " + ex.getMessage());
        }
    }
}