import java.util.ArrayList;

class Guide extends Visite {
    int indexSalle;

    public Salle salleSuivante() throws ArrayIndexOutOfBoundsException{
        if (this.indexSalle <= this.listeSalle.size()){
            this.listeSalle.get(indexSalle+1)
        }
        else{
            throw new ArrayIndexOutOfBoundsException("La visite est terminée");
        }
    }
}