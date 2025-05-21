package Musee;
import java.util.ArrayList;

public class Salle {

    protected String theme;
    protected int nbVisiteur;
    protected int nbVisiteurMoyen; 
    protected boolean SalleAccessible;
    protected int Salleindex;
    protected ArrayList<Salle> sallesvoisines;


    public Salle(String theme,int nbVisiteurMoyen,int nbVisiteur,boolean SalleAccessible,int Salleindex){
        this.theme=theme;
        this.nbVisiteur=nbVisiteur;
        this.nbVisiteurMoyen=nbVisiteurMoyen;
        this.SalleAccessible=SalleAccessible;
        this.Salleindex=Salleindex;
        this.sallesvoisines= new ArrayList<>();
    
}
 public String getTheme(){
        return this.theme;
    }
public int getnbVisiteurMoyen(){
        return this.nbVisiteurMoyen;
    }
    public int getnbVisiteur(){
        return this.nbVisiteur;
    }
     public  void setTheme(String nom1){
        this.theme="";
        theme.concat(nom1);
    
    }
    public void ajouterSalleVoisine(Salle sv ){
        sallesvoisines.add(sv);
    } 
    public int getSalleVoisines(){
        return sallesvoisines.size();
    }

    public void supprimerSalleVoisine(Salle sv ){
        sallesvoisines.remove(sv);
    }

    public void entrer(){
        this.nbVisiteur=nbVisiteur+1;
    }
    public void sortir(){
        this.nbVisiteur=nbVisiteur-1;
    }
    public boolean getSalleAccessible(){
        return this.SalleAccessible;
    }
    public void SalleAccessible(boolean SalleAccessible){
        this.SalleAccessible=SalleAccessible;
    }





}
