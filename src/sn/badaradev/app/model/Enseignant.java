package sn.badaradev.app.model;

public class Enseignant extends Personne {
    private final String numeroSomme;

    public Enseignant(String nom, String email,String numeroSomme ){
        super(nom, email);
        if (numeroSomme == null || numeroSomme.isBlank()) {
            throw new IllegalArgumentException("La saisit de numeroSomme est incorrect ");
        }
        this.numeroSomme=numeroSomme;
    }
    @Override
    public String role(){
        return Enseignant.class.getName();
    }
    @Override
    public String identite(){
        return getnumeroSomme()+identite();
    }
    public String getnumeroSomme(){
        return numeroSomme; 
    }

    

}
