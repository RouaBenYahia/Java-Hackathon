package Visite;

import java.util.ArrayList;
import Musee.*;

public class Visite {

    Salle salleActuelle;
    int nbSalle;
    ArrayList<Salle> listeSalle;

    public Visite(Musee musee) {
        this.listeSalle = new ArrayList<Salle>();
    }

    public void ajouterSalle(Salle Salle) {
        listeSalle.add(Salle);
        nbSalle = nbSalle + 1;
    }

    public Salle getSalleActuelle() {
        return this.salleActuelle;
    }
}