package Musee;

import java.util.ArrayList;

public class Salle {

    protected String theme;
    protected int nbVisiteur;
    protected int nbVisiteurMoyen;
    protected boolean SalleAccessible;
    protected ArrayList<Salle> sallesvoisines;
    protected int indexSalle ;

    public Salle(String theme, int nbVisiteurMoyen, int nbVisiteur, boolean SalleAccessible,int indexSalle) {
        this.theme = theme;
        this.nbVisiteur = nbVisiteur;
        this.nbVisiteurMoyen = nbVisiteurMoyen;
        this.SalleAccessible = SalleAccessible;
        this.sallesvoisines = new ArrayList<>();
        this.indexSalle=indexSalle;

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

    public ArrayList<Salle> getSallesVoisines(){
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

    public boolean getSalleAccessible() {
        return this.SalleAccessible;
    }

    public void SalleAccessible(boolean SalleAccessible) {
        this.SalleAccessible = SalleAccessible;
    }


    public  int getIndexSalle(){
        return this.indexSalle;
    }
    public int calculernbVisiteurMoyen(){

    }

}
