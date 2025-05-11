package src.fr.univrennes.istic.l2gen.service.gestion;

import java.util.ArrayList;
import java.util.List;

/**
 * La classe {@code Musee}.
 * <p>
 * Classe représentant un musée avec toutes ses caractéristiques
 * </p>
 *
 * @author CurioData
 */

public class Musee {
    private String nomOfficiel;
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
    private String coordonnees;

    /**
     * Constructeur de la classe `Musee`.
     * <p>
     * Ce constructeur initialise les listes des thèmes et des domaines thématiques du musée comme des listes vides.
     * </p>
     */
    public Musee() {
        this.themes = new ArrayList<>();
        this.domainesThematiques = new ArrayList<>();
    }

    /**
     * Récupère le nom officiel du musée.
     * 
     * @return Le nom officiel du musée.
     */
    public String getNomOfficiel() {
        return nomOfficiel;
    }

    /**
     * Récupère la région où se trouve le musée.
     * 
     * @return La région où se trouve le musée.
     */
    public String getRegion() {
        return region;
    }

     /**
     * Récupère le département où se trouve le musée.
     * 
     * @return Le département où se trouve le musée.
     */
    public String getDepartement() {
        return departement;
    }

    /**
     * Ajoute un domaine thématique à la liste des domaines thématiques du musée.
     * 
     * @param domaineThematique Le domaine thématique à ajouter.
     */
    public List<String> getDomainesThematiques() {
        return domainesThematiques;
    }

    // Récupère la ville où se trouve le musée
    public String getVille() {
        return ville;
    }

    // Récupère l'adresse du musée
    public String getAdresse() {
        return adresse;
    }

    // Récupère l'année de création du musée
    public String getAnneeDeCreation() {
        return anneeDeCreation;
    }

    // Récupère la catégorie du musée 
    public String getCategorie() {
        return categorie;
    }

    // Récupère l'histoire du musée
    public String getHistoire() {
        return histoire;
    }

    // Récupère la liste des thèmes du musée
    public List<String> getThemes() {
        return themes;
    }

    // Retourne un booléen indiquant si le musée est protégé
    public boolean isProtected() {
        return isProtected;
    }

    // Récupère l'url du site du musée
    public String getUrl() {
        return url;
    }

    // Récupère les coordonnées du musée
    public String getCoordonnees() {
        return coordonnees;
    }

    /**
     * Modifie le nom officiel du musée.
     * 
     * @param nom Le nouveau nom officiel du musée.
     */
    public void setNomOfficiel(String nom) {
        this.nomOfficiel = nom;
    }

    // Modifie la région dans laquelle se trouve le musée
    public void setRegion(String region) {
        this.region = region;
    }

    // Modifie le département dans lequel se trouve le musée
    public void setDepartement(String departement) {
        this.departement = departement;
    }

    // Ajoute des domaines thématiques dans la liste des domaines thématiques du musée
    public void addDomainesThematiques(String domaineThematique) {
        this.domainesThematiques.add(domaineThematique);
    }

    // modifie la ville dans laquelle se trouve le musée
    public void setVille(String ville) {
        this.ville = ville;
    }

    // modifie l'adresse du musée
    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    // Modifie l'année de création du musée
    public void setAnneeDeCreation(String annee) {
        this.anneeDeCreation = annee;
    }

    // Modifie la catégorie du musée
    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    // Modifie l'histoire du musée
    public void setHistoire(String histoire) {
        this.histoire = histoire;
    }

    // Ajoute des thèmes à la liste de thèmes du musée
    public void addThemes(String theme) {
        this.themes.add(theme);
    }

    // Modifie l'état de protection du musée
    public void setProtected(boolean isProtected) {
        this.isProtected = isProtected;
    }

    // Modifie l'url du site du musée
    public void setUrl(String url) {
        this.url = url;
    }

    // Modifie les coordonnées du musée
    public void setCoordonnees(String coordonnees) {
        this.coordonnees = coordonnees;
    }
}