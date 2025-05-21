import java.util.ArrayList;

class Thematique extends Visite {
    String theme;
    int indexSalle;

    public Thematique(String theme, Musee musee) {
        genereVisite(theme, musee);
    }

    void genereVisite(String theme, musee){

    }

    public Salle salleSuivante() throws ArrayIndexOutOfBoundsException{
        if (this.indexSalle <= this.listeSalle.size()){
            this.listeSalle.get(indexSalle+1)
        }
        else{
            throw new ArrayIndexOutOfBoundsException("La visite est terminée");
        }
    }
}