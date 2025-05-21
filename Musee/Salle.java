package Musee;

import java.util.ArrayList;

public class Salle {

    protected String theme;
    public String nom;
    protected int nbVisiteur;
    protected int nbVisiteurMoyen;
    protected ArrayList<Salle> sallesvoisines;
    protected int indexSalle;

    public Salle(String nom, String theme, int nbVisiteurMoyen, int nbVisiteur, int indexSalle) {
        this.nom = nom;
        this.theme = theme;
        this.nbVisiteur = nbVisiteur;
        this.nbVisiteurMoyen = nbVisiteurMoyen;
        this.sallesvoisines = new ArrayList<Salle>();
        this.indexSalle = indexSalle;

    }

    public String getTheme() {
        return this.theme;
    }

    public int getnbVisiteurMoyen() {
        return this.nbVisiteurMoyen;
    }

    public int getnbVisiteur() {
        return this.nbVisiteur;
    }

    public void setTheme(String nom1) {
        this.theme = "";
        theme.concat(nom1);

    }

    public void ajouterSalleVoisine(Salle sv) {
        sallesvoisines.add(sv);
    }

    public ArrayList<Salle> getSalleVoisines() {
        return sallesvoisines;
    }

    public void supprimerSalleVoisine(Salle sv) {
        sallesvoisines.remove(sv);
    }

    public void entrer() {
        this.nbVisiteur = nbVisiteur + 1;
    }

    public void sortir() {
        this.nbVisiteur = nbVisiteur - 1;
    }

    public int getIndexSalle() {
        return this.indexSalle;
    }

    public int calculernbVisiteurMoyen() {
        return 0;
    }

    public String toString() {
        String resultat = this.nom + " est de theme " + this.theme + " et permet d'acceder a ";
        for (int i = 0; i < this.sallesvoisines.size(); i++) {
            resultat = resultat + this.sallesvoisines.get(i).nom + ", ";
        }
        return resultat + "\n";
    }
}
