package src.fr.univrennes.istic.l2gen.service.gestion;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.FileNotFoundException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.text.Normalizer;
import java.time.Duration;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Pattern;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONException;
import src.fr.univrennes.istic.l2gen.constants.Propriete;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurCritique;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurFatale;
import src.fr.univrennes.istic.l2gen.service.importation.Importation;
import src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelDescription;
import src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelRecherche;

/**
 * Classe utilitaire centralisant l’ensemble des traitements appliqués aux
 * données des musées.
 * <p>
 * {@code Traitements} gère l’importation, la transformation, la validation et
 * le filtrage des données relatives aux musées à partir de sources externes au
 * format CSV ou JSON. Elle constitue le cœur du traitement métier de
 * l’application.
 * </p>
 *
 * <p>
 * Les principales fonctionnalités incluent :
 * <ul>
 * <li>La lecture et l’analyse de fichiers CSV contenant des métadonnées sur les
 * musées</li>
 * <li>Le nettoyage et le formatage de chaînes de caractères et de coordonnées
 * géographiques</li>
 * <li>La vérification de l’accessibilité des sites web associés</li>
 * <li>Le filtrage dynamique des musées selon divers critères (région,
 * département, thématique)</li>
 * <li>La validation syntaxique des URLs fournies</li>
 * </ul>
 * </p>
 *
 * <p>
 * Cette classe est destinée à être utilisée par les composants de l’interface
 * utilisateur et les modules d’importation pour préparer les données à
 * l’affichage ou à la génération de rapports.
 * </p>
 *
 * @author CurioData
 * @version 1.0
 *
 * @see #recuperationDonnees()
 * @see #museesCorrespondants()
 * @see #formatCoords(String)
 * @see #formatString(String)
 * @see #checkWebSite(String)
 * @see #valideURL(String)
 */
public class Traitements {

    /**
     * Liste des thèmes des musées.
     */
    private Set<String> domaineThematique;

    /**
     * Liste des départements des musées.
     */
    private Set<String> departements;

    /**
     * Liste des régions des musées.
     */
    private Set<String> regions;

    /**
     * Liste des musées sous protection car historiques.
     */
    private List<Musee> listMuseesProtections;

    /**
     * Set des noms de touts les musées
     */
    private Set<String> noms;

    /**
     * Set des villes de touts les musées
     */
    private Set<String> villes;

    /**
     * Objet description, pour recuperer les éléments selectionnés par l'utilisateur
     */
    private PanelDescription donneesSelectionnees;

    /**
     * Liste de tout les musées
     */
    private List<Musee> listMusees;

    /**
     * Liste des musées qui correspondent aux critères de selection
     */
    private List<Musee> museesSelectionnes;

    /**
     * Construit une instance de {@code Traitements} et initialise les structures de
     * données associées.
     * <p>
     * Ce constructeur prépare toutes les collections nécessaires au traitement des
     * musées, notamment les domaines thématiques, les départements, les régions,
     * les musées, les protections et les sélections. Ces listes sont utilisées pour
     * alimenter les composants graphiques tels que les {@code JComboBox} ou pour
     * les traitements métier.
     * </p>
     */
    public Traitements() {
        domaineThematique = new TreeSet<>(); // Set des domaines thématiques afficher dans JComboBox
        departements = new TreeSet<>(); // Set des départements afficher dans JComboBox
        regions = new TreeSet<>(); // Set des régions afficher dans JComboBox
        listMusees = new ArrayList<>(); // Liste de tout les musées
        listMuseesProtections = new ArrayList<>(); // Liste des musées protégés
        noms = new TreeSet<>(); // Set des noms officiels de musées
        villes = new TreeSet<>(); // Set des villes de musées
        museesSelectionnes = new ArrayList<>(); // Liste des musées sélectionnés
    }

    /**
     * Initialise les données nécessaires aux traitements des musées.
     * <p>
     * Cette méthode effectue les étapes suivantes :
     * </p>
     * <ul>
     * <li>Convertit le fichier source au format JSON en un fichier CSV.</li>
     * <li>Charge les données des musées à partir du fichier CSV.</li>
     * <li>Filtre les musées protégés et les stocke dans une liste dédiée.</li>
     * <li>Nettoie et harmonise les noms de thématiques (espaces,
     * capitalisation).</li>
     * <li>Exclut les thématiques non valides (ex. : {@code "non specifie"}).</li>
     * </ul>
     *
     * @see #convertiseurJsonEnCSV(String)
     * @see #recuperationDonnees()
     */
    public void initialisation() {
        // Convertir le fichier JSON en fichier CSV
        convertiseurJsonEnCSV(); // Convertir le fichier JSON en fichier CSV
        recuperationDonnees(); // Récupérer les données du fichier CSV

        // Initialise la liste de tout les musées protégés.
        listMuseesProtections = listMusees.stream().filter(x -> x.isProtected()).toList();
        // Supprime les espaces en trop et met la première lettre en majuscule.
        domaineThematique = domaineThematique.stream().map(str -> formatString(str)).collect(Collectors.toSet());
        // Filtre le theme "non specifie" de la liste des thématiques.
        domaineThematique = domaineThematique.stream().filter(x -> !x.equals("non Specifie"))
                .collect(Collectors.toSet());
    }

    // ###########################################################################################################//
    // Conversion du fichier JSON en CSV //
    // ###########################################################################################################//

    /**
     * Convertit un fichier JSON en fichier CSV, uniquement si ce dernier n'existe
     * pas encore.
     * <p>
     * Cette méthode lit un fichier JSON localisé via les propriétés de
     * l'application, le convertit en un tableau de données (au format
     * {@code JSONArray}), puis sauvegarde son contenu dans un fichier CSV. Si le
     * fichier CSV existe déjà à l'emplacement spécifié, la conversion est ignorée.
     * </p>
     *
     * <p>
     * Cette opération est utilisée pour assurer la persistance ou la lisibilité des
     * données JSON dans un format tabulaire. En cas d'erreur de lecture ou de
     * contenu JSON invalide, une {@link ErreurCritique} est levée afin
     * d'interrompre le processus.
     * </p>
     *
     * @throws ErreurCritique si le contenu JSON source est nul ou invalide, ou si
     *                        une erreur de parsing survient.
     *
     * @see #lireFichier(String)
     * @see #getCheminAbsolue(String)
     * @see Propriete#getCheminFichierJson()
     * @see Propriete#getCheminFichierCsv()
     */
    public void convertiseurJsonEnCSV() {

        File fichierJSON = new File(Propriete.getCheminFichierJson());
        if (!fichierJSON.exists()) { // Vérifie si le fichier JSON n'existe pas
            Importation.telechargerJSON(Propriete.getCheminFichierJson()); // Télécharge le fichier JSON
        }

        // Créer un objet File avec le chemin du fichier CSV
        File fichierCSV = new File(Propriete.getCheminFichierCsv());
        if (!fichierCSV.exists()) { // Vérifie si le fichier CSV n'existe pas
            String contenuJSON = lireFichier(Propriete.getCheminFichierJson()); // Lire le contenu du fichier JSON
            if (contenuJSON == null) { // Si le contenu du fichier JSON est null

                throw new ErreurCritique(
                        "Veuillez vérifier que le fichier JSON est correct ",
                        Traitements.class,
                        new IllegalArgumentException("Le contenu du fichier JSON est null."));
            }

            JSONArray tableauJSON = new JSONArray(contenuJSON); // Convertir le contenu en tableau JSON
            sauvegardeCsv(tableauJSON, Propriete.getCheminFichierCsv()); // Enregistrer les données dans un fichier CSV
        }
    }

    /**
     * Lit et retourne le contenu d'un fichier texte sous forme de chaîne de
     * caractères.
     * <p>
     * Cette méthode lit l'intégralité du fichier spécifié, ligne par ligne, en
     * utilisant un tampon de lecture, puis concatène toutes les lignes pour
     * produire une seule chaîne. Le chemin peut être relatif ou absolu ; il est
     * converti automatiquement en chemin absolu via
     * {@link #getCheminAbsolue(String)}.
     * </p>
     *
     * <p>
     * Plusieurs exceptions peuvent être levées selon la nature du problème
     * rencontré : chemin null ou vide, fichier inexistant, erreur d'entrée/sortie,
     * ou toute autre erreur inattendue.
     * </p>
     *
     * @param cheminFichier {@code String} le chemin relatif ou absolu du fichier à
     *                      lire ; ne doit pas être {@code null} ni vide.
     * @return une chaîne de caractères représentant le contenu complet du fichier
     *         lu.
     *
     * @throws IllegalArgumentException si le chemin fourni est {@code null} ou
     *                                  vide.
     * @throws FileNotFoundException    si le fichier spécifié est introuvable.
     * @throws IOException              si une erreur d'entrée/sortie survient lors
     *                                  de la lecture.
     * @throws Exception                pour toute autre erreur non anticipée
     *                                  pendant la lecture du fichier.
     *
     * @see #getCheminAbsolue(String)
     */
    public static String lireFichier(String cheminFichier) {
        if (cheminFichier == null || cheminFichier.isBlank()) { // Si le chemin du fichier est null ou vide
            throw new ErreurFatale(
                    "Veuillez vérifier que le chemin du fichier est correct " + cheminFichier,
                    Traitements.class,
                    new IllegalArgumentException("Le chemin du fichier ne peut pas être null ou vide."));
        }

        StringBuilder contenu = new StringBuilder();
        // Lire le fichier en utilisant le chemin absolu
        try (BufferedReader reader = new BufferedReader(new FileReader(getCheminAbsolue(cheminFichier)))) {
            String ligne;
            while ((ligne = reader.readLine()) != null) { // Lire le fichier ligne par ligne
                contenu.append(ligne); // Ajouter la ligne au contenu
            }

        } catch (IllegalArgumentException e) { // Si le chemin du fichier est null ou vide
            throw new ErreurCritique(
                    "Veuillez vérifier que le chemin du fichier est correct " + cheminFichier,
                    Traitements.class,
                    new IllegalArgumentException("Le chemin du fichier ne peut pas être null ou vide."));

        } catch (FileNotFoundException e) { // Si le fichier est introuvable
            throw new ErreurCritique(
                    "Vérifiez que le chemin est correct et que le fichier existe " + cheminFichier,
                    Traitements.class,
                    new FileNotFoundException("Le fichier spécifié n'existe pas."));

        } catch (IOException e) { // Si une erreur est survenue lors de la lecture du fichier
            throw new ErreurCritique(
                    "Vérifiez les permissions ou la validité du fichier " + cheminFichier,
                    Traitements.class,
                    new IOException("Erreur lors de la lecture du fichier JSON."));

        } catch (Exception e) { // Si une erreur inattendue est survenue lors de la lecture du fichier
            throw new ErreurCritique(
                    "Veuillez vérifier que le fichier JSON est correct " + cheminFichier,
                    Traitements.class,
                    new Exception("Erreur inattendue lors de la lecture du fichier JSON."));
        }
        return contenu.toString(); // Retourner le contenu du fichier sous forme de chaîne de caractères
    }

    /**
     * Résout et retourne le chemin absolu canonique d'un fichier à partir d'un
     * chemin donné.
     * <p>
     * Cette méthode transforme un chemin relatif ou absolu en un chemin canonique
     * complet, éliminant les éléments ambigus tels que {@code "."} et {@code ".."}.
     * Elle vérifie également l'existence du fichier avant de retourner son chemin
     * absolu.
     * </p>
     *
     * <p>
     * Des exceptions spécifiques sont levées en cas de chemin invalide, de fichier
     * inexistant, ou de problème lors de la résolution du chemin.
     * </p>
     *
     * @param cheminFichier {@code String} le chemin relatif ou absolu du fichier
     *                      (ne doit pas être {@code null} ni vide).
     * @return le chemin absolu et canonique du fichier.
     *
     * @throws IllegalArgumentException si le chemin est {@code null} ou vide.
     * @throws FileNotFoundException    si le fichier spécifié n'existe pas.
     * @throws IOException              si une erreur d'entrée/sortie survient lors
     *                                  de la résolution.
     * @throws Exception                pour toute autre erreur inattendue.
     */
    public static String getCheminAbsolue(String cheminFichier) {
        if (cheminFichier == null || cheminFichier.isBlank()) { // Si le chemin du fichier est null ou vide
            throw new ErreurCritique(
                    "Veuillez vérifier que le chemin du fichier est correct " + cheminFichier,
                    Traitements.class,
                    new IllegalArgumentException("Le chemin du fichier ne peut pas être null ou vide."));
        }

        try {
            // chemin canonique = chemin absolu sans les liens symboliques (ex: ., ..)
            String cheminCanonical = new File(cheminFichier).getCanonicalPath();
            File cheminFile = new File(cheminCanonical); // Créer un objet File avec le chemin canonique

            if (!cheminFile.exists()) { // Si le fichier n'existe pas
                throw new ErreurCritique(
                        "Vérifiez que le chemin est correct et que le fichier existe " + cheminFichier,
                        Traitements.class,
                        new FileNotFoundException("Le fichier n'existe pas."));
            }

            return cheminFile.getAbsolutePath(); // Récupérer le chemin absolu du fichier

        } catch (FileNotFoundException e) { // Si le fichier est introuvable
            throw new ErreurCritique(
                    "Vérifiez que le chemin est correct et que le fichier existe " + cheminFichier,
                    Traitements.class,
                    new FileNotFoundException("Le fichier spécifié n'existe pas."));

        } catch (IllegalArgumentException e) { // Si le chemin du fichier est null ou vide
            throw new ErreurCritique(
                    "Veuillez vérifier qu'il n'est ni null ni vide " + cheminFichier,
                    Traitements.class,
                    new IllegalArgumentException("Le chemin du fichier ne peut pas être null ou vide."));

        } catch (IOException e) { // Si une erreur est survenue dans le chemin absolu du fichier
            throw new ErreurCritique(
                    "Vérifiez les permissions ou la validité du chemin " + cheminFichier,
                    Traitements.class,
                    new IOException("Erreur dans le chemin absolu du fichier."));

        } catch (Exception e) { // Si une erreur inattendue est survenue lors de la lecture du fichier
            throw new ErreurCritique(
                    "Veuillez vérifier le fichier et réessayer " + cheminFichier,
                    Traitements.class,
                    new Exception("Erreur inattendue lors de la lecture du fichier."));
        }
    }

    /**
     * Enregistre les données d'un tableau JSON représentant des musées dans un
     * fichier CSV.
     * <p>
     * Chaque objet JSON du tableau est transformé en une ligne du fichier CSV, en
     * respectant un format prédéfini. Les valeurs nulles, absentes ou non conformes
     * sont remplacées par la mention {@code "non specifie"} pour garantir
     * l'intégrité du fichier.
     * </p>
     *
     * <p>
     * Cette méthode gère également les problèmes d'encodage (UTF-8), les
     * séparateurs conflictuels (remplacement des points-virgules internes), et la
     * normalisation des champs comme les coordonnées ou les dates.
     * </p>
     *
     * <p>
     * <b>Champs traités pour chaque musée :</b>
     * </p>
     * <ul>
     * <li><b>nom_officiel</b> : nom principal du musée (tronqué s’il contient
     * plusieurs noms, remplace "N/A" par "non specifie")</li>
     * <li><b>region</b> : région administrative</li>
     * <li><b>departement</b> : département administratif</li>
     * <li><b>domaine_thematique</b> : domaine thématique principal (obtenu via
     * {@link #getDomaineThematique})</li>
     * <li><b>ville</b> : ville de localisation</li>
     * <li><b>adresse</b> : adresse postale (les points-virgules sont remplacés par
     * des virgules)</li>
     * <li><b>annee_creation</b> : année de création (validée comme entier, sinon
     * remplacée par "non specifie")</li>
     * <li><b>categorie</b> : type ou classification du musée</li>
     * <li><b>histoire</b> : informations historiques (points-virgules
     * remplacés)</li>
     * <li><b>themes</b> : liste des thèmes associés (séparés et nettoyés)</li>
     * <li><b>protection_batiment</b> : statut de protection du bâtiment</li>
     * <li><b>url</b> : site web officiel (si disponible)</li>
     * <li><b>coordonnees</b> : coordonnées géographiques (formatées via
     * {@link #formatCoords})</li>
     * </ul>
     *
     * @param tableauJson   {@code JSONArray} contenant les objets JSON représentant
     *                      les musées à exporter.
     * @param cheminFichier {@code String} chemin absolu ou relatif du fichier CSV
     *                      de destination.
     *
     * @throws IllegalArgumentException si le tableau JSON ou le chemin du fichier
     *                                  est null ou vide.
     * @throws JSONException            si l’un des objets JSON est invalide ou
     *                                  incomplet.
     * @throws IOException              si une erreur d’écriture survient (accès au
     *                                  fichier, permissions, etc.).
     * @throws Exception                pour toute autre erreur inattendue lors du
     *                                  traitement ou de l’écriture.
     *
     * @see #getCheminAbsolue(String)
     * @see #saisiValide(JSONArray, String)
     * @see #getDomaineThematique(JSONObject)
     */
    public static void sauvegardeCsv(JSONArray tableauJson, String cheminFichier) {
        // Vérifier si le tableau JSON et le chemin du fichier ne sont pas null ou vides
        saisiValide(tableauJson, cheminFichier);
        // Écrire les données dans le fichier CSV
        try (BufferedWriter fichierCSV = new BufferedWriter(
                new OutputStreamWriter( // Écrire dans le fichier CSV
                        // Créer un FileOutputStream pour écrire dans le fichier CSV
                        // utilisation de l'encodage UTF-8 pour éviter les problèmes d'accents
                        new FileOutputStream(cheminFichier), StandardCharsets.UTF_8))) {

            // Écrire les en-têtes du fichier CSV
            fichierCSV.write(Propriete.getEnteteFichierCsv());

            // Itérer sur le tableau JSON
            for (int i = 0; i < tableauJson.length(); i++) {
                // Récupérer chaque objet JSON du tableau
                JSONObject musee = tableauJson.getJSONObject(i);
                if (musee == null) { // Si l'objet JSON est null
                    throw new ErreurCritique("Veuillez vérifier que le tableau JSON est correct ",
                            Traitements.class,
                            new JSONException("Un des objets JSON est null."));
                }

                // Récupérer les données du musée et enlever les accents
                String nomOfficiel = enleverAccents(
                        musee.optString("nom_officiel", "non specifie").replace("N/A", "non specifie"));
                nomOfficiel = nomOfficiel.split(";")[0]; // prends le premier nom d'un musée si il en a plusieurs.

                String region = enleverAccents(
                        musee.optString("region", "non specifie").replace("N/A", "non specifie"));

                String departement = enleverAccents(
                        musee.optString("departement", "non specifie").replace("N/A", "non specifie"));

                String domaineThematique = enleverAccents(getDomaineThematique(musee).replace("N/A", "non specifie")
                        .replace("Beaux-art", "Beaux-Art").replace("OCéanie", "Océanie"));

                String ville = enleverAccents(musee.optString("ville", "non specifie").replace("N/A", "non specifie"));

                String adresse = enleverAccents(
                        musee.optString("adresse", "non specifie").replace("N/A", "non specifie"));
                // remplace les points-virgules par des virgules pour éviter les confusions avec
                // la séparation CSV.
                adresse = adresse.replace(";", ",");

                String anneeCreation = musee.optString("annee_creation", "non specifie").replace("N/A", "non specifie");
                // Convertit les dates non conformes en "non specifie".
                try {
                    Integer.valueOf(anneeCreation);
                } catch (NumberFormatException nfe) {
                    anneeCreation = "non specifie";
                }

                String categorie = enleverAccents(
                        musee.optString("categorie", "non specifie").replace("N/A", "non specifie"));
                categorie = categorie.replace(";", ","); // plusieurs catégories sont séparées par des points-virgules.

                String histoire = enleverAccents(
                        musee.optString("histoire", "non specifie").replace("N/A", "non specifie"));
                histoire = histoire.replace(";", ","); // plusieurs histoires sont séparées par des points-virgules.

                String themes = enleverAccents(
                        musee.optString("themes", "non specifie").replace("N/A", "non specifie"));
                themes = themes.replace(";", ","); // plusieurs thèmes sont séparés par des points virgules.

                String protectionBatiment = enleverAccents(
                        musee.optString("protection_batiment", "non specifie").replace("N/A",
                                "non specifie"));
                protectionBatiment = protectionBatiment.replace(";", ",");

                String url = enleverAccents(musee.optString("url", "non specifie").replace("N/A", "non specifie"));

                String coordonnes = enleverAccents(
                        musee.optString("coordonnees", "non specifie").replace("N/A", "non specifie"));
                coordonnes = formatCoords(coordonnes);

                // Écrire les données dans le fichier CSV
                // %s = chaîne de caractères et %n = saut de ligne
                fichierCSV.write(String.format("%s;%s;%s;%s;%s;%s;%s;%s;%s;%s;%s;%s;%s;%n",
                        nomOfficiel,
                        region,
                        departement,
                        domaineThematique,
                        ville,
                        adresse,
                        anneeCreation,
                        categorie,
                        histoire,
                        themes,
                        protectionBatiment,
                        url,
                        coordonnes));
            }
        } catch (IllegalArgumentException e) { // Si le tableau JSON ou le chemin du fichier est null ou vide
            throw new ErreurCritique(
                    "Veuillez vérifier que le tableau JSON est correct " + cheminFichier,
                    Traitements.class,
                    new IllegalArgumentException(
                            "Le tableau JSON ou le chemin du fichier ne peuvent pas être null ou vides."));

        } catch (JSONException e) { // Si le tableau JSON est invalide ou incomplet
            throw new ErreurCritique(
                    "Veuillez vérifier que le fichier CSV est correct " + cheminFichier,
                    Traitements.class,
                    new JSONException("Erreur lors de la lecture du tableau JSON."));

        } catch (IOException e) { // Si une erreur est survenue lors de l'écriture du fichier
            throw new ErreurCritique(
                    "Veuillez vérifier que le chemin du fichier est correct " + cheminFichier,
                    Traitements.class,
                    new IOException("Erreur lors de l'écriture du fichier CSV."));

        } catch (Exception e) { // Si une erreur inattendue est survenue lors de la lecture du fichier
            throw new ErreurCritique(
                    "Veuillez vérifier que le fichier CSV est correct ",
                    Traitements.class,
                    new Exception("Erreur inattendue lors de la lecture du fichier CSV."));
        }
    }

    /**
     * Vérifie la validité des paramètres nécessaires à l’enregistrement d’un
     * fichier CSV.
     * <p>
     * Cette méthode assure que :
     * <ul>
     * <li>Le tableau JSON à exporter n’est ni {@code null} ni vide</li>
     * <li>Le chemin du fichier de destination est spécifié et non vide</li>
     * </ul>
     * Elle lance une exception en cas d’anomalie pour prévenir toute erreur
     * critique lors de l’écriture du fichier.
     * </p>
     *
     * @param tableauJson   {@code JSONArray} contenant les données à exporter. Ne
     *                      doit pas être {@code null} ni vide.
     * @param cheminFichier {@code String} représentant le chemin (absolu ou
     *                      relatif) vers le fichier CSV de destination. Ne doit pas
     *                      être {@code null} ni vide.
     *
     * @throws IllegalArgumentException si {@code tableauJson} est {@code null} ou
     *                                  vide, ou si {@code cheminFichier} est
     *                                  {@code null}, vide ou composé uniquement
     *                                  d'espaces.
     * @throws ErreurCritique           si une erreur de validation est détectée,
     *                                  contenant un message explicite pour
     *                                  faciliter le diagnostic.
     */
    private static void saisiValide(JSONArray tableauJson, String cheminFichier) {
        // Vérifie si le tableau JSON et le chemin du fichier ne sont pas null ou vides
        if (cheminFichier == null || cheminFichier.isBlank()) {
            throw new ErreurCritique(
                    "Veuillez vérifier que le fichier existe et que le chemin est correct " + cheminFichier,
                    Traitements.class,
                    new IllegalArgumentException("Le chemin du fichier ne peut pas être null ou vide."));
        }
        if (tableauJson == null || tableauJson.isEmpty()) {
            throw new ErreurCritique(
                    "Veuillez vérifier que le tableau JSON est correct",
                    Traitements.class,
                    new IllegalArgumentException("Le tableau JSON ne peut pas être null ou vide."));
        }
    }

    public static String enleverAccents(String str) {
        if (str == null) {
            return null;
        }

        // Normalisation de la chaîne pour enlever les accents (forme décomposée)
        String normalise = Normalizer.normalize(str, Normalizer.Form.NFD);

        // Suppression des caractères diacritiques (accents, tilde, etc.)
        Pattern pattern = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");
        return pattern.matcher(normalise).replaceAll("");
    }

    /**
     * Extrait et formate le ou les domaines thématiques d’un musée à partir d’un
     * objet JSON.
     * <p>
     * Cette méthode lit le champ {@code "domaine_thematique"} dans l’objet JSON
     * représentant un musée. Si ce champ existe et contient un tableau, chaque
     * élément est converti en chaîne de caractères, puis les éléments sont
     * concaténés en une seule chaîne, séparés par des virgules. Si le champ est
     * absent, vide ou invalide, la méthode retourne la valeur
     * {@code "non specifie"}.
     * </p>
     *
     * @param musee {@code JSONObject} représentant un musée, contenant
     *              potentiellement le champ {@code "domaine_thematique"}.
     * @return Une chaîne contenant les domaines thématiques séparés par des
     *         virgules, ou {@code "non specifie"} si aucune information pertinente
     *         n’est disponible.
     */
    private static String getDomaineThematique(JSONObject musee) {
        // Récupérer le domaine thématique du musée
        JSONArray tableauDomaines = musee.optJSONArray("domaine_thematique");
        // Vérifie si le domaine thématique est null
        if (tableauDomaines != null) {
            // Convertir le tableau en liste de chaînes de caractères
            List<String> listeDomaines = tableauDomaines.toList().stream()
                    // Convertir chaque élément en chaîne de caractères
                    .map(Object::toString)
                    // Collecter les éléments dans une liste
                    .toList();
            // delimiter les éléments de la liste par des virgules
            return String.join(",", listeDomaines);
        } else {
            return "non specifie"; // Si le domaine thématique est null, retourner "non specifie"
        }
    }

    /**
     * Formate une chaîne représentant des coordonnées géographiques en inversant
     * l'ordre pour obtenir le format standard {@code "latitude,longitude"}.
     * <p>
     * Cette méthode prend une chaîne au format supposé
     * {@code "longitude:xx,latitude:yy"} (par exemple :
     * {@code "longitude:2.35,latitude:48.85"}) et retourne une
     * nouvelle chaîne où la latitude précède la longitude, séparées par une virgule
     * : {@code "48.85,2.35"}.
     * </p>
     * <p>
     * Si la chaîne d'entrée ne suit pas le format attendu, un comportement
     * inattendu ou une exception {@code ArrayIndexOutOfBoundsException} peut
     * survenir. Aucun contrôle de validité n’est effectué sur le format ou le
     * contenu des coordonnées.
     * </p>
     *
     * @param coords {@code String} la chaîne représentant les coordonnées au format
     *               {@code "longitude:xx,latitude:yy"}.
     * @return une chaîne au format {@code "latitude,longitude"}.
     * @throws ArrayIndexOutOfBoundsException si la chaîne d'entrée n’est pas
     *                                        correctement structurée.
     */
    private static String formatCoords(String coords) {
        String[] c = coords.split(","); // Récupérer les coordonnées séparées par une virgule
        String longitude = c[0].split(":")[1]; // Récupérer la longitude
        String latitude = c[1].split(":")[1].replace("}", ""); // Récupérer la latitude
        // Formater les coordonnées pour qu'elles soient séparées par une virgule
        return latitude + "," + longitude;
    }

    // ###########################################################################################################//
    // Méthodes de traitement des données pour l'interface graphique //
    // ###########################################################################################################//

    /**
     * Charge les données depuis un fichier CSV pour alimenter les collections de
     * musées, domaines thématiques, départements et régions.
     *
     * <p>
     * Cette méthode lit le fichier CSV spécifié par les propriétés de configuration
     * (via {@link Propriete#getCheminFichierCsv()}) et extrait les informations
     * ligne par ligne pour créer des instances de {@link Musee}. Elle alimente
     * également les listes suivantes :
     * </p>
     * 
     * <ul>
     * <li><b>listMusees</b> : liste complète des objets {@link Musee} créés</li>
     * <li><b>domaineThematique</b> : liste des domaines thématiques uniques</li>
     * <li><b>departements</b> : liste des départements uniques</li>
     * <li><b>regions</b> : liste des régions uniques</li>
     * <li><b>listNomsMusees</b> : liste des noms officiels des musées</li>
     * </ul>
     *
     * <p>
     * Le fichier CSV est censé contenir au moins 13 colonnes par ligne (séparées
     * par des points-virgules), dans l'ordre suivant :
     * </p>
     * 
     * <ol>
     * <li>Nom officiel du musée</li>
     * <li>Région</li>
     * <li>Département</li>
     * <li>Domaines thématiques (séparés par des virgules)</li>
     * <li>Ville</li>
     * <li>Adresse</li>
     * <li>Année de création</li>
     * <li>Catégorie</li>
     * <li>Histoire</li>
     * <li>Thèmes (séparés par des virgules)</li>
     * <li>Protection (par exemple : "non specifie" ou autre)</li>
     * <li>URL du musée</li>
     * <li>Coordonnées géographiques</li>
     * </ol>
     *
     * @throws IllegalArgumentException si le fichier est absent, vide, ou mal
     *                                  formé.
     * @throws IOException              si une erreur de lecture du fichier survient
     *                                  (par exemple : problème d'encodage ou accès
     *                                  disque).
     * @throws Exception                pour toute autre erreur inattendue lors de
     *                                  la lecture ou du traitement.
     *
     * @see Musee Représente un musée avec ses informations.
     * @see Propriete#getCheminFichierCsv() Pour récupérer le chemin du fichier CSV.
     * @see #formatString(String) Utilisé pour nettoyer et formater les chaînes
     *      extraites.
     */
    public void recuperationDonnees() {
        // Créer un objet File avec le chemin du fichier CSV
        File fichier = new File(Propriete.getCheminFichierCsv());

        // Vérifier si le fichier CSV existe et est un fichier
        if (!fichier.exists() || !fichier.isFile()) {
            throw new ErreurFatale(
                    "Veuillez vérifier que le fichier existe et que le chemin est correct "
                            + Propriete.getCheminFichierCsv(),
                    Traitements.class,
                    new FileNotFoundException("Le fichier " + Propriete.getCheminFichierCsv() + "n'existe pas."));
        }

        // Lire le fichier CSV
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(
                        new FileInputStream(fichier),
                        StandardCharsets.UTF_8))) { // force la lecture par l'encodage UTF-8

            String ligne;
            String headerLine = reader.readLine(); // Passer la première ligne
            // Vérifier si la première ligne est vide ou mal formée
            if (headerLine == null || headerLine.isBlank()) {
                throw new ErreurCritique(
                        "Veuillez vérifier que le fichier CSV est correct, notamment la première ligne.",
                        Traitements.class,
                        new IllegalArgumentException("Le fichier CSV est vide ou mal formé."));
            }

            while ((ligne = reader.readLine()) != null) { // Lire le fichier si la ligne n'est pas vide

                Musee musee = new Musee(); // Créer un nouvel objet musée
                String[] elements = ligne.split(";"); // Séparer les éléments par le point-virgule

                if (elements.length < 11) {
                    // Si la ligne est incomplète, lancer une exception
                    throw new ErreurFatale(
                            "Veuillez vérifier que le fichier CSV est correct",
                            Traitements.class,
                            new IllegalArgumentException("La ligne est incomplète."));
                }

                boolean isProtected = false;
                // Cherche si le musée est protégé ou non.
                if (!(elements[10].trim().equals("non specifie"))) {
                    isProtected = true;
                }

                // Initialise les données du musée.
                musee.setNomOfficiel(formatString(elements[0]));
                musee.setRegion(formatString(elements[1]));
                musee.setDepartement(formatString(elements[2]));

                // Décompose le String contenant les thématiques en plusieurs.
                for (String theme : elements[3].split(",")) {
                    domaineThematique.add(formatString(theme)); // Ajouter le domaine thématique à la liste
                    // Ajoute le theme à la liste des domaines du musée.
                    musee.addDomainesThematiques(formatString(theme));
                }

                musee.setVille(formatString(elements[4]));
                musee.setAdresse(formatString(elements[5]));
                musee.setAnneeDeCreation(elements[6]);
                musee.setCategorie(formatString(elements[7]));
                musee.setHistoire(formatString(elements[8]));

                // Décompose le String contenant les thèmes en plusieurs.
                for (String theme : elements[9].split(",")) {
                    // Ajoute le theme à la liste des themes du musée.
                    musee.addThemes(formatString(theme));
                }

                musee.setProtected(isProtected);
                musee.setUrl(elements[11].trim());
                musee.setCoordonnees(elements[12]);

                noms.add(formatString(elements[0])); // Ajouter le nom du musée à la liste
                regions.add(formatString(elements[1])); // Ajouter la région à la liste
                departements.add(formatString(elements[2])); // Ajouter le département à la liste
                villes.add(formatString(elements[4])); // Ajouter le nom du musée à la liste
                listMusees.add(musee); // Ajoute le musée à la liste de tout les musées
            }
        } catch (IOException e) { // Si une erreur est survenue lors de la lecture du fichier
            throw new ErreurCritique(
                    "Veuillez vérifier que le fichier CSV est correct",
                    Traitements.class,
                    new IOException("Erreur lors de la lecture du fichier CSV."));

        } catch (Exception e) { // Si une erreur inattendue est survenue lors de la lecture du fichier
            throw new ErreurCritique(
                    "Veuillez vérifier que le fichier CSV est correct",
                    Traitements.class,
                    new Exception("Erreur inattendue lors de la lecture du fichier CSV."));
        }
    }

    /**
     * Formate une chaîne de caractères en supprimant les espaces superflus
     * et en mettant en majuscule la première lettre.
     * <p>
     * Cette méthode standardise les libellés (noms, régions, catégories, etc.)
     * en retirant les espaces en début et fin de chaîne, puis en capitalisant
     * la première lettre (le reste de la chaîne reste inchangé).
     * </p>
     *
     * @param mot {@code String} La chaîne à formater. Ne doit pas être
     *            {@code null}.
     * @return Une nouvelle chaîne formatée, avec la première lettre en majuscule
     *         et les espaces supprimés aux extrémités.
     * @throws ErreurCritique si {@code mot} est {@code null} ou vide
     *                        après suppression des espaces.
     */
    private String formatString(String mot) {
        if (mot == null) {
            throw new ErreurCritique(
                    "Veuillez vérifier que le fichier CSV est correct",
                    Traitements.class,
                    new IllegalArgumentException("Le mot ne peut pas être null."));
        }
        String newMot = mot.trim(); // Retire les espaces.
        // trouve le premier caractère.
        String firstChar = newMot.substring(0, 0);
        return newMot.replaceFirst(firstChar, firstChar.toUpperCase()); // Renvoie le String avec une majuscule.
    }

    /**
     * Getter la liste des thèmes.
     * <p>
     * Retourne la liste des thèmes des musées.
     * </p>
     *
     * @return Liste des thèmes
     */
    public List<String> getDomaineThematique() {
        // Tri les thèmes par ordre alphabétique
        return domaineThematique.stream().sorted().toList();
    }

    /**
     * Getter de la liste des départements.
     * <p>
     * Retourne la liste des départements des musées.
     * </p>
     *
     * @return Liste des départements
     */
    public List<String> getDepartements() {
        // Tri les départements par ordre alphabétique
        return departements.stream().sorted().toList();
    }

    /**
     * Getter de la liste des régions.
     * <p>
     * Retourne la liste des régions des musées.
     * </p>
     *
     * @return Liste des régions
     */
    public List<String> getRegions() {
        // Tri les régions par ordre alphabétique
        return regions.stream().sorted().toList();
    }

    public List<String> getVilles() {
        return villes.stream().sorted().toList();
    }

    public List<String> getNoms() {
        return noms.stream().sorted().toList();
    }

    /**
     * Getter de la liste de tout les musées.
     * <p>
     * Retourne la liste de tout les musées.
     * </p>
     *
     * @return Liste de tout les musées
     */
    public List<Musee> getMusees() {
        return listMusees;
    }

    /**
     * Getter de la liste des musées sous protection.
     * <p>
     * Retourne la liste des musées historiques sous protection.
     * </p>
     *
     * @return Liste des musées sous protection
     */
    public List<Musee> getListMuseesProtections() {
        return listMuseesProtections;
    }

    /**
     * Getter de la liste des musées qui correspondent à la sélection.
     * <p>
     * Retourne la liste des musées qui correspondent à la sélection.
     * </p>
     *
     * @return Liste des musées de la sélection
     */
    public List<Musee> getMuseesSelectionnes() {
        return museesSelectionnes;
    }

    // ###########################################################################################################//
    // Méthode de filtrage par critère sélectionner //
    // ###########################################################################################################//

    /**
     * Setter Objet Description qui recupere les données demandée par l'utilisateur
     * 
     * @param p Le PanelDescription Selectionné
     */
    public void setPanelDescription(PanelDescription panelDesc) {
        donneesSelectionnees = panelDesc;
    }

    public PanelDescription getDonnesSelectionner() {
        return donneesSelectionnees;
    }

    /**
     * Filtre les musées selon les critères de sélection définis par l'utilisateur.
     * <p>
     * Cette méthode parcourt la liste complète des musées et retient uniquement
     * ceux qui correspondent aux régions, départements, domaines thématiques
     * sélectionnés, ainsi qu'au critère de protection du musée.
     * </p>
     * 
     * <p>
     * Les critères sont récupérés depuis les composants graphiques
     * {@code PanelDescription} et {@code PanelRecherche}. Si aucun département ni
     * région n'est sélectionné mais que des domaines le sont, la recherche
     * s'effectue uniquement sur les domaines.
     * </p>
     *
     * <p>
     * Le résultat est stocké dans l'attribut {@code museesSelectionnes}.
     * </p>
     *
     * @see PanelDescription#getDepartementsSelectionnees()
     * @see PanelDescription#getDomainesSelectionnees()
     * @see PanelDescription#getRegionsSelectionnees()
     * @see PanelRecherche#getProtectionMusee()
     */
    public void museesCorrespondants() {
        // Importe les données sélectionnées.
        List<String> departementsSelec = PanelDescription.getDepartementsSelectionnees();
        List<String> themesSelec = PanelDescription.getDomainesSelectionnees();
        List<String> regionsSelec = PanelDescription.getRegionsSelectionnees();
        List<String> villesSelec = PanelDescription.getVillesSelectionnees();
        List<String> nomsSelec = PanelDescription.getNomsSelectionnees();
        boolean rechercheMuseeProteges = PanelRecherche.getProtectionMusee().isActive();

        // Filtre les musées qui correspondent aux critères de sélection, soit par
        // région, soit par département, soit par thème.
        // Si la liste des thèmes est vide, on ne filtre pas par thème.
        museesSelectionnes = listMusees.stream()
                .filter(x -> (regionsSelec.contains(x.getRegion()) || departementsSelec.contains(x.getDepartement())
                        || villesSelec.contains(x.getVille()) || nomsSelec.contains(x.getNomOfficiel())
                        || (departementsSelec.isEmpty() && regionsSelec.isEmpty() && villesSelec.isEmpty()
                                && nomsSelec.isEmpty() && !themesSelec.isEmpty()))
                        && x.getDomainesThematiques().containsAll(themesSelec)
                        && (!x.isProtected() || x.isProtected() && rechercheMuseeProteges))
                .toList();
    }

    // ###########################################################################################################//
    // Méthode de restauration des listes lors d'un reset de selection de
    // l'utilisateur //
    // ###########################################################################################################//

    /**
     * Restauration de la liste des domaines thématiques sélectionnés.
     * <p>
     * Cette méthode restaure les listes des domaines thématiques en utilisant les
     * données sélectionnées par l'utilisateur dans le {@code PanelDescription}.
     * </p>
     */
    public void restaurationListDomainesThematique() {
        // Récupération des domaines thématiques sélectionnés
        List<String> domainesThematiqueSelectionnes = PanelDescription.getDomainesSelectionnees();
        // Récupération des domaines thématiques déjà présents
        domaineThematique = Stream.concat(domaineThematique.stream(), domainesThematiqueSelectionnes.stream())
                .collect(Collectors.toSet());
    }

    /**
     * Restauration de la liste des départements sélectionnés.
     * <p>
     * Cette méthode restaure la liste des départements en utilisant les données
     * sélectionnées par l'utilisateur dans le {@code PanelDescription}.
     * </p>
     */
    public void restaurationListDepartements() {
        // Récupération des départements sélectionnés
        List<String> departementsSelectionnes = PanelDescription.getDepartementsSelectionnees();
        // Récupération des départements déjà présents
        departements = Stream.concat(departements.stream(), departementsSelectionnes.stream())
                .collect(Collectors.toSet());
    }

    /**
     * Restauration de la liste des régions sélectionnées.
     * <p>
     * Cette méthode restaure la liste des régions en utilisant les données
     * sélectionnées par l'utilisateur dans le {@code PanelDescription}.
     * </p>
     */
    public void restaurationListRegions() {
        // Récupération des régions sélectionnées
        List<String> regionsSelectionnes = PanelDescription.getRegionsSelectionnees();
        // Récupération des régions déjà présentes
        this.regions = Stream.concat(regions.stream(), regionsSelectionnes.stream())
                .collect(Collectors.toSet());
    }

    /**
     * Restauration de la liste des villes sélectionnés.
     * <p>
     * Cette méthode restaure la liste des villes en utilisant les données
     * sélectionnées par l'utilisateur dans le {@code PanelDescription}.
     * </p>
     */
    public void restaurationListVilles() {
        // Récupération des villes sélectionnées
        List<String> villesSelectionnes = PanelDescription.getVillesSelectionnees();
        // Récupération des villes déjà présentes
        villes = Stream.concat(villes.stream(), villesSelectionnes.stream())
                .collect(Collectors.toSet());
    }

    /**
     * Restauration de la liste des noms sélectionnés.
     * <p>
     * Cette méthode restaure la liste des noms en utilisant les données
     * sélectionnées par l'utilisateur dans le {@code PanelDescription}.
     * </p>
     */
    public void restaurationListnoms() {
        // Récupération des noms sélectionnés
        List<String> nomsSelectionnes = PanelDescription.getNomsSelectionnees();
        // Récupération des noms déjà présents
        this.noms = Stream.concat(noms.stream(), nomsSelectionnes.stream())
                .collect(Collectors.toSet());
    }

    /**
     * Restauration des données à partir de deux listes.
     * <p>
     * Cette méthode combine les données de deux listes en une seule.
     * </p>
     *
     * @param donneesA {@code List<String>} première liste de données
     * @param donneesB {@code List<String>} deuxième liste de données
     * @return {@code List<String>} liste combinée des deux listes d'entrée
     */
    public static List<String> restaurationDonnees(List<String> donneesA, List<String> donneesB) {
        // Vérifie si les listes d'entrée ne sont pas nulles
        if (donneesA == null || donneesB == null) {
            throw new ErreurCritique(
                    "Veuillez vérifier que les listes d'entrée ne sont pas nulles.",
                    Traitements.class,
                    new IllegalArgumentException("Les listes d'entrée ne peuvent pas être nulles."));
        }
        List<String> donnees = new ArrayList<>();
        // fusionne les deux listes en une seule
        // en utilisant Stream.concat pour éviter les doublons
        donnees = Stream.concat(donneesA.stream(), donneesB.stream())
                .collect(Collectors.toList());

        return donnees;
    }

    // ###########################################################################################################//
    // Méthode de verifications d'éléments //
    // ###########################################################################################################//

    /**
     * Vérifie l'accessibilité d'un site web à partir de son URL.
     * <p>
     * Envoie une requête HTTP GET à l'URL spécifiée et retourne {@code true}
     * si le site répond avec un code de statut HTTP 200 (OK).
     * </p>
     *
     * @param url {@code String} une chaîne de caractères représentant l'URL du site
     *            à tester
     * @return {@code true} si le site est accessible (code HTTP 200), {@code false}
     *         en cas d'erreur d'entrée/sortie
     *
     * @throws IllegalArgumentException si l'URL fournie est invalide.
     * @throws SecurityException        si l'accès à l'URL est restreint par la
     *                                  sécurité de l'environnement d'exécution.
     * @throws InterruptedException     si le thread est interrompu pendant la
     *                                  requête HTTP.
     * @throws RuntimeException         en cas d'erreur inattendue lors de l'envoi
     *                                  de la requête.
     *
     * @see java.net.http.HttpClient pour la création de clients HTTP
     * @see java.net.http.HttpRequest pour la création de requêtes HTTP
     * @see java.net.http.HttpResponse pour la gestion des réponses HTTP
     */
    public static boolean checkWebSite(String url) {
        if ("non specifie".equals(url)) {
            return false; // Si l'URL est "non specifie", le site n'est pas accessible
        }

        try {
            // Créer un nouvel objet HttpClient pour effectuer des requêtes
            HttpClient client = HttpClient.newBuilder()
                    .followRedirects(HttpClient.Redirect.ALWAYS) // Suivre les redirections
                    .build(); // Construire le client HTTP

            // Création de la requête sur le site demandé par l'utilisateur
            HttpRequest requete = HttpRequest.newBuilder()
                    .uri(URI.create(url)) // Créer l'URI à partir de l'URL
                    .timeout(Duration.ofSeconds(5)) // Définir le délai d'attente à 5 secondes
                    .header("User-Agent", "Mozilla/5.0") // Définir l'agent utilisateur
                    .GET() // Méthode GET pour récupérer les données
                    .build(); // Construire la requête

            // Essayer d'envoyer la requête
            HttpResponse<String> reponse = client.send(requete, HttpResponse.BodyHandlers.ofString());
            int status = reponse.statusCode(); // Récupérer le statut du site dans la réponse
            return status >= 200 && status < 400 || status == 403; // Vérifier si le statut est 200 ou 403

        } catch (IllegalArgumentException | IOException e) { // Si l'URL est invalide
            return false;

        } catch (SecurityException e) { // Si l'accès à l'URL est refusé
            throw new ErreurCritique(
                    "Vérifiez les permissions ou les restrictions de sécurité.",
                    Traitements.class,
                    new SecurityException("Accès refusé à l'URL : " + url));

        } catch (InterruptedException e) { // Si le thread est interrompu pendant l'attente de la réponse
            Thread.currentThread().interrupt();
            throw new ErreurCritique(
                    "Réessayez l'opération après avoir corrigé l'interruption.",
                    Traitements.class,
                    new InterruptedException("La requête a été interrompue pour l'URL : " + url));

        } catch (Exception e) { // Si une erreur inattendue se produit
            throw new ErreurCritique(
                    "Contactez le support technique pour plus d'informations.",
                    Traitements.class,
                    new Exception("Erreur inattendue lors de la vérification de l'URL : " + url));
        }
    }

    /**
     * Vérifie si une URL est correctement construite avec un protocole HTTP ou
     * HTTPS.
     * <p>
     * Cette méthode analyse la chaîne de caractères fournie et retourne
     * {@code true} si l'URL commence par {@code http://} ou {@code https://}.
     * </p>
     *
     * @param url {@code String} la chaîne représentant l'URL à valider.
     * @return {@code true} si l'URL commence par un protocole valide, {@code false}
     *         sinon.
     *
     * @throws NullPointerException si l'URL fournie est {@code null}.
     */
    public static boolean valideURL(String url) {
        String[] stringSplit = url.split("//"); // séparer l'url
        // Verifier si la première partie de l'url est correcte
        return "https:".equals(stringSplit[0]) || "http:".equals(stringSplit[0]);
    }
}