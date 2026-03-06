package sn.badaradev.app.model;
//Astract est le contraire de final
//Abstract doit etre defini par les enfants alors que 
public abstract class Personne { 
    private final String nom;// finale doit avoir une valeur de debut //avec finale on ne peut pas avoir de setter car on ne peut pas modifier la variable definit en finale 
    private final String email;

     public Personne (String nom, String email){
        if(nom==null || nom.isBlank() ){
            throw new IllegalArgumentException("nom invalide");
        }
        if(email==null || email.isBlank() || !email.contains("@")){
            throw new IllegalArgumentException("email invalide");
        }
        this.nom=nom;
        this.email=email;
    }
    public String getnom(){
        return nom;
    }
    public String getmail(){
        return email;
    }

    public String identite(){
            return this.getnom()+" "+this.getmail();
        }  
        
    public abstract String role();

    public final String carte(){
        return "Carte de "+ role()+" : "+identite();
    }
    

}
