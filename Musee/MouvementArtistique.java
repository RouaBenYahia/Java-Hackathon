package Musee;

public class MouvementArtistique {
    protected String nom;

    public MouvementArtistique(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return this.nom;
    }

    public void setNom(String nom1) {
        this.nom = "";
        nom.concat(nom1);

    }

}
