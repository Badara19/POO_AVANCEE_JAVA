package sn.badaradev.app.model;
    public interface Affichable { // utilisation du mot cle interface pour montrer que la classe est une interface 
    public String afficher();
    default String test(){ //methode par defaut dans une interface 
        return "test";
    }
}
