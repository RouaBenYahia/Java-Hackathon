package Musee;
public class Styledecoratif {
     protected String nom;
    public Styledecoratif(String nom){
        this.nom=nom;
    }
      public String getNom(){
        return this.nom;
    }
    public  void setNom(String nom1){
        this.nom="";
        nom.concat(nom1);
    
    }
    
}
