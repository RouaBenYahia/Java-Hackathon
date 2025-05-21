package Oeuvres;
public class Oeuvre{
    
    protected String titre;
    protected String auteur;
    protected String description;
    protected String theme;

    public Oeuvre(String titre,String auteur ,String description,String theme){
        this.titre=titre;
        this.auteur=auteur;
        this.description=description;
        this.theme =theme;
    }

    public String getTitre(){
        return titre;
    }

    public void setTitre(String titre){
        this.titre=titre;
    }

    public void setAuteur(String auteur){
        this.auteur=auteur;
    }

    public String getAuteur(){
        return auteur;
    }

    public void setDescription(String description){
        this.description=description;
    }

    public String getDescription(){
        return description;
    }

    public String getTheme(){
        return theme;
    }

    public void setTheme(String theme){
        this.theme=theme;
    }
}

