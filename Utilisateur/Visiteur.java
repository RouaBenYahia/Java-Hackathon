package Utilisateur;
import java.util.ArrayList;

import Musee.*;
import Visite.*;

public class Visiteur extends Utilisateur{
    protected String typeVisite;
    protected Musee musee;
    
    public Visiteur (String nom,String prenom,String pays,int age,String typeVisite){
        super(nom, prenom, pays, age);
        this.typeVisite=typeVisite;


}

ArrayList<Salle> salles=musee.getSalles();
int nbsalles = salles.size();

 public void sedeplacer(Salle salleActuelle){
   /* 
   Salle sallesuivante= Guide.salleSuivante();

    int sallesuivante = Salle.getIndexSalle();
        if(type=="Guidé"){
        if (Salle.sallesvoisines.contains(sallesuivante)) {
            System.out.println("il peut se deplacer");
        }
        else{
            System.out.println("il ne peut pas de deplacer");
        }
    }*/ 

    if(typeVisite=="Libre"){
        // la premiere salle ; 

        Libre libre = new Libre(salleActuelle);
        Salle salleInit = libre.salleActuelle;
        ArrayList<Salle> salles;
        salles = salleInit.getSallesVoisines();
        for (int i =0;i<salles.size();i++){
            System.out.println("La salle disponible pour toi est"+salles.get(i));
        }
    }
    if(typeVisite=="Guide"){
        Guide guide = new Guide(musee,nbsalles);
        Salle s = guide.salleSuivante();
        System.out.println("La salle disponible pour toi est "+s);
        




    }
    if(typeVisite=="Thématique"){

    }



}}
