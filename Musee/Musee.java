package Musee;

import java.util.ArrayList;

public class Musee {
    protected String nom;
    protected String ville;
    protected String pays;
    protected int nbVisiteurMoyen;
    protected int nbVisiteur;
    protected ArrayList<Batiment> batiments;

    public Musee(String nom, String ville, String pays, int nbVisiteurMoyen, int nbVisiteur) {
        this.nom = nom;
        this.ville = ville;
        this.pays = pays;
        this.nbVisiteur = nbVisiteur;
        this.nbVisiteurMoyen = nbVisiteurMoyen;
        this.batiments = new ArrayList<>();
    }

    public String getNom() {
        return this.nom;
    }

    public String getVille() {
        return this.ville;
    }

    public String getPays() {
        return this.pays;
    }

    public int getnbVisiteurMoyen() {
        return this.nbVisiteurMoyen;
    }

    public int getnbVisiteur() {
        return this.nbVisiteur;
    }

    public void setNom(String nom1) {
        this.nom = "";
        nom.concat(nom1);

    }

    public void setVille(String ville1) {
        this.ville = "";
        ville.concat(ville1);

    }

    public void setPays(String pays1) {
        this.pays = "";
        pays.concat(pays1);

    }

    public void ajouterBatiment(Batiment b) {
        batiments.add(b);
    }

    public int getNombreBatiments() {
        return batiments.size();
    }

    public void supprimerBatimen(Batiment b) {
        batiments.remove(b);
    }

    public ArrayList<Salle> getSalles() {
        ArrayList<Salle> listeSalle = new ArrayList<Salle>();
        for (int batIndex = 0; batIndex < this.batiments.size(); batIndex++) {
            Batiment batiment = this.batiments.get(batIndex);
            listeSalle.addAll(batiment.getSalles());
        }
        return listeSalle;
    }

    public String toString() {
        String resultat = "Le musee s'appelle " + this.nom + " et est situe a " + this.ville + ", " + this.pays
                + ". Il contient " + batiments.size() + " batiment : \n";
        for (int i = 0; i < batiments.size(); i++) {
            resultat = resultat + batiments.get(i).toString() + "\n";
        }
        return resultat;
    }

}