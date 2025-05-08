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
import java.time.Duration;
import java.util.Set;
import java.util.List;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONException;
import src.fr.univrennes.istic.l2gen.constants.Propriete;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurCritique;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurFatale;
import src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelDescription;
import src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelRecherche;

/**
 * Fournit l'ensemble des traitements appliqués aux données des musées.
 * <p>
 * La classe {@code Traitements} permet de gérer, filtrer et transformer les
 * données
 * des musées à partir de fichiers CSV et JSON. Elle prend en charge :
 * <ul>
 * <li>La récupération et le parsing des fichiers CSV contenant les informations
 * sur les musées</li>
 * <li>Le formatage de chaînes et de coordonnées géographiques</li>
 * <li>La vérification de l’accessibilité des sites web associés aux musées</li>
 * <li>Le filtrage dynamique des musées selon des critères régionaux,
 * départementaux ou thématiques</li>
 * <li>La validation et l’analyse des URLs</li>
 * </ul>
 * 
 * Cette classe est conçue pour une utilisation au sein d’une application de
 * visualisation
 * ou de gestion de musées.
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
     * Liste noms musée
     */
    private List<String> listNomsMusees;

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
        domaineThematique = new HashSet<>(); // Liste des domaines thématiques afficher dans JComboBox
        departements = new HashSet<>(); // Liste des départements afficher dans JComboBox
        regions = new HashSet<>(); // Liste des régions afficher dans JComboBox
        listMusees = new ArrayList<>(); // Liste de tout les musées
        listMuseesProtections = new ArrayList<>(); // Liste des musées protégés
        listNomsMusees = new ArrayList<>(); // Liste des noms officiels de musées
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
     * <li>Exclut les thématiques non valides (ex. : {@code "non Spécifié"}).</li>
     * </ul>
     *
     * @see #convertiseurJsonEnCSV(String)
     * @see #recuperationDonnees()
     */
    public void initialisation() {
        // Convertir le fichier JSON en fichier CSV
        convertiseurJsonEnCSV(Propriete.getCheminFichierCsv()); // Convertir le fichier JSON en fichier CSV
        recuperationDonnees(); // Récupérer les données du fichier CSV

        // Initialise la liste de tout les musées protégés.
        listMuseesProtections = listMusees.stream().filter(x -> x.isProtected()).toList();
        // Supprime les espaces en trop et met la première lettre en majuscule.
        domaineThematique = domaineThematique.stream().map(str -> formatString(str)).collect(Collectors.toSet());
        // Filtre le theme "non Spécifié" de la liste des thématiques.
        domaineThematique = domaineThematique.stream().filter(x -> !x.equals("non Spécifié")).collect(Collectors.toSet());
    }

    // ###########################################################################################################//
    // Conversion du fichier JSON en CSV //
    // ###########################################################################################################//

    /**
     * Convertit un fichier JSON en un fichier CSV si ce dernier n'existe pas déjà.
     * <p>
     * Cette méthode lit le contenu du fichier JSON spécifié dans les propriétés de
     * l'application, le convertit en tableau JSON, puis sauvegarde les données dans
     * un fichier CSV au chemin indiqué. Si le fichier CSV existe déjà, aucune
     * action n’est effectuée.
     * </p>
     * 
     * <p>
     * En cas de contenu JSON invalide ou vide, une {@code ErreurCritique} est
     * levée.
     * </p>
     *
     * @param cheminFichier {@code String} le chemin absolu du fichier CSV à créer.
     * @throws ErreurCritique si le contenu du fichier JSON est null ou invalide.
     *
     * @see #lireFichier(String)
     * @see #getCheminAbsolue(String)
     */
    public void convertiseurJsonEnCSV(String cheminFichier) {
        // Créer un objet File avec le chemin du fichier CSV
        File fichierCSV = new File(cheminFichier);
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
     * Lit et retourne le contenu d'un fichier sous forme de chaîne de caractères.
     * <p>
     * Cette méthode ouvre le fichier spécifié en lecture, lit son contenu ligne par
     * ligne, puis concatène l'ensemble des lignes dans une seule chaîne de
     * caractères.
     * </p>
     *
     * <p>
     * Plusieurs vérifications et exceptions sont prévues en cas de problème,
     * notamment si le chemin est invalide, si le fichier est introuvable ou si une
     * erreur d'entrée/sortie survient.
     * </p>
     *
     * @param cheminFichier {@code String} le chemin relatif ou absolu du fichier à
     *                      lire (non nul, non vide).
     * @return {@code String} une chaîne contenant le contenu complet du fichier.
     *
     * @throws IllegalArgumentException si le chemin est null ou vide.
     * @throws FileNotFoundException    si le fichier spécifié est
     *                                  introuvable.
     * @throws IOException              si une erreur d'entrée/sortie survient
     *                                  pendant la lecture.
     * @throws Exception                pour toute autre erreur inattendue lors de
     *                                  la lecture.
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
     * Retourne le chemin absolu canonique d'un fichier à partir d'un chemin donné.
     * <p>
     * Cette méthode vérifie la validité du chemin fourni, s'assure que le fichier
     * existe, et retourne son chemin absolu sans liens symboliques (comme {@code .}
     * ou {@code ..}).
     * </p>
     *
     * @param cheminFichier {@code String} le chemin relatif ou absolu du fichier
     *                      (non nul, non vide)
     * @return {@code String} le chemin absolu et canonique du fichier.
     *
     * @throws IllegalArgumentException si le chemin est nul ou vide.
     * @throws FileNotFoundException    si le fichier spécifié n'existe pas.
     * @throws IOException              si une erreur d'entrée/sortie survient lors
     *                                  de la résolution du chemin.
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
     * Enregistre les données fournies dans un fichier CSV au format défini.
     * <p>
     * Chaque élément du tableau JSON représente un musée et est converti en une
     * ligne du fichier CSV, selon un format prédéfini.
     * </p>
     *
     * @param tableauJson   {@code JSONArray} le tableau JSON contenant les objets à
     *                      enregistrer.
     * @param cheminFichier {@code String} le chemin du fichier CSV dans lequel
     *                      écrire les données.
     *
     * @throws IllegalArgumentException si le tableau JSON ou le chemin du fichier
     *                                  est null ou vide.
     * @throws JSONException            si le format du tableau JSON est invalide
     * @throws IOException              si une erreur d'entrée/sortie survient lors
     *                                  de l'écriture du fichier.
     * @throws Exception                pour toute autre erreur inattendue.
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

                // Récupérer les données du musée
                String nomOfficiel = musee.optString("nom_officiel", "non Spécifié").replace("N/A", "non Spécifié");
                nomOfficiel = nomOfficiel.split(";")[0]; // prends le premier nom d'un musée si il en a plusieurs.

                String region = musee.optString("region", "non Spécifié").replace("N/A", "non Spécifié");

                String departement = musee.optString("departement", "non Spécifié").replace("N/A", "non Spécifié");

                String domaineThematique = getDomaineThematique(musee).replace("N/A", "non Spécifié");

                String ville = musee.optString("ville", "non Spécifié").replace("N/A", "non Spécifié");

                String adresse = musee.optString("adresse", "non Spécifié").replace("N/A", "non Spécifié");
                // remplace les points-virgules par des virgules pour éviter les confusions avec
                // la séparation CSV.
                adresse = adresse.replace(";", ",");

                String anneeCreation = musee.optString("annee_creation", "non Spécifié").replace("N/A", "non Spécifié");
                // Convertit les dates non conformes en "non Spécifié".
                try {
                    Integer.valueOf(anneeCreation);
                } catch (NumberFormatException nfe) {
                    anneeCreation = "non Spécifié";
                }

                String categorie = musee.optString("categorie", "non Spécifié").replace("N/A", "non Spécifié");
                categorie = categorie.replace(";", ",");

                String histoire = musee.optString("histoire", "non Spécifié").replace("N/A", "non Spécifié");
                histoire = histoire.replace(";", ",");

                String themes = musee.optString("themes", "non Spécifié").replace("N/A", "non Spécifié");
                themes = themes.replace(";", ","); // plusieurs thèmes sont séparés par des points virgules.

                String protectionBatiment = musee.optString("protection_batiment", "non Spécifié").replace("N/A", "non Spécifié");
                protectionBatiment = protectionBatiment.replace(";", ",");

                String url = musee.optString("url", "non Spécifié").replace("N/A", "non Spécifié");

                String coordonnes = musee.optString("coordonnees", "non Spécifié").replace("N/A", "non Spécifié");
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
        } catch (IllegalArgumentException e) {
            throw new ErreurCritique(
                    "Veuillez vérifier que le tableau JSON est correct " + cheminFichier,
                    Traitements.class,
                    new IllegalArgumentException(
                            "Le tableau JSON ou le chemin du fichier ne peuvent pas être null ou vides."));

        } catch (JSONException e) {
            throw new ErreurCritique(
                    "Veuillez vérifier que le fichier CSV est correct " + cheminFichier,
                    Traitements.class,
                    new JSONException("Erreur lors de la lecture du tableau JSON."));

        } catch (IOException e) {
            throw new ErreurCritique(
                    "Veuillez vérifier que le chemin du fichier est correct " + cheminFichier,
                    Traitements.class,
                    new IOException("Erreur lors de l'écriture du fichier CSV."));

        } catch (Exception e) {
            throw new ErreurCritique(
                    "Veuillez vérifier que le fichier CSV est correct ",
                    Traitements.class,
                    new Exception("Erreur inattendue lors de la lecture du fichier CSV."));
        }
    }

    /**
     * Valide les paramètres nécessaires à la sauvegarde d'un fichier CSV.
     * <p>
     * Vérifie que le tableau JSON contenant les données et le chemin du fichier
     * cible ne sont ni {@code null} ni vides.
     * </p>
     *
     * @param tableauJson   {@code JSONArray} le tableau JSON contenant les données
     *                      à exporter.
     * @param cheminFichier {@code String} le chemin du fichier CSV de destination.
     *
     * @throws IllegalArgumentException si l'un des paramètres est {@code null} ou
     *                                  vide.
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

    /**
     * Extrait et formate le domaine thématique d'un musée à partir d'un objet JSON.
     * <p>
     * Si le champ {@code "domaine_thematique"} est présent et contient un tableau,
     * ses éléments sont concaténés en une chaîne, séparés par des virgules. Si ce
     * champ est absent ou vide, la valeur {@code "non Spécifié"} est retournée.
     * </p>
     *
     * @param musee {@code JSONArray} l'objet JSON représentant un musée.
     * @return une chaîne représentant le ou les domaines thématiques, ou
     *         {@code "non Spécifié"} si absent.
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
            return "non Spécifié"; // Si le domaine thématique est null, retourner "non Spécifié"
        }
    }

    /**
     * Formate une chaîne représentant des coordonnées géographiques en les
     * réorganisant pour que la latitude apparaisse avant la longitude, séparées par
     * une virgule.
     * <p>
     * La méthode suppose que les coordonnées sont fournies sous forme de chaîne de
     * caractères au format {@code "longitude:xx,latitude:yy"} et les convertit dans
     * un format standard {@code "latitude,longitude"}.
     * </p>
     *
     * @param coords {@code String} une chaîne de caractères représentant les
     *               coordonnées sous le format {@code "longitude:xx,latitude:yy"}
     * @return {@code String} une chaîne de caractères contenant les coordonnées
     *         sous le format {@code "latitude,longitude"}.
     * @throws ArrayIndexOutOfBoundsException si la chaîne {@code coords} n'est pas
     *                                        correctement formatée.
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
     * Récupère les données à partir d'un fichier CSV et les utilise pour remplir
     * des listes de musées, ainsi que des listes distinctes pour les thèmes,
     * départements et régions.
     * <p>
     * Cette méthode lit le fichier CSV spécifié par le chemin défini dans les
     * propriétés, et en extrait les informations des musées pour les organiser dans
     * des objets {@link Musee}. Elle gère également les thématiques, départements,
     * et régions associées aux musées.
     * </p>
     * <p>
     * Le fichier CSV doit avoir une structure valide, avec au moins 11 colonnes
     * pour chaque ligne, et les données doivent respecter le format spécifié
     * (chaînes de caractères séparées par des points-virgules).
     * </p>
     *
     * @throws IllegalArgumentException {@code "Le fichier CSV est introuvable."} si
     *                                  le fichier n'existe pas ou si une ligne dans
     *                                  le fichier est mal formée ou incomplète.
     * @throws IOException              {@code "Erreur lors de la lecture du fichier CSV."}
     *                                  si une erreur survient lors de la lecture du
     *                                  fichier (problèmes d'encodage, accès, etc.).
     * @throws Exception                {@code "Erreur inattendue lors de la lecture du fichier."}
     *                                  si une erreur imprévu se produit pendant le
     *                                  processus de lecture du fichier CSV.
     *
     * @see #getCheminAbsolue(String) Récupère le chemin absolu du fichier CSV.
     * @see Musee L'objet représentant un musée avec ses informations.
     * @see #formatString(String) Fonction utilisée pour formater les chaînes
     *      extraites du fichier CSV.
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
                if (!(elements[10].trim().equals("non Spécifié"))) {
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

                listNomsMusees.add(formatString(elements[0])); // Ajouter le nom du musée à la liste
                regions.add(formatString(elements[1])); // Ajouter la région à la liste
                departements.add(formatString(elements[2])); // Ajouter le département à la liste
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
     * Formate une chaîne de caractères en retirant les espaces superflus
     * en début et fin de chaîne, et en mettant en majuscule la première lettre.
     * <p>
     * Cette méthode est utile pour standardiser l'affichage de noms ou de libellés
     * en assurant une casse cohérente.
     * </p>
     *
     * @param mot {@code String} La chaîne de caractères à formater. Ne doit pas
     *            être {@code null} ni vide.
     * @return Une nouvelle chaîne avec la première lettre en majuscule
     *         et les espaces en début et fin supprimés.
     * @throws StringIndexOutOfBoundsException si la chaîne est vide après
     *                                         suppression des espaces.
     */
    private String formatString(String mot) {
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
        boolean rechercheMuseeProteges = PanelRecherche.getProtectionMusee().isActive();

        // Filtre les musées qui correspondent aux critères de sélection, soit par
        // région, soit par département, soit par thème.
        // Si la liste des thèmes est vide, on ne filtre pas par thème.
        museesSelectionnes = listMusees.stream()
                .filter(x -> (regionsSelec.contains(x.getRegion()) || departementsSelec.contains(x.getDepartement())
                        || (regionsSelec.isEmpty() && departementsSelec.isEmpty() && !themesSelec.isEmpty()))
                        && x.getDomainesThematiques().containsAll(themesSelec)
                        && (!x.isProtected() || x.isProtected() && rechercheMuseeProteges))
                .toList();
    }

    // ###########################################################################################################//
    // Méthode de restauration des listes lors d'un reset de selection de l'utilisateur //
    // ###########################################################################################################//

    public void restaurationListDomainesThematique(){
        List<String> domainesThematiqueSelectionnes = PanelDescription.getDomainesSelectionnees();

        domaineThematique = Stream.concat(domaineThematique.stream(), domainesThematiqueSelectionnes.stream())
                                  .collect(Collectors.toSet());
    }

    public void restaurationListDepartements(){
        List<String> departementsSelectionnes = PanelDescription.getDepartementsSelectionnees();

        departements = Stream.concat(departements.stream(),departementsSelectionnes.stream())
                             .collect(Collectors.toSet());
    }

    public void restaurationListRegions(){
        List<String> regionsSelectionnes = PanelDescription.getRegionsSelectionnees();

        this.regions = Stream.concat(regions.stream(), regionsSelectionnes.stream())
                             .collect(Collectors.toSet());
    }

    public static List<String> restaurationDonnees(List<String> donneesA, List<String> donneesB){
        List<String> donnees = new ArrayList<>();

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
        try {
            // Créer un nouvel objet HttpClient pour effectuer des requêtes
            HttpClient client = HttpClient.newHttpClient();

            // Création de la requête sur le site demandé par l'utilisateur
            HttpRequest requete = HttpRequest.newBuilder()
                    .uri(URI.create(url)) // Créer l'URI à partir de l'URL
                    .timeout(Duration.ofSeconds(2)) // Définir le délai d'attente à 2 secondes
                    .GET() // Méthode GET pour récupérer les données
                    .build(); // Construire la requête

            // Essayer d'envoyer la requête
            HttpResponse<String> reponse = client.send(requete, HttpResponse.BodyHandlers.ofString());
            int status = reponse.statusCode(); // Récupérer le statut du site dans la réponse
            return status == 200; // Si le code de statut du site est 200, alors il est accessible

        } catch (IllegalArgumentException e) { // Si l'URL est invalide
            throw new ErreurCritique(
                    "Veuillez vérifier la syntaxe de l'URL.",
                    Traitements.class,
                    new IllegalArgumentException("L'URL fournie est invalide : " + url));

        } catch (SecurityException e) { // Si l'accès à l'URL est refusé
            throw new ErreurCritique(
                    "Vérifiez les permissions ou les restrictions de sécurité.",
                    Traitements.class,
                    new SecurityException("Accès refusé à l'URL : " + url));

        } catch (IOException e) {
            return false; // Si une erreur d'entrée/sortie se produit, le site n'est pas accessible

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