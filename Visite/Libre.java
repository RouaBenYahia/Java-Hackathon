package Visite;

import Musee.*;

public class Libre extends Visite {
    public Salle salleActuelle;

    public Libre(Salle salleInit) {
        this.salleActuelle = salleInit;
    }
    
    public void ajouterSalle(Salle salle) {
        super.ajouterSalle(salle);
    }
}