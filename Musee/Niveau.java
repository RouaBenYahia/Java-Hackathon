package Musee;

import java.util.ArrayList;

public class Niveau {
    protected int numero;
    protected int nbVisiteur;
    protected int nbVisiteurMoyen;
    protected ArrayList<Salle> salles;

    public Niveau(int numero, int nbVisiteurMoyen, int nbVisiteur) {
        this.numero = numero;
        this.nbVisiteur = nbVisiteur;
        this.nbVisiteurMoyen = nbVisiteurMoyen;
        this.salles = new ArrayList<>();
    }

    public int getNumero() {
        return this.numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getnbVisiteurMoyen() {
        return this.nbVisiteurMoyen;
    }

    public int getnbVisiteur() {
        return this.nbVisiteur;
    }

    public void ajouterSalle(Salle s) {
        salles.add(s);
    }

    public int getNombreSalles() {
        return salles.size();
    }

    public void supprimerSalle(Salle s) {
        salles.remove(s);
    }

    public ArrayList<Salle> getSalles() {
        return this.salles;
    }

    public String toString() {
        String resultat = "Niveau " + this.numero + " avec " + this.salles.size() + " salle :\n";
        for (int i = 0; i < this.salles.size(); i++) {
            resultat = resultat + this.salles.get(i).toString() + "\n";
        }
        return resultat;
    }
}
