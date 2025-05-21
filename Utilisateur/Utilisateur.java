package Utilisateur;

public class Utilisateur {
    protected String nom;
    protected String prenom;
    protected String pays;
    protected int age;

    public Utilisateur(String nom,String prenom,String pays,int age){
        this.nom=nom;
        this.prenom=prenom;
        this.pays=pays;
        this.age=age;
    }
    public String getNom(){
        return this.nom;
    }
     public String getPrenom(){
        return this.prenom;
    }
     public String getPays(){
        return this.pays;
    }
      public int getAge(){
        return this.age;
    }
     public void setNom(String nom1){
        this.nom="";
        nom.concat(nom1);
    
    }

      public  void setPrenom(String pr1){
        this.prenom="";
        prenom.concat(pr1);
    
    }
     public  void setPays(String pays1){
        this.pays="";
        pays.concat(pays1);
    
    } 

    public void setAge(int age){
        this.age=age;

    }

    
}
