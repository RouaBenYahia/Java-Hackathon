package Utilisateur;

import java.util.ArrayList;

import Musee.*;
import Visite.*;

public class Visiteur extends Utilisateur {
    protected Visite visite;
    protected String typeVisite;
    protected Musee musee;

    public Visiteur(String nom, String prenom, String pays, int age, String typeVisite, Musee musee) {
        super(nom, prenom, pays, age);
        if (typeVisite == "Libre") {
            System.out.println("a");
            this.visite = new Libre(musee);
        }
        if (typeVisite == "Guide") {
            System.out.println("b");

            this.visite = new Guide(musee, 10);
        } else {
            System.out.println("c");

            this.visite = new Thematique(typeVisite, musee);
        }
        this.typeVisite = typeVisite;

    }

    public void seDeplacer() {
        /*
         * Salle sallesuivante= Guide.salleSuivante();
         * 
         * int sallesuivante = Salle.getIndexSalle();
         * if(type=="Guidé"){
         * if (Salle.sallesvoisines.contains(sallesuivante)) {
         * System.out.println("il peut se deplacer");
         * }
         * else{
         * System.out.println("il ne peut pas de deplacer");
         * }
         * }
         */

        if (typeVisite == "Libre") {
            ArrayList<Salle> voisin;
            voisin = visite.getSalleActuelle().getSalleVoisines();

            // Deplacement aleatoire
            int randomSalleIndex = (int) (Math.random() * voisin.size());
            Salle actuel = voisin.get(randomSalleIndex);
            this.visite.ajouterSalle(actuel);

        }
        if (typeVisite == "Guide") {

        }
        if (typeVisite == "Thématique") {

        }

    }

    public String toString() {
        return "Je suis " + this.nom + " " + this.prenom + " et je suis une viste " + this.typeVisite
                + ". \n Je suis actuellement dans la salle " + this.visite.getSalleActuelle();
    }
}
