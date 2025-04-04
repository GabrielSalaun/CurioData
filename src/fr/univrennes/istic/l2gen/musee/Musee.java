package src.fr.univrennes.istic.l2gen.musee;

import java.util.ArrayList;
import java.util.List;

public class Musee {
    private String nomOfficiel;
    private String region;
    private String departement;
    private List<String> domaineThematiques;
    private String ville;
    private String adresse;
    private String anneeDeCreation;
    private String categorie;
    private String histoire;
    private String themes;
    private boolean isProtected;
    private String url;
    private String coordonnees;

    public Musee() {
        this.domaineThematiques = new ArrayList<>();
    }

    public String getNomOfficiel() {
        return nomOfficiel;
    }

    public String getRegion() {
        return region;
    }

    public String getDepartement() {
        return departement;
    }

    public String getVille() {
        return ville;
    }

    public String getAdresse() {
        return adresse;
    }

    public String getAnneeDeCreation() {
        return anneeDeCreation;
    }

    public String getCategorie() {
        return categorie;
    }

    public String getHistoire() {
        return histoire;
    }

    public String getThemes() {
        return themes;
    }

    public List<String> getDomaineThematiques() {
        return domaineThematiques;
    }

    public boolean isProtected() {
        return isProtected;
    }

    public String getUrl() {
        return url;
    }

    public String getCoordonnees() {
        return coordonnees;
    }

    public void setNomOfficiel(String nom) {
        this.nomOfficiel = nom;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public void setDepartement(String departement) {
        this.departement = departement;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public void setAnneeDeCreation(String annee) {
        this.anneeDeCreation = annee;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public void setHistoire(String histoire) {
        this.histoire = histoire;
    }

    public void setTheme(String themes) {
        this.themes = themes;
    }

    public void addDomaineThematiques(String domaineThematique) {
        this.domaineThematiques.add(domaineThematique);
    }

    public void setProtected(boolean isProtected) {
        this.isProtected = isProtected;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setCoordonnees(String coordonnees) {
        this.coordonnees = coordonnees;
    }
}