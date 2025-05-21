package Visite;

import Musee.*;

public class Libre extends Visite {
    public Salle salleActuelle;

    public Libre(Musee musee) {
        super(musee);
        this.salleActuelle = musee.getSalles().get(0);
    }

    public void ajouterSalle(Salle salle) {
        this.salleActuelle = salle;
        this.listeSalle.add(salle);
    }

    public Salle getSalleActuelle() {
        return this.salleActuelle;
    }
}