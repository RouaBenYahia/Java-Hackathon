class Visite extends Visite{

    Salle salleActuelle;
    int nbSalle;
    ArrayList<Salle> listeSalle;


    public ajouterSalle(Salle Salle){
        listeSalle.add(Salle);
        nbSalle = nbSalle + 1;
    }
}