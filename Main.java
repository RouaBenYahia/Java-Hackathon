

import Oeuvres.Manuscrits;

import Oeuvres.Peinture;
import Oeuvres.Sculpture;



public class Main{
    public static void main(String[] args){
        Peinture peinture=new Peinture("a","aab","c","d");
        Sculpture sculpture=new Sculpture("e", "f", "g", "h");
        Manuscrits manuscrit=new Manuscrits("i","j","k","l");


        System.out.println("Titre : " + peinture.getTitre());
        System.out.println("Auteur : " + peinture.getAuteur());
       System.out.println("Description : " + peinture.getDescription());
        System.out.println("Thème : " + peinture.getTheme());


        peinture.setTechnique("huile");
        System.out.println("Technique : " + peinture.getTechnique());

        System.out.println("Titre : " + sculpture.getTitre());
        System.out.println("Auteur : " + sculpture.getAuteur());

        sculpture.setHauteur(10); 
        System.out.println("Hauteur : "+ sculpture.getHauteur());
        
        
        sculpture.setMateriaux("marbre");
        System.out.println("Matériaux : "+ sculpture.getMateriaux());

        
        manuscrit.setLangue("italien");
        System.out.println("Langue : " + manuscrit.getLangue());


        manuscrit.setAuteur("da Vinci");
        System.out.println("Auteur : " + manuscrit.getAuteur());

      

        System.out.println("Titre : " + manuscrit.getTitre());
     



    }
}