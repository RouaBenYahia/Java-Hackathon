package Visite;

import Musee.*;

public class Guide extends Visite {
    int indexSalle;

    public Salle salleSuivante() throws ArrayIndexOutOfBoundsException {
        if (this.indexSalle <= this.listeSalle.size()) {
            return this.listeSalle.get(indexSalle + 1);
        } else {
            throw new ArrayIndexOutOfBoundsException("La visite est terminée");
        }
    }
}