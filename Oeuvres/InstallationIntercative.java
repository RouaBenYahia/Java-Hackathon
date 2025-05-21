package Oeuvres;

public class InstallationIntercative extends Oeuvre {

    protected float duree;

    protected String format;

    public InstallationIntercative(String titre, String auteur, String description, String theme) {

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
