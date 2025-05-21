package Utilisateur;
import java.util.ArrayList;

import Musee.*;
import Visite.*;

public class Visiteur extends Utilisateur{
    protected String typeVisite;
    
    public Visiteur  (String nom,String prenom,String pays,int age,String typeVisite){
        super(nom, prenom, pays, age);
        this.typeVisite=typeVisite;


}

 public void sedeplacer(){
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
        Libre libre = new Libre(null);
        Salle salleInit = libre.salleActuelle;
        ArrayList<Salle> salles;
        salles = salleInit.getSallesVoisines();
    }
    if(typeVisite=="Guide"){


    }
    if(typeVisite=="Thématique"){
        
    }



}}
