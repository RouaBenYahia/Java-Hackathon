
import Oeuvres.*;
import Oeuvres.Peinture;
import Oeuvres.Sculpture;
import Utilisateur.*;

import Musee.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("====Test Class Oeuvres====");
        Peinture peinture = new Peinture("a", "aab", "c", "d");
        Sculpture sculpture = new Sculpture("e", "f", "g", "h");
        Manuscrits manuscrit = new Manuscrits("i", "j", "k", "l");

        System.out.println("Titre : " + peinture.getTitre());
        System.out.println("Auteur : " + peinture.getAuteur());
        System.out.println("Description : " + peinture.getDescription());
        System.out.println("Thème : " + peinture.getTheme());

        peinture.setTechnique("huile");
        System.out.println("Technique : " + peinture.getTechnique());

        System.out.println("Titre : " + sculpture.getTitre());
        System.out.println("Auteur : " + sculpture.getAuteur());

        sculpture.setHauteur(10);
        System.out.println("Hauteur : " + sculpture.getHauteur());

        sculpture.setMateriaux("marbre");
        System.out.println("Matériaux : " + sculpture.getMateriaux());

        manuscrit.setLangue("italien");
        System.out.println("Langue : " + manuscrit.getLangue());

        manuscrit.setAuteur("da Vinci");
        System.out.println("Auteur : " + manuscrit.getAuteur());

        System.out.println("Titre : " + manuscrit.getTitre());

        System.out.println("============Creation Musee et deroule d'une visite de test=================");
        Musee polytechMusee = new Musee("Polytech", "Nantes", "France", 0, 0); // Creation du musee
        Batiment iresteMusee = new Batiment("IRESTE", 0, 0);// Creation de 2 batiment
        Batiment isitemMusee = new Batiment("ISITEM", 0, 0);
        polytechMusee.ajouterBatiment(iresteMusee);// On ajoute les batiment au musée
        polytechMusee.ajouterBatiment(isitemMusee);

        Niveau rdcIreste = new Niveau(0, 0, 0); // Creation de niveaux pour les batiment
        Niveau PremierIreste = new Niveau(1, 0, 0);
        iresteMusee.ajouterNiveau(rdcIreste);
        iresteMusee.ajouterNiveau(PremierIreste);

        Niveau rdcIsitem = new Niveau(0, 0, 0);
        Niveau PremierIsitem = new Niveau(1, 0, 0);
        isitemMusee.ajouterNiveau(rdcIsitem);
        isitemMusee.ajouterNiveau(PremierIsitem);

        Salle c002 = new Salle("c002", "peinture", 0, 0, 0); // Creation de 3 salle
        Salle c003 = new Salle("c003", "sculpture", 0, 0, 0);
        Salle c101 = new Salle("c101", "peinture", 0, 0, 0);
        c002.ajouterSalleVoisine(c101); // Ajout de passage entre les salles
        c002.ajouterSalleVoisine(c003);
        c003.ajouterSalleVoisine(c002);
        c101.ajouterSalleVoisine(c002);

        rdcIreste.ajouterSalle(c002);// Ajout des salles au niveau
        rdcIreste.ajouterSalle(c003);
        PremierIreste.ajouterSalle(c101);

        // On fait la meme chose pour les salles du batiment ISITEM

        Salle e002 = new Salle("e002", "peinture", 0, 0, 0); // Creation de 3 salle
        Salle e003 = new Salle("e003", "sculpture", 0, 0, 0);
        Salle e101 = new Salle("e101", "peinture", 0, 0, 0);
        e002.ajouterSalleVoisine(e101); // Ajout de passage entre les salles
        e002.ajouterSalleVoisine(e003);
        e003.ajouterSalleVoisine(e002);
        e101.ajouterSalleVoisine(e002);

        rdcIsitem.ajouterSalle(e002);// Ajout des salles au niveau
        rdcIsitem.ajouterSalle(e003);
        PremierIsitem.ajouterSalle(e101);

        System.out.println(polytechMusee); // On affiche l'ensemble du musee dans la console pour verifier que tout est
                                           // bon
        System.out.println("=====Creation visiteur et lancement de visite====");

        Visiteur visiteur = new Visiteur("Normand", "Nicolas", "France", 25, "Libre", polytechMusee);

        visiteur.seDeplacer();
        System.out.println(visiteur);

        visiteur.seDeplacer();
        System.out.println(visiteur);

        visiteur.seDeplacer();
        System.out.println(visiteur);

        visiteur.seDeplacer();
        System.out.println(visiteur);
    }

    public static void testOeuvres() {

    }
}