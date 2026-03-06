package sn.badaradev.app.model;
//identité de Module = code uniquement
public class Module implements Affichable, Identifiable {
    private String code;
    private String libelle;
    public Module(String code, String libelle){
        if (code==null || code.isBlank() || libelle==null || libelle.isBlank()){
            throw new IllegalArgumentException("Le code ou le libelle saisit n\'est pas correct");
        }
        this.code=code;
        this.libelle=libelle;
    }
    public String getCode() {
        return code;
    }

    public String getLibelle() {
        return libelle;
    }

    public String afficher(){
        return "Module :" + code + "Identite: " + libelle;
    }
    @Override
    public boolean equals(Object o){
        if(this==o) return true;
        if(!(o instanceof  Module)) return false;
        Module m = (Module) o;
        return getCode().equals(m.getCode());
    }
    @Override
    public int hashCode(){
        return getCode().hashCode();
    }
    @Override
    public String identifiant(){
        return getCode();
    }

    
}

