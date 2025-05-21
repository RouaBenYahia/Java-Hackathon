package Musee;
import java.util.ArrayList;

public class HistoireNaturelle extends Musee  {
    protected ArrayList<Collection> collections;
    protected ArrayList<Specimentvivant > specimentvivants;
    public HistoireNaturelle (String nom, String ville, String pays, int nbVisiteurMoyen, int nbVisiteur){
        super(nom, ville, pays, nbVisiteurMoyen, nbVisiteur);
        this.collections= new ArrayList<>();
        this.specimentvivants= new ArrayList<>();
       
    }

    public void ajouterCollection(Collection m ){
        collections.add(m);
    } 
    public int getNombreCollection(){
        return collections.size();
    }

    public void supprimerCollection(Collection m){
       collections.remove(m);
    }



     public void ajouterSpecimentvivant(Specimentvivant m ){
        specimentvivants.add(m);
    } 
    public int getNombreSpecimentvivant(){
        return specimentvivants.size();
    }

    public void supprimerSpecimentvivant(Specimentvivant m){
       specimentvivants.remove(m);
    }




    
}
