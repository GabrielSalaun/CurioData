package src.fr.univrennes.istic.l2gen.musee;

import java.util.ArrayList;
import java.util.List;

public class Musee {
    private String nom;
    private String region;
    private String departement;
    private List<String> domainesThematiques;
    private String ville;
    private String adresse;
    private String anneeDeCreation;
    private String categorie;
    private String histoire;
    private List<String> themes;
    private boolean isProtected;
    private String url;
    private String coords;

    public Musee() {
        this.themes = new ArrayList<>();
        this.domainesThematiques = new ArrayList<>();
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getDepartement() {
        return departement;
    }

    public void setDepartement(String departement) {
        this.departement = departement;
    }

    public List<String> getDomainesThematiques() {
        return domainesThematiques;
    }

    public void addDomaineThematique(String domaine) {
        this.domainesThematiques.add(domaine);
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getAnneeDeCreation() {
        return anneeDeCreation;
    }

    public void setAnneeDeCreation(String anneeDeCreation) {
        this.anneeDeCreation = anneeDeCreation;
    }

    public String getCategorie() {
        return categorie;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public String getHistoire() {
        return histoire;
    }

    public void setHistoire(String histoire) {
        this.histoire = histoire;
    }

    public List<String> getThemes() {
        return themes;
    }

    public void addTheme(String theme) {
        this.themes.add(theme);
    }

    public boolean isProtected() {
        return isProtected;
    }

    public void setProtected(boolean isProtected) {
        this.isProtected = isProtected;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getCoords() {
        return coords;
    }

    public void setCoords(String coords) {
        this.coords = coords;
    }

}