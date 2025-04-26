package src.fr.univrennes.istic.l2gen.constants;

import java.awt.Color;

/**
 * Classe contenant les propriétés du package.
 * <p>
 * Ce fichier contient les propriétés du package. Il inclut les chemins de fichiers,
 * les URL, et les couleurs utilisées dans l'application. Les propriétés sont les suivantes :
 * <ul>
 *     <li>{@code URL_JSON} : URL du fichier JSON à télécharger.</li>
 *     <li>{@code CHEMIN_FICHIER_CSV} : Chemin du fichier CSV.</li>
 *     <li>{@code CHEMIN_FICHIER_JSON} : Chemin du fichier JSON.</li>
 *     <li>{@code CHEMIN_TEST_IMPORTATION_JSON} : Chemin du fichier de test d'importation JSON.</li>
 *     <li>{@code CHEMIN_TEST_IMPORTATION_CSV} : Chemin du fichier de test d'importation CSV.</li>
 *     <li>{@code CHEMIN_TEST_TRAITEMENT_JSON} : Chemin du fichier de test de traitement JSON.</li>
 *     <li>{@code CHEMIN_TEST_TRAITEMENT_CSV} : Chemin du fichier de test de traitement CSV.</li>
 *     <li>{@code CHEMIN_FICHIER_ERREUR} : Chemin du fichier du log d'erreur.</li>
 *     <li>{@code COLOR_OFF} : Couleur du bouton désactivé pour le ToggleButton.</li>
 *     <li>{@code COLOR_ON} : Couleur du bouton activé pour le ToggleButton.</li>
 *     <li>{@code CHEMIN_FICHIER_RAPPORT_HTML} : Chemin du fichier de rapport HTML.</li>
 *     <li>{@code CHEMIN_FICHIER_RAPPORT_PDF} : Chemin du fichier de rapport PDF.</li>
 *     <li>{@code CHEMIN_DOSSIER_DIAGRAMME} : Chemin du dossier des diagrammes.</li>
 *     <li>{@code NOM_DIAGRAMME_DOMAINE_THEMATIQUE} : Nom du diagramme pour le domaine thématique.</li>
 *     <li>{@code NOM_DIAGRAMME_CRITERE} : Nom du diagramme pour les critères.</li>
 *     <li>{@code NOM_DIAGRAMME_ANNEE_CREATION} : Nom du diagramme pour l'année de création.</li>
 * </ul>
 * </p>
 *
 * @author Groupe A
 */
public class Propriete {

    /**
     * Constructeur privé pour empêcher l'instanciation de la classe.
     * <p>
     * Cette classe est une classe utilitaire et ne doit pas être instanciée.
     * Si une tentative d'instanciation est faite, une exception
     * {@code UnsupportedOperationException} sera levée.
     * </p>
     *
     * @throws UnsupportedOperationException si la classe est instanciée.
     */
    private Propriete() {
        // Constructeur privé pour empêcher l'instanciation de la classe
        throw new UnsupportedOperationException("Cette classe utilitaire ne peut être instanciée");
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
    private static final String CHEMIN_FICHIER_ERREUR = "data/erreur/log_erreur_";

    /**
     * En-tête du fichier CSV.
     */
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

    /**
     * Chemin du fichier de rapport HTML.
     */
    private static final String CHEMIN_FICHIER_RAPPORT_HTML = "data//rapport//rapport.html";

    /**
     * Chemin du fichier de rapport PDF.
     */
    private static final String CHEMIN_FICHIER_RAPPORT_PDF = "data/rapport/rapport.pdf";

    /**
     * Chemin du dossier des diagrammes.
     */
    private static final String CHEMIN_DOSSIER_DIAGRAMME = "data/diagramme/";

    /**
     * Nom du diagramme pour le domaine thématique.
     */
    private static final String NOM_DIAGRAMME_DOMAINE_THEMATIQUE = "domaine_thematique.svg";

    /**
     * Nom du diagramme pour les critères.
     */
    private static final String NOM_DIAGRAMME_CRITERE = "critere.svg";

    /**
     * Nom du diagramme pour l'année de création.
     */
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
     * Retourne l'URL du fichier JSON.
     *
     * @return {@code String} : URL du fichier JSON.
     */
    public static String getUrlJson() {
        return URL_JSON;
    }

    /**
     * Retourne le chemin du fichier de test d'importation JSON.
     *
     * @return {@code String} : Chemin du fichier de test JSON.
     */
    public static String getCheminTestImportationJson() {
        return CHEMIN_TEST_IMPORTATION_JSON;
    }

    /**
     * Retourne le chemin du fichier de test d'importation CSV.
     *
     * @return {@code String} : Chemin du fichier de test CSV.
     */
    public static String getFichierTestImportaionCsv() {
        return CHEMIN_TEST_IMPORTATION_CSV;
    }

    /**
     * Retourne le chemin du fichier de test de traitement JSON.
     *
     * @return {@code String} : Chemin du fichier de test JSON.
     */
    public static String getCheminTestTraitementJson() {
        return CHEMIN_TEST_TRAITEMENT_JSON;
    }

    /**
     * Retourne le chemin du fichier de test de traitement CSV.
     *
     * @return {@code String} : Chemin du fichier de test CSV.
     */
    public static String getCheminTestTraitementCsv() {
        return CHEMIN_TEST_TRAITEMENT_CSV;
    }

    /**
     * Retourne le chemin du fichier CSV.
     *
     * @return {@code String} : Chemin du fichier CSV.
     */
    public static String getCheminFichierCsv() {
        return CHEMIN_FICHIER_CSV;
    }

    /**
     * Retourne le chemin du fichier JSON.
     *
     * @return {@code String} : Chemin du fichier JSON.
     */
    public static String getCheminFichierJson() {
        return CHEMIN_FICHIER_JSON;
    }

    /**
     * Retourne le chemin du fichier d'erreur.
     *
     * @return {@code String} : Chemin du fichier d'erreur.
     */
    public static String getCheminFichierErreur() {
        return CHEMIN_FICHIER_ERREUR;
    }

    /**
     * Retourne l'en-tête du fichier CSV.
     *
     * @return {@code String} : En-tête du fichier CSV.
     */
    public static String getEnteteFichierCsv() {
        return ENTETE_FICHIER_CSV;
    }

    /**
     * Retourne la couleur du bouton désactivé.
     *
     * @return {@code Color} : Couleur du bouton désactivé.
     */
    public static Color getColorOff() {
        return COLOR_OFF;
    }

    /**
     * Retourne la couleur du bouton activé.
     *
     * @return {@code Color} : Couleur du bouton activé.
     */
    public static Color getColorOn() {
        return COLOR_ON;
    }

    /**
     * Retourne le chemin du fichier de rapport HTML.
     *
     * @return {@code String} : Chemin du fichier de rapport HTML.
     */
    public static String getCheminFichierRapportHtml() {
        return CHEMIN_FICHIER_RAPPORT_HTML;
    }

    /**
     * Retourne le chemin du fichier de rapport PDF.
     *
     * @return {@code String} : Chemin du fichier de rapport PDF.
     */
    public static String getCheminFichierRapportPdf() {
        return CHEMIN_FICHIER_RAPPORT_PDF;
    }

    /**
     * Retourne le chemin du dossier des diagrammes.
     *
     * @return {@code String} : Chemin du dossier des diagrammes.
     */
    public static String getCheminDossierDiagramme() {
        return CHEMIN_DOSSIER_DIAGRAMME;
    }

    /**
     * Retourne le nom du diagramme pour le domaine thématique.
     *
     * @return {@code String} : Nom du diagramme pour le domaine thématique.
     */
    public static String getNomDiagrammeDomaineThematique() {
        return NOM_DIAGRAMME_DOMAINE_THEMATIQUE;
    }

    /**
     * Retourne le nom du diagramme pour les critères.
     *
     * @return {@code String} : Nom du diagramme pour les critères.
     */
    public static String getNomDiagrammeCritere() {
        return NOM_DIAGRAMME_CRITERE;
    }

    /**
     * Retourne le nom du diagramme pour l'année de création.
     *
     * @return {@code String} : Nom du diagramme pour l'année de création.
     */
    public static String getNomDiagrammeAnneeCreation() {
        return NOM_DIAGRAMME_ANNEE_CREATION;
    }
}
