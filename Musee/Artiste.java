package Musee;
public class Artiste {
    protected String nom;
    protected String prenom;
    public Artiste(String nom,String prenom){
        this.nom=nom;
        this.prenom=prenom;
    }
      public String getNom(){
        return this.nom;
    }
     public  void setNom(String nom1){
        this.nom="";
        nom.concat(nom1);
    
    }

     public String getPrenom(){
        return this.prenom;
    }
     public  void setPrenom(String prenom1){
        this.prenom="";
        nom.concat(prenom1);
    
    }

    
}
