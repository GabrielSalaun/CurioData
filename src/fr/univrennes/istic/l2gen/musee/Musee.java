package src.fr.univrennes.istic.l2gen.musee;

import java.util.ArrayList;
import java.util.List;

public class Musee {
    private String nom;
    private String region;
    private String departement;
    private List<String> themes;
    private String url;
    private boolean isProtected;
    private String anneeDeCreation;
    private String coords;

    public Musee() {
        this.themes = new ArrayList<>();
    }

    public String getNom() {
        return nom;
    }

    public String getRegion() {
        return region;
    }

    public String getDepartement() {
        return departement;
    }

    public List<String> getThemes() {
        return themes;
    }

    public String getUrl() {
        return url;
    }

    public boolean isProtected() {
        return isProtected;
    }

    public String getAnneeDeCreation() {
        return anneeDeCreation;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public void setDepartement(String departement) {
        this.departement = departement;
    }

    public void addTheme(String theme) {
        this.themes.add(theme);
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setProtected(boolean isProtected) {
        this.isProtected = isProtected;
    }

    public void setAnneeDeCreation(String anneeDeCreation) {
        this.anneeDeCreation = anneeDeCreation;
    }

    public String getCoords() {
        return coords;
    }

    public void setCoords(String coords) {
        this.coords = coords;
    }

}
