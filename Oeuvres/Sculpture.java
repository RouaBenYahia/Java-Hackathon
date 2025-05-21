package Oeuvres;

public class Sculpture extends Oeuvre {

    protected String materiaux;
    protected float hauteur;

    public Sculpture(String titre, String auteur, String description, String theme) {
        super(titre, auteur, description, theme);
    }

    public float getHauteur() {
        return hauteur;
    }

    public void setHauteur(float hauteur) {
        this.hauteur = hauteur;
    }

    public String getMateriaux() {
        return materiaux;
    }

    public void setMateriaux(String materiaux) {
        this.materiaux = materiaux;
    }
}
