package Visite;

import Musee.*;
import java.util.ArrayList;

public class Thematique extends Visite {
    String theme;
    int indexSalle;

    public Thematique(String theme, Musee musee) {
        genereVisite(theme, musee);
    }

    void genereVisite(String theme, Musee musee) {
        ArrayList<Salle> listeSalles = musee.getSalles(); // On recupere toute les salles d'un musée
        ArrayList<Salle> sallesTheme = new ArrayList<Salle>();
        for (int i = 0; i < listeSalles.size(); i++) {
            if (listeSalles.get(i).getTheme() == theme) {
                sallesTheme.add(listeSalles.get(i)); // On recupere les salles du bon theme
            }
        }
        super.ajouterSalle(sallesTheme.get(0)); // Premiere salle du theme

        // A FAIRE : Parcours des salle en direction des salle du theme
    }

    public Salle salleSuivante() throws ArrayIndexOutOfBoundsException {
        if (this.indexSalle <= this.listeSalle.size()) {
            return this.listeSalle.get(indexSalle + 1);
        } else {
            throw new ArrayIndexOutOfBoundsException("La visite est terminée");
        }
    }
}