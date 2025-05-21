package Utilisateur;

import Musee.Salle;
import Musee.Niveau;

public class Manager  extends Utilisateur{
      
    public Manager (String nom,String prenom,String pays,int age){
        super(nom, prenom, pays, age);

 }
  public int getVisiteurSalle(Salle salle) {
    return salle.getnbVisiteur();
}
public int getVisuteurNiveaux(Niveau niveau){
    return niveau.getnbVisiteur();
}

    
}
