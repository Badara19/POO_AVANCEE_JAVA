package sn.badaradev.app.model;
//identité de Etudiant = matricule uniquement


public class Etudiant extends Personne implements Affichable, Identifiable {
    private final String matricule;

    public Etudiant(String nom, String email, String matricule) {
        super(nom, email);
        if (matricule == null || matricule.isBlank()) {
            throw new IllegalArgumentException("le matricule n'est pas valide");
        }
        this.matricule = matricule;
    }

    @Override
    public String role() {
        return Etudiant.class.getName();
    }

    @Override
    public String identite() {
        return super.identite() + " (matricule: " + matricule + ")";
    }
    
    public String identite(String prefixe){
            return prefixe+" "+ super.identite() + " (matricule: " + matricule + ")";
    }

    public String getMatricule() {
        return matricule;
    }
    @Override
    public String afficher(){
        return "Matricule: " + getMatricule() + "Nom: " + getnom();
    };
    @Override
    public String test(){
        return "test dans etudiant";
    }
    @Override
    public boolean equals(Object o){
        if(this==o) return true;
        if(!(o instanceof  Etudiant)) return false;
        Etudiant e = (Etudiant) o;
        return getMatricule().equals(e.getMatricule());
    }
    @Override
    public int hashCode(){
        return getMatricule().hashCode();
    }
    @Override
    public String identifiant(){
        return getMatricule();
        
    }
    
}

//le polymorphysme tous les formes de classe personne peuvent etre stockes dans personne