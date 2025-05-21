
package Oeuvres;

public class Manuscrits extends Oeuvre{

    protected String langue;
    protected int annee;
    
    public Manuscrits(String titre, String auteur, String description, String theme) {

        super(titre, auteur, description, theme);
    }

    public String getLangue() {
        return langue;
    }

    public void setLangue(String langue) {
        this.langue = langue;
    }

    public int getAnnee() {
        return annee;
    }

    public void setAnnee(int annee) {
        this.annee = annee;
    }
}
