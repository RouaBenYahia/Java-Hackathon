package Visite;

import Musee.*;

public class Libre extends Visite {
    public Salle salleActuelle;

    public Libre(Musee musee) {
        System.out.println(musee.getSalles());
        this.salleActuelle = musee.getSalles().get(0);
    }

    public void ajouterSalle(Salle salle) {
        super.ajouterSalle(salle);
    }
}