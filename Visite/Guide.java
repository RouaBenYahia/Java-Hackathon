package Visite;

import Musee.*;
import java.util.ArrayList;

public class Guide extends Visite {
    int indexSalle;

    public Guide(Musee musee, int nbSalle) {
        Salle actuel = musee.getSalles().get(0); // Premiere salle du musée
        this.salleActuelle = actuel;
        super.ajouterSalle(actuel); // On l'ajoute a la liste des salle de la visite
        for (int i = 0; i < nbSalle - 1; i++) { // On repete pour le nombre de salle souhaite dans la visite
            ArrayList<Salle> voisin = actuel.getSalleVoisines();
            int randomSalleIndex = (int) (Math.random() * voisin.size()); // On choisit une salle aleatoirement
                                                                          // accesible par la salle actuelle
            actuel = voisin.get(randomSalleIndex);
            super.ajouterSalle(actuel);
        }
    }

    public Salle salleSuivante() throws ArrayIndexOutOfBoundsException {
        if (this.indexSalle <= this.listeSalle.size()) {
            return this.listeSalle.get(indexSalle + 1);
        } else {
            throw new ArrayIndexOutOfBoundsException("La visite est terminée");
        }
    }
}