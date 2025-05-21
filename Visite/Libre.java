package Visite;

import Musee.*;

class Libre extends Visite {

    Salle salleActuelle;

    public Libre(Salle salleInit) {
        this.salleActuelle = salleInit;
    }

    public void ajouterSalle(Salle salle) {
        super.ajouterSalle(salle);
    }
}