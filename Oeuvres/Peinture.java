package Oeuvres;

public class Peinture extends Oeuvre {
    protected String technique;
    protected String support;

    public Peinture(String titre, String auteur, String description, String theme) {
        super(titre, auteur, description, theme);

    }

    public String getTechnique() {
        return technique;
    }

    public void setTechnique(String technique) {
        this.technique = technique;
    }

    public String getSupport() {
        return support;
    }

    public void setSupport(String support) {
        this.support = support;
    }
}
