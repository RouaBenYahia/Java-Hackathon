package Oeuvres;

public class InstallationInteractive extends Oeuvre {

    protected float duree;

    protected String format;

    public InstallationInteractive(String titre, String auteur, String description, String theme) {

        super(titre, auteur, description, theme);
    }

    public float getDuree() {

        return duree;
    }

    public void setDuree(float duree) {

        this.duree = duree;
    }

    public String getFormat() {

        return format;
    }

    public void setFormat(String format) {

        this.format = format;
    }
}
