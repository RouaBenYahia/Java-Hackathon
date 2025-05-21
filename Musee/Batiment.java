package Musee;
import java.util.ArrayList;

public class Batiment {
    protected String nom;
    protected int nbVisiteur;
    protected int nbVisiteurMoyen; 
    protected ArrayList<Niveau> niveaux;

     public Batiment(String nom,int nbVisiteurMoyen,int nbVisiteur){
        this.nom=nom;
        this.nbVisiteur=nbVisiteur;
        this.nbVisiteurMoyen=nbVisiteurMoyen;
        this.niveaux= new ArrayList<>();
    }
    public String getNom(){
        return this.nom;
    }

     

    public int getnbVisiteurMoyen(){
        return this.nbVisiteurMoyen;
    }
    public int getnbVisiteur(){
        return this.nbVisiteur;
    }

    public  void setNom(String nom1){
        this.nom="";
        nom.concat(nom1);
    
    }

    
    public void ajouterNiveau(Niveau n ){
        niveaux.add(n);
    } 
    public int getNombreNiveaux(){
        return niveaux.size();
    }

    public void supprimerNiveau(Niveau n ){
        niveaux.remove(n);
    }
    




    
}
