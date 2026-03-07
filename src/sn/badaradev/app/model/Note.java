package sn.badaradev.app.model;
//identité de Note = couple (etudiant.matricule, module.code)
public class Note {
    private  Etudiant etudiant ;
    private final Module module ;
    private double valeur;// double est un type primitif, pas besoin de validation de nullité, mais on peut valider la plage de valeurs.(char, int, float, long)
    
    public Note(Etudiant etudiant, Module module, double valeur) {
        if (etudiant == null) {
            throw new IllegalArgumentException("L'étudiant ne peut pas être nul");
        }
        if (module == null) {
            throw new IllegalArgumentException("Le module ne peut pas être nul");
        }
        if (valeur < 0 || valeur > 20) {
            throw new IllegalArgumentException("La valeur de la note doit être comprise entre 0 et 20");
        }
        this.etudiant = etudiant;
        this.module = module;
        this.valeur = valeur;
    }
    public void setValeur(double valeur) {
        if (valeur < 0 || valeur > 20) {
            throw new IllegalArgumentException("La valeur de la note doit être comprise entre 0 et 20");
        }
        this.valeur = valeur;
    }
    public boolean estValidee(double valeur){
        return valeur >= 10;
    }
    public String mention(double valeur){
        if (valeur < 10) {
            return "Ajourné";
        } else if (valeur < 12) {
            return "Passable";
        } else if (valeur < 14) {
            return "Assez Bien";
        } else if (valeur < 16) {
            return "Bien";
        } else {
            return "Très Bien";
        }
    }
    public double getValeur() {
        return valeur;
    }
    @Override
    public boolean equals(Object o){
        if(this==o) return true;
        if(!(o instanceof  Note)) return false;
        Note n = (Note) o;
        return getEtudiant().getMatricule().equals(n.getEtudiant().getMatricule()) && getModule().getCode().equals(n.getModule().getCode());
    }
    @Override
    public int hashCode(){
        return java.util.Objects.hash(getEtudiant().getMatricule(), getModule().getCode());
    }
    public Etudiant getEtudiant() {
        return etudiant;
    }

    public Module getModule() {
        return module;
    }

}
