package src.fr.univrennes.istic.l2gen.service.gestion;

import java.util.ArrayList;
import java.util.List;

/**
 * Représente un musée avec l’ensemble de ses attributs descriptifs.
 * <p>
 * La classe {@code Musee} sert de modèle de données pour encapsuler les
 * informations relatives à un musée, telles que sa localisation, ses
 * thématiques, son histoire, ainsi que des métadonnées comme l'année de
 * création ou l'URL du site officiel.
 * </p>
 *
 * <p>
 * Elle est utilisée dans le cadre de la visualisation, de la recherche ou de la
 * génération de rapports sur les musées au sein de l'application.
 * </p>
 *
 * <h3>Champs principaux :</h3>
 * <ul>
 * <li><strong>nomOfficiel</strong> : Nom officiel du musée</li>
 * <li><strong>region</strong>, <strong>departement</strong>,
 * <strong>ville</strong> : Localisation géographique</li>
 * <li><strong>domainesThematiques</strong>, <strong>themes</strong> :
 * Classification thématique</li>
 * <li><strong>categorie</strong>, <strong>anneeDeCreation</strong> :
 * Informations de type institutionnel</li>
 * <li><strong>histoire</strong> : Historique textuel du musée</li>
 * <li><strong>url</strong> : Lien vers le site internet du musée</li>
 * <li><strong>coordonnees</strong> : Données géographiques
 * (latitude/longitude)</li>
 * <li><strong>isProtected</strong> : Indique si le musée est classé ou
 * protégé</li>
 * </ul>
 *
 * @author CurioData
 * @version 1.0
 */
public class Musee {

    /**
     * Nom officiel du musée.
     * <p>
     * Ce nom est utilisé pour identifier le musée dans les bases de données, les
     * rapports et les interfaces utilisateur. Il peut différer du nom communément
     * utilisé ou du nom abrégé.
     * </p>
     */
    private String nomOfficiel;

    /**
     * Région où se trouve le musée.
     * <p>
     * Cette région peut être utilisée pour des analyses géographiques ou pour des
     * filtrages dans les interfaces utilisateur. Elle est généralement utilisée
     * pour des analyses géographiques ou pour des recherches thématiques.
     * </p>
     */
    private String region;

    /**
     * Département où se trouve le musée.
     * <p>
     * Cette information est utile pour des recherches géographiques ou pour des
     * analyses statistiques sur la répartition des musées dans différentes zones
     * administratives.
     * </p>
     */
    private String departement;

    /**
     * Liste des domaines thématiques du musée.
     * <p>
     * Cette liste peut inclure des domaines tels que l'art, l'histoire, la science,
     * la technologie, etc. Elle est utilisée pour classifier le musée et pour aider
     * les utilisateurs à trouver des musées en fonction de leurs intérêts.
     * </p>
     */
    private List<String> domainesThematiques;

    /**
     * Ville où se trouve le musée.
     * <p>
     * Cette information est utile pour des recherches géographiques ou pour des
     * analyses statistiques sur la répartition des musées dans différentes zones
     * urbaines.
     * </p>
     */
    private String ville;

    /**
     * Adresse du musée.
     * <p>
     * Cette adresse peut être utilisée pour la géolocalisation, pour afficher le
     * musée sur une carte, ou pour des informations pratiques pour les visiteurs.
     * </p>
     */
    private String adresse;

    /**
     * Année de création du musée.
     * <p>
     * Cette information peut être utilisée pour des analyses historiques ou pour
     * des recherches sur l'évolution des musées au fil du temps. Elle peut
     * également être utilisée pour des statistiques sur l'âge des musées.
     * </p>
     */
    private String anneeDeCreation;

    /**
     * Catégorie du musée.
     * <p>
     * Cette catégorie peut inclure des types tels que musée d'art, musée d'histoire
     * naturelle, musée scientifique, etc. Elle est utilisée pour classifier le
     * musée et pour aider les utilisateurs à trouver des musées en fonction de
     * leurs intérêts.
     * </p>
     */
    private String categorie;

    /**
     * Histoire du musée.
     * <p>
     * Cette histoire peut inclure des informations sur la fondation du musée, des
     * événements marquants, des expositions notables, etc. Elle peut être utilisée
     * pour enrichir l'expérience des visiteurs et pour fournir un contexte
     * historique sur le musée.
     * </p>
     */
    private String histoire;

    /**
     * Liste des thèmes du musée.
     * <p>
     * Cette liste peut inclure des thèmes tels que l'art moderne, la préhistoire,
     * la culture locale, etc. Elle est utilisée pour classifier le musée et pour
     * aider les utilisateurs à trouver des musées en fonction de leurs intérêts.
     * </p>
     */
    private List<String> themes;

    /**
     * Indique si le musée est protégé.
     * <p>
     * Cette information peut être utilisée pour des analyses statistiques sur la
     * répartition des musées protégés, pour des recherches sur la préservation du
     * patrimoine culturel, ou pour des informations pratiques pour les visiteurs.
     * </p>
     */
    private boolean isProtected;

    /**
     * URL du site du musée.
     * <p>
     * Cette URL peut être utilisée pour accéder à des informations supplémentaires
     * ou pour des interactions en ligne avec le musée.
     * </p>
     */
    private String url;

    /**
     * Coordonnées du musée.
     * <p>
     * Ces coordonnées peuvent être utilisées pour la géolocalisation ou pour
     * afficher le musée sur une carte.
     * </p>
     */
    private String coordonnees;

    /**
     * Constructeur de la classe `Musee`.
     * <p>
     * Ce constructeur initialise les listes des thèmes et des domaines thématiques
     * du musée comme des listes vides.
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

    /**
     * Récupère la ville où se trouve le musée.
     *
     * @return La ville où se trouve le musée.
     */
    public String getVille() {
        return ville;
    }

    /**
     * Récupère l'adresse du musée.
     * 
     * @return L'adresse du musée.
     */
    public String getAdresse() {
        return adresse;
    }

    /**
     * Récupère l'année de création du musée.
     *
     * @return L'année de création du musée.
     */
    public String getAnneeDeCreation() {
        return anneeDeCreation;
    }

    /**
     * Récupère la catégorie du musée.
     *
     * @return La catégorie du musée.
     */
    public String getCategorie() {
        return categorie;
    }

    /**
     * Récupère l'histoire du musée.
     *
     * @return L'histoire du musée.
     */
    public String getHistoire() {
        return histoire;
    }

    /**
     * Récupère la liste des thèmes du musée.
     * 
     * @return La liste des thèmes du musée.
     */
    public List<String> getThemes() {
        return themes;
    }

    /**
     * Récupère l'état de protection du musée.
     * 
     * @return true si le musée est protégé, false sinon.
     */
    public boolean isProtected() {
        return isProtected;
    }

    /**
     * Récupère l'url du site du musée.
     *
     * @return L'url du site du musée.
     */
    public String getUrl() {
        return url;
    }

    /**
     * Récupère les coordonnées du musée.
     * 
     * @return Les coordonnées du musée.
     * @see Musee#coordonnees
     * @see Musee#setCoordonnees(String coordonnees)
     */
    public String getCoordonnees() {
        return coordonnees;
    }

    /**
     * Modifie le nom officiel du musée.
     * 
     * @param nom Le nouveau nom officiel du musée.
     * @see Musee#nomOfficiel
     */
    public void setNomOfficiel(String nom) {
        this.nomOfficiel = nom;
    }

    /**
     * Modifie la région dans laquelle se trouve le musée.
     * 
     * @param region La nouvelle région du musée.
     * @see Musee#region
     */
    public void setRegion(String region) {
        this.region = region;
    }

    /**
     * Modifie le département dans lequel se trouve le musée.
     * 
     * @param departement Le nouveau département du musée.
     * @see Musee#departement
     */
    public void setDepartement(String departement) {
        this.departement = departement;
    }

    /**
     * Ajoute un domaine thématique à la liste des domaines thématiques du musée.
     * 
     * @param domaineThematique Le domaine thématique à ajouter.
     */
    public void addDomainesThematiques(String domaineThematique) {
        this.domainesThematiques.add(domaineThematique);
    }

    /**
     * Modifie la ville dans laquelle se trouve le musée.
     * 
     * @param ville La nouvelle ville du musée.
     * @see Musee#ville
     */
    public void setVille(String ville) {
        this.ville = ville;
    }

    /**
     * Modifie l'adresse du musée.
     *
     * @param adresse La nouvelle adresse du musée.
     * @see Musee#adresse
     */
    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    /**
     * Modifie l'année de création du musée.
     *
     * @param annee La nouvelle année de création du musée.
     * @see Musee#anneeDeCreation
     */
    public void setAnneeDeCreation(String annee) {
        this.anneeDeCreation = annee;
    }

    /**
     * Modifie la catégorie du musée.
     *
     * @param categorie La nouvelle catégorie du musée.
     * @see Musee#categorie
     */
    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    /**
     * Modifie l'histoire du musée.
     *
     * @param histoire La nouvelle histoire du musée.
     * @see Musee#histoire
     */
    public void setHistoire(String histoire) {
        this.histoire = histoire;
    }

    /**
     * Ajoute des thèmes à la liste de thèmes du musée.
     *
     * @param theme Le thème à ajouter.
     */
    public void addThemes(String theme) {
        this.themes.add(theme);
    }

    /**
     * Modifie l'état de protection du musée.
     *
     * @param isProtected true si le musée est protégé, false sinon.
     * @see Musee#isProtected
     */
    public void setProtected(boolean isProtected) {
        this.isProtected = isProtected;
    }

    /**
     * Modifie l'url du site du musée.
     *
     * @param url La nouvelle url du musée.
     * @see Musee#url
     */
    public void setUrl(String url) {
        this.url = url;
    }
    
    /**
     * Modifie les coordonnées du musée.
     *
     * @param coordonnees Les nouvelles coordonnées du musée.
     * @see Musee#coordonnees
     */
    public void setCoordonnees(String coordonnees) {
        this.coordonnees = coordonnees;
    }
}