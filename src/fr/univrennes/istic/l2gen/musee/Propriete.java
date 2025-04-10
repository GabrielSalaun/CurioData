package src.fr.univrennes.istic.l2gen.musee;

import java.awt.Color;

/**
 * Classe contenant les propriétés du package.

 * Ce fichier contient les propriétés du package. Il contient les propriétés
 * suivantes :
 * <ul>
 * <li>URL_JSON : URL du fichier JSON à télécharger.</li>
 * <li>CHEMIN_FICHIER_CSV : Chemin du fichier CSV.</li>
 * <li>CHEMIN_FICHIER_JSON : Chemin du fichier JSON.</li>
 * <li>CHEMIN_TEST_IMPORTATION : Chemin du fichier de test d'importation.</li>
 * <li>CHEMIN_TEST_TRAITEMENT : Chemin du fichier de test de traitement.</li>
 * <li>CHEMIN_FICHIER_ERREUR : Chemin du fichier du log d'erreur.</li>
 * <li>COLOR_OFF : Couleur du bouton désactivé pour le ToggleButton.</li>
 * <li>COLOR_ON : Couleur du bouton activé pour le ToggleButton.</li>
 * </ul>
 * 
 * @author Groupe A
 */
public class Propriete {

    /**
     * Constructeur privé pour empêcher l'instanciation de la classe.
     * <p>
     * Cette classe est une classe utilitaire et ne doit pas être instanciée. Dans
     * le cas ou elle est instancier une Exception sera lever de la forme
     * {@code UnsupportedOperationException}.
     * </p>
     * 
     * @throws UnsupportedOperationException si la classe est instanciée
     */
    private Propriete() {
        try { // lève une exception si la classe est instanciée
            throw new UnsupportedOperationException("Cette classe utilitaire ne peut être instancier");
        } catch (UnsupportedOperationException e) { // log l'exception
            GestionErreur.logException("Classe utilitaire instanciée ", getClass(), e);
        }
    }

    /**
     * URL du fichier JSON à télécharger.
     */
    private static final String URL_JSON = "https://data.culture.gouv.fr/api/explore/v2.1/catalog/datasets/musees-de-france-base-museofile/exports/json";

    /**
     * Chemin du fichier de test d'importation JSON.
     */
    private static final String CHEMIN_TEST_IMPORTATION_JSON = "test/fr/univrennes/istic/l2gen/musee/test_importation.json";

    /**
     * Chemin du fichier de test d'importation CSV.
     */
    private static final String CHEMIN_TEST_IMPORTATION_CSV = "test/fr/univrennes/istic/l2gen/musee/test_importation.csv";

    /**
     * Chemin du fichier de test de traitement JSON.
     */
    private static final String CHEMIN_TEST_TRAITEMENT_JSON = "test/fr/univrennes/istic/l2gen/musee/test_traitement.json";

    /**
     * Chemin du fichier de test de traitement CSV.
     */
    private static final String CHEMIN_TEST_TRAITEMENT_CSV = "test/fr/univrennes/istic/l2gen/musee/test_traitement.csv";

    /**
     * Chemin du fichier CSV.
     */
    private static final String CHEMIN_FICHIER_CSV = "data/base_donnee/musees.csv";

    /**
     * Chemin du fichier JSON.
     */
    private static final String CHEMIN_FICHIER_JSON = "data/base_donnee/musees-de-france-base-musee.json";

    /**
     * Chemin du fichier du log d'erreur.
     */
    private static final String CHEMIN_FICHIER_ERREUR = "data/Erreur/log_erreur_";

    private static final String ENTETE_FICHIER_CSV = "nom_officiel;"
                                                        + "region;"
                                                        + "departement;"
                                                        + "domaine_thematique;"
                                                        + "ville;"
                                                        + "adresse;"
                                                        + "annee_creation;"
                                                        + "categorie;"
                                                        + "histoire;"
                                                        + "themes;"
                                                        + "protection_batiment;"
                                                        + "url;"
                                                        + "coordonnees;"
                                                        + "\n";

    private static final String CHEMIN_FICHIER_RAPPORT_HTML = "data//rapport//rapport.html";

    private static final String CHEMIN_FICHIER_RAPPORT_PDF = "data/rapport/rapport.pdf";

    private static final String CHEMIN_DOSSIER_DIAGRAMME = "data/diagramme/";

    private static final String NOM_DIAGRAMME_DOMAINE_THEMATIQUE = "domaine_thematique.svg";

    private static final String NOM_DIAGRAMME_CRITERE = "critere.svg";

    private static final String NOM_DIAGRAMME_ANNEE_CREATION = "annee_creation.svg";

    /**
     * Couleur du bouton désactivé pour le ToggleButton.
     */
    private static final Color COLOR_OFF = new Color(200, 50, 50); // Rouge
    
    /**
     * Couleur du bouton activé pour le ToggleButton.
     */
    private static final Color COLOR_ON = new Color(76, 175, 80); // Vert

    /**
     * Getter de l'URL du fichier JSON.
     * <p>
     * Retourne l'URL du fichier JSON.
     * </p>
     * 
     * @return URL_JSON {@code String} : URL du fichier JSON.
     */
    public static String getUrlJson() {
        return URL_JSON;
    }

    /**
     * Getter du chemin du fichier de test d'importation JSON.
     * <p>
     * Retourne le chemin du fichier de test d'importation JSON.
     * </p>
     * 
     * @return CHEMIN_TEST_IMPORTATION_JSON {@code String} : Chemin du fichier de test JSON.
     */
    public static String getCheminTestImportationJson() {
        return CHEMIN_TEST_IMPORTATION_JSON;
    }

    /**
     * Getter du chemin du fichier de test d'importation CSV.
     * <p>
     * Retourne le chemin du fichier de test d'importation CSV.
     * </p>
     * 
     * @return CHEMIN_TEST_IMPORTATION_CSV {@code String} : Chemin du fichier de test CSV.
     */
    public static String getFichierTestImportaionCsv() {
        return CHEMIN_TEST_IMPORTATION_CSV;
    }

    /**
     * Getter du chemin du fichier de test de traitement JSON.
     * <p>
     * Retourne le chemin du fichier de test de traitement JSON.
     * </p>
     * 
     * @return CHEMIN_TEST_TRAITEMENT_JSON {@code String} : Chemin du fichier de test JSON.
     */
    public static String getCheminTestTraitementJson() {
        return CHEMIN_TEST_TRAITEMENT_JSON;
    }

    /**
     * Getter du chemin du fichier de test de traitement CSV.
     * <p>
     * Retourne le chemin du fichier de test de traitement CSV.
     * </p>
     * 
     * @return CHEMIN_TEST_TRAITEMENT_CSV {@code String} : Chemin du fichier de test CSV.
     */
    public static String getCheminTestTraitementCsv() {
        return CHEMIN_TEST_TRAITEMENT_CSV;
    }

    /**
     * Getter du chemin du fichier CSV.
     * <p>
     * Retourne le chemin du fichier CSV.
     * </p>
     * 
     * @return CHEMINFICHIERCSV {@code String} : Chemin du fichier CSV.
     */
    public static String getCheminFichierCsv() {
        return CHEMIN_FICHIER_CSV;
    }

    /**
     * Getter du chemin du fichier JSON.
     * <p>
     * Retourne le chemin du fichier JSON.
     * </p>
     * 
     * @return CHEMINFICHIERJSON {@code String} : Chemin du fichier JSON.
     */
    public static String getCheminFichierJson() {
        return CHEMIN_FICHIER_JSON;
    }

    /**
     * Getter du chemin du fichier d'erreur.
     * <p>
     * Retourne le chemin du fichier d'erreur.
     * </p>
     * 
     * @return CHEMIN_FICHIER_ERREUR {@code String} : Chemin du fichier d'erreur.
     */
    public static String getCheminFichierErreur() {
        return CHEMIN_FICHIER_ERREUR;
    }

    public static String getEnteteFichierCsv() {
        return ENTETE_FICHIER_CSV;
    }

    /**
     * Getter de la couleur du bouton désactivé.
     * <p>
     * Retourne la couleur du bouton désactivé.
     * </p>
     * 
     * @return COLOR_OFF {@code Color} : Couleur du bouton désactivé.
     */
    public static Color getColorOff() {
        return COLOR_OFF;
    }

    /**
     * Getter de la couleur du bouton activé.
     * <p>
     * Retourne la couleur du bouton activé.
     * </p>
     * 
     * @return COLOR_ON {@code Color} : Couleur du bouton activé.
     */
    public static Color getColorOn() {
        return COLOR_ON;
    }

    public static String getCheminFichierRapportHtml() {
        return CHEMIN_FICHIER_RAPPORT_HTML;
    }

    public static String getCheminFichierRapportPdf() {
        return CHEMIN_FICHIER_RAPPORT_PDF;
    }

    public static String getCheminDossierDiagramme() {
        return CHEMIN_DOSSIER_DIAGRAMME;
    }

    public static String getNomDiagrammeDomaineThematique() {
        return NOM_DIAGRAMME_DOMAINE_THEMATIQUE;
    }

    public static String getNomDiagrammeCritere() {
        return NOM_DIAGRAMME_CRITERE;
    }

    public static String getNomDiagrammeAnneeCreation() {
        return NOM_DIAGRAMME_ANNEE_CREATION;
    }
}