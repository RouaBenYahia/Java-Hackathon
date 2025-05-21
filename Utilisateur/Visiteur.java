package Utilisateur;

public class Visiteur extends Utilisateur{
    
    public Visiteur  (String nom,String prenom,String pays,int age){
        super(nom, prenom, pays, age);

}

 public void sedeplacer(String type){
    if(type=="Guidé"){
        if (Salle.sallesvoisines.contains(salleSuivante)) {
            System.out.println("il peut se deplacer");
        }
        else{
            System.out.println("il ne peut pas de deplacer");
        }
    }


}
