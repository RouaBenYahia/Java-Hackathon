<<<<<<<< HEAD:Oeuvres/Manuscits.java
package Oeuvres;

public class Manuscits extends Oeuvre {

    protected String langue;
    protected int annee;

    public Manuscits(String titre, String auteur, String description, String theme) {
========


public class Manuscrits extends Oeuvre{

    protected String langue;
    protected int annee;
    
    public Manuscrits(String titre, String auteur, String description, String theme) {
>>>>>>>> 15e0ebc (ajout de la méthode getTheme dans la classe Oeuvre):Oeuvres/Manuscrits.java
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
