package Musee;
import java.util.ArrayList;

public class Sciences extends Musee  {
    protected ArrayList<Discipline> disciplines;


    public Sciences(String nom, String ville, String pays, int nbVisiteurMoyen, int nbVisiteur){

        super(nom, ville, pays, nbVisiteurMoyen, nbVisiteur);
        this.disciplines= new ArrayList<>();
       
    }


    public void ajouterDiscipline(Discipline m ){
        disciplines.add(m);
    } 
    public int getNombreMouvementArtistique(){
        return disciplines.size();
    }

    public void supprimerDiscipline(Discipline m){
       disciplines.remove(m);
    }
    
}
