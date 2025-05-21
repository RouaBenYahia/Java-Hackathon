package Musee;
import java.util.ArrayList;

public class BeauxArts  extends Musee {
    protected ArrayList<MouvementArtistique> mouvementsartistiques;
    protected ArrayList<Artiste> artistes;


    public BeauxArts (String nom, String ville, String pays, int nbVisiteurMoyen, int nbVisiteur){
        super(nom, ville, pays, nbVisiteurMoyen, nbVisiteur);
        this.mouvementsartistiques= new ArrayList<>();
        this.artistes= new ArrayList<>();
    }

     public void ajouterArtiste(Artiste s ){
        artistes.add(s);
    } 
    public int getNombreArtistes(){
        return artistes.size();
    }

    public void supprimerArtiste(Artiste s  ){
        artistes.remove(s);
    }


     public void ajouterMouvementArtistique(MouvementArtistique m ){
        mouvementsartistiques.add(m);
    } 
    public int getNombreMouvementArtistique(){
        return mouvementsartistiques.size();
    }

    public void supprimerMouvementArtistique(MouvementArtistique m){
        mouvementsartistiques.remove(m);
    }

    
}
