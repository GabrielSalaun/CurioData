package src.fr.univrennes.istic.l2gen.constants;

/**
 * Classe contenant les propriétés du package.
 * <p>
 * Ce fichier contient les propriétés du package. Il inclut les chemins de
 * fichiers, de l'entete CSV, ainsi que l'url de la base de donnée utilisées
 * dans l'application. Les propriétés sont les suivantes :
 * <ul>
 * <li>CHEMIN_DOSSIER_DIAGRAMME : Chemin du dossier des diagrammes.</li>
 * <li>CHEMIN_FICHIER_CHECKMARK : Chemin du fichier de checkmark.</li>
 * <li>CHEMIN_FICHIER_CROIX : Chemin du fichier de croix.</li>
 * <li>CHEMIN_FICHIER_CSV : Chemin du fichier CSV.</li>
 * <li>CHEMIN_FICHIER_JSON : Chemin du fichier JSON.</li>
 * <li>CHEMIN_FICHIER_ERREUR : Chemin du fichier d'erreur.</li>
 * <li>CHEMIN_FICHIER_RAPPORT_HTML : Chemin du fichier de rapport HTML.</li>
 * <li>CHEMIN_FICHIER_RAPPORT_PDF : Chemin du fichier de rapport PDF.</li>
 * <li>CHEMIN_TEST_IMPORTATION_JSON : Chemin du fichier de test d'importation
 * JSON.</li>
 * <li>CHEMIN_TEST_IMPORTATION_CSV : Chemin du fichier de test d'importation
 * CSV.</li>
 * <li>CHEMIN_TEST_TRAITEMENT_JSON : Chemin du fichier de test de traitement
 * JSON.</li>
 * <li>CHEMIN_TEST_TRAITEMENT_CSV : Chemin du fichier de test de traitement
 * CSV.</li>
 * <li>CHEMIN_FICHIER_FIREFOX_LINUX : CHein du fichier de Firefox pour
 * Linux.</li>
 * <li>CHEMIN_FICHIER_FIREFOX_MAC : Chemin du fichier de Firefox pour Mac.</li>
 * <li>CHEMIN_FICHIER_FIREFOX_WIN : Chemin du fichier de Firefox pour
 * Windows.</li>
 * <li>ENTETE_FICHIER_CSV : En-tête du fichier CSV.</li>
 * <li>NOM_DIAGRAMME_DOMAINE_THEMATIQUE : Nom du diagramme pour le domaine
 * thématique.</li>
 * <li>NOM_DIAGRAMME_CRITERE : Nom du diagramme pour les critères.</li>
 * <li>NOM_DIAGRAMME_ANNEE_CREATION : Nom du diagramme pour l'année de
 * création.</li>
 * <li>URL_JSON : URL du fichier JSON à télécharger.</li>
 * </ul>
 * <p>
 *
 * @see <a href=
 *      "https://data.culture.gouv.fr/api/explore/v2.1/catalog/datasets/musees-de-france-base-museofile/exports/json">URL
 *      JSON</a>
 * @see <a href=
 *      "https://data.culture.gouv.fr/explore/dataset/musees-de-france-base-museofile/information/">Documentation
 *      de l'API</a>
 * @author CurioData
 * @version 1.0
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
     * Chemin du dossier des diagrammes.
     */
    private static final String CHEMIN_DOSSIER_DIAGRAMME = "data/diagramme/";

    /**
     * Chemin du fichier de checkmark.
     */
    private static final String CHEMIN_FICHIER_CHECKMARK = "ressources/graphisms/Checkmark.png";

    /**
     * Chemin du fichier d'aide.
     */
    private static final String CHEMIN_FICHIER_HELP = "ressources/graphisms/helpIcon.png";

    /**
     * Chemin du fichier de croix.
     */
    private static final String CHEMIN_FICHIER_CROIX = "ressources/graphisms/Erreur.png";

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
     * Chemin du fichier de Firefox pour Linux.
     */
    private static final String CHEMIN_FICHIER_FIREFOX_LINUX = "/usr/bin/firefox";

    /**
     * Chemin du fichier de Firefox pour Mac.
     */
    private static final String CHEMIN_FICHIER_FIREFOX_MAC = "/Applications/Firefox.app/Contents/MacOS/firefox";

    /**
     * Chemin du fichier de Firefox pour Windows.
     */
    private static final String CHEMIN_FICHIER_FIREFOX_WIN = "C:\\Program Files\\Mozilla Firefox\\firefox.exe";

    /**
     * Chemin du fichier de rapport HTML.
     */
    private static final String CHEMIN_FICHIER_RAPPORT_HTML = "data//rapport//rapport.html";

    /**
     * Chemin du fichier de rapport PDF.
     */
    private static final String CHEMIN_FICHIER_RAPPORT_PDF = "data/rapport/rapport.pdf";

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
     * URL du fichier JSON à télécharger.
     */
    private static final String URL_JSON = "https://data.culture.gouv.fr/api/explore/v2.1/catalog/datasets/musees-de-france-base-museofile/exports/json";

    /**
     * Retourne le chemin du dossier des diagrammes.
     *
     * @return {@code String} : Chemin du dossier des diagrammes.
     */
    public static String getCheminDossierDiagramme() {
        return CHEMIN_DOSSIER_DIAGRAMME;
    }

    /**
     * Retourne le chemin du fichier de checkmark.
     *
     * @return {@code String} : Chemin du fichier de checkmark.
     */
    public static String getCheminFichierCheckmark() {
        return CHEMIN_FICHIER_CHECKMARK;
    }

    /**
     * Retourne le chemin du fichier d'aide.
     *
     * @return {@code String} : Chemin du fichier d'aide.
     */
    public static String getCheminFichierHelp() {
        return CHEMIN_FICHIER_HELP;
    }

    /**
     * Retourne le chemin du fichier de croix.
     *
     * @return {@code String} : Chemin du fichier de croix.
     */
    public static String getCheminFichierCroix() {
        return CHEMIN_FICHIER_CROIX;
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
     * Retourne le chemin du fichier de Firefox pour Linux.
     *
     * @return {@code String} : Chemin du fichier de Firefox pour Linux.
     */
    public static String getCheminFichierFirefoxLinux() {
        return CHEMIN_FICHIER_FIREFOX_LINUX;
    }

    /**
     * Retourne le chemin du fichier de Firefox pour Mac.
     *
     * @return {@code String} : Chemin du fichier de Firefox pour Mac.
     */
    public static String getCheminFichierFirefoxMac() {
        return CHEMIN_FICHIER_FIREFOX_MAC;
    }

    /**
     * Retourne le chemin du fichier de Firefox pour Windows.
     *
     * @return {@code String} : Chemin du fichier de Firefox pour Windows.
     */
    public static String getCheminFichierFirefoxWindows() {
        return CHEMIN_FICHIER_FIREFOX_WIN;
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
     * Retourne l'en-tête du fichier CSV.
     *
     * @return {@code String} : En-tête du fichier CSV.
     */
    public static String getEnteteFichierCsv() {
        return ENTETE_FICHIER_CSV;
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

    /**
     * Retourne l'URL du fichier JSON.
     *
     * @return {@code String} : URL du fichier JSON.
     */
    public static String getUrlJson() {
        return URL_JSON;
    }
}
