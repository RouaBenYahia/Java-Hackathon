package Musee;
import java.util.ArrayList;

public class Histoire extends Musee  {
    protected ArrayList<Periodehistorique > periodeshistpriques;

    
    public Histoire (String nom, String ville, String pays, int nbVisiteurMoyen, int nbVisiteur){

        super(nom, ville, pays, nbVisiteurMoyen, nbVisiteur);
        this.periodeshistpriques= new ArrayList<>();
       
    }

     public void ajouterPeriode(Periodehistorique m ){
        periodeshistpriques.add(m);
    } 
    public int getNombreMouvementArtistique(){
        return periodeshistpriques.size();
    }

    public void supprimerPeriode(Periodehistorique m){
       periodeshistpriques.remove(m);
    }
}
