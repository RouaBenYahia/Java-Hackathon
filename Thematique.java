import java.utils.ArrayList;

class Thematique extends Visite{
    String theme;
    int indexSalle;

    public Thematique(String theme, Musee musee){
        genereVisite(theme, musee)
    }
    genereVisite(String theme, musee){

    }

    public salleSuivante() throws IndexError{
        if (this.indexSalle <= this.listeSalle.size()){
            this.listeSalle.get(indexSalle+1)
        }
        else{
            throw new IndexError("La visite est terminée");
        }
    }
}