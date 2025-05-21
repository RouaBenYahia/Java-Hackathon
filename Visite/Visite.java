package Visite;

import java.util.ArrayList;
import Musee.*;

public class Visite {

    Salle salleActuelle;
    int nbSalle;
    ArrayList<Salle> listeSalle;

    public void ajouterSalle(Salle Salle) {
        listeSalle.add(Salle);
        nbSalle = nbSalle + 1;
    }

    public Salle getSalleActuelle() {
        return this.salleActuelle;
    }
}