package Musee;

import java.util.ArrayList;


public class Art_decoratif extends Musee {
    boolean design_contemporain;
    protected ArrayList<Styledecoratif > stylesdecoratifs;

      public Art_decoratif(String nom, String ville, String pays, int nbVisiteurMoyen, int nbVisiteur){
        super(nom, ville, pays, nbVisiteurMoyen, nbVisiteur);
        this.stylesdecoratifs= new ArrayList<>();
    
    }   
    public void ajouterStyledecoratif(Styledecoratif m ){
       stylesdecoratifs.add(m);
    } 
    public int getNombreStyledecoratif(){
        return stylesdecoratifs.size();
    }

    public void supprimerStyledecoratif(Styledecoratif m){
       stylesdecoratifs.remove(m);
    }


    public boolean getdesign_contemporain(){
        return this.design_contemporain;
    }
    public void  setDesign(boolean design){
        this.design_contemporain=design;

    }



      


}
