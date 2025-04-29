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
import java.util.stream.Collectors;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONException;
import src.fr.univrennes.istic.l2gen.constants.Propriete;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurCritique;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurFatale;
import src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelDescription;
import src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelRecherche;

/**
 * Classe {@code Traitements}.
 * <p>
 * Cette classe permet de traiter les données des musées en convertissant un
 * fichier JSON en fichier CSV, en récupérant les données et en effectuant
 * divers traitements sur celles-ci.
 * </p>
 * 
 * @author Groupe A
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
     * Constructeur de l'objet {@code Traitements}.
     * <p>
     * Initialise les listes des thèmes, départements, régions et protections.
     * </p>
     */
    public Traitements() {
        domaineThematique = new HashSet<>();
        departements = new HashSet<>();
        regions = new HashSet<>();
        listMusees = new ArrayList<>();
        listMuseesProtections = new ArrayList<>();
        listNomsMusees = new ArrayList<>();
        museesSelectionnes = new ArrayList<>();
    }

    /**
     * Méthode d'initialisation des traitements.
     * <p>
     * Convertit le fichier JSON en fichier CSV, récupère les données, supprime les
     * multiples thématiques, élimine les doublons et harmonise les caractères.
     * </p>
     * 
     * @see #convertiseurJSONenCSV()
     * @see #recuperationDonnees()
     */
    public void initialisation() {
        // Convertir le fichier JSON en fichier CSV
        convertiseurJSONenCSV(Propriete.getCheminFichierCsv()); // Convertir le fichier JSON en fichier CSV
        recuperationDonnees(); // Récupérer les données du fichier CSV

        // Initialise la liste de tout les musées protégés.
        listMuseesProtections = listMusees.stream().filter(x -> x.isProtected()).toList();

        // Supprime les espaces en trop et met la première lettre en majuscule.
        domaineThematique = domaineThematique.stream().map(str -> formatString(str)).collect(Collectors.toSet());

        // Filtre le theme "N/A" de la liste des thématiques.
        domaineThematique = domaineThematique.stream().filter(x -> !x.equals("N/A")).collect(Collectors.toSet());
    }

    // ###########################################################################################################//
    // Conversion du fichier JSON en CSV //
    // ###########################################################################################################//

    /**
     * Convertit le fichier JSON en fichier CSV.
     * <p>
     * Lit le contenu du fichier JSON, le convertit en tableau JSON et enregistre
     * les données dans un fichier CSV.
     * </p>
     * 
     * @see #lireFichier(String)
     * @see #getCheminAbsolue(String)
     */
    public void convertiseurJSONenCSV(String cheminFichier) {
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
     * Lit le contenu d'un fichier.
     * <p>
     * Ouvre le fichier en lecture et retourne son contenu sous forme de chaîne de
     * caractères.
     * </p>
     *
     * @param cheminFichier Chemin du fichier JSON
     * @return Contenu du fichier sous forme de chaîne de caractères
     * @throws IllegalArgumentException {@exception} Le chemin du
     *                                  fichier ne peut pas être null ou vide
     * @throws FileNotFoundException    {@exception} Fichier introuvable
     * @throws IOException              {@exception} Erreur lors de la lecture du
     *                                  fichier JSON
     * @throws Exception                {@exception} Une erreur inattendue est
     *                                  survenue lors de la lecture du fichier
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
        return contenu.toString();
    }

    /**
     * Getters du chemin absolu du fichier.
     * <p>
     * Retourne le chemin absolu du fichier en utilisant le chemin canonique.
     * </p>
     *
     * @param cheminFichier Chemin du fichier
     * @return Chemin absolu du fichier
     * @throws IOException              {@exception} Erreur dans le chemin absolu
     *                                  du fichier
     * @throws FileNotFoundException    {@exception} Fichier introuvable
     * @throws IllegalArgumentException {@exception} Le chemin du
     *                                  fichier ne peut pas être null ou vide
     * @throws Exception                {@exception} Une erreur inattendue est
     *                                  survenue lors de la lecture du fichier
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
     * Enregistre les données dans un fichier CSV.
     * <p>
     * Ouvre le fichier et écrit les données du tableau JSON dans le fichier CSV.
     * </p>
     *
     * @param tableauJson   {@JSONArray} Tableau JSON contenant les données
     * @param cheminFichier {@String} Chemin du fichier CSV
     * @throws IllegalArgumentException {@IllegalArgumentException} Le tableau JSON
     *                                  ou le chemin du fichier ne peuvent pas être
     *                                  null ou vides.
     * @throws JSONException            {@JSONException} Erreur lors de la lecture
     *                                  du tableau JSON.
     * @throws IOException              {@IOException} Erreur lors de l'écriture du
     *                                  fichier CSV.
     * @throws Exception                {@Exception} Une erreur inattendue est
     *                                  survenue lors de la lecture du fichier.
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
                JSONObject musee = tableauJson.getJSONObject(i);
                if (musee == null) {
                    throw new ErreurCritique("Veuillez vérifier que le tableau JSON est correct ",
                            Traitements.class,
                            new JSONException("Un des objets JSON est null."));
                }

                // Récupérer les données du musée
                String nomOfficiel = musee.optString("nom_officiel", "N/A");
                nomOfficiel = nomOfficiel.split(";")[0]; // prends le premier nom d'un musée si il en a plusieurs.

                String region = musee.optString("region", "N/A");

                String departement = musee.optString("departement", "N/A");

                String domaineThematique = getDomaineThematique(musee);

                String ville = musee.optString("ville", "N/A");

                String adresse = musee.optString("adresse", "N/A");
                adresse = adresse.replace(";", ",");

                String anneeCreation = musee.optString("annee_creation", "N/A");
                // Convertit les dates non conformes en "N/A".
                try {
                    Integer.valueOf(anneeCreation);
                } catch (NumberFormatException nfe) {
                    anneeCreation = "N/A";
                }

                String categorie = musee.optString("categorie", "N/A");
                categorie = categorie.replace(";", ",");

                String histoire = musee.optString("histoire", "N/A");
                histoire = histoire.replace(";", ",");

                String themes = musee.optString("themes", "N/A");
                themes = themes.replace(";", ","); // plusieurs thèmes sont séparés par des points virgules.

                String protectionBatiment = musee.optString("protection_batiment", "N/A");
                protectionBatiment = protectionBatiment.replace(";", ",");

                String url = musee.optString("url", "N/A");

                String coordonnes = musee.optString("coordonnees", "N/A");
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
     * Valide les entrées de la méthode {@code sauvegardeCsv}.
     * <p>
     * Vérifie si le tableau JSON et le chemin du fichier ne sont pas null ou vides.
     * </p>
     *
     * @param tableauJson   {@JSONArray} Tableau JSON contenant les données
     * @param cheminFichier {@String} Chemin du fichier CSV
     * @throws IllegalArgumentException {@IllegalArgumentException} Le tableau JSON
     *                                  ou le chemin du fichier ne peuvent pas être
     *                                  null ou vides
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
     * Récupère le domaine thématique d'un musée.
     * <p>
     * Récupère le domaine thématique d'un musée sous forme de chaîne de caractères.
     * </p>
     *
     * @param musee {@JSONObject} Objet JSON contenant les données d'un musée
     * @return {@String} Domaine thématique du musée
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
            return String.join(",", listeDomaines);
        } else {
            return "N/A";
        }
    }

    private static String formatCoords(String coords) {
        String[] c = coords.split(",");
        String longitude = c[0].split(":")[1];
        String latitude = c[1].split(":")[1].replace("}", "");

        return latitude + "," + longitude;
    }

    // ###########################################################################################################//
    // Méthodes de traitement des données pour l'interface graphique //
    // ###########################################################################################################//

    /**
     * Récupère les données du fichier CSV pour les afficher sur l'application.
     * <p>
     * Lit le fichier CSV et remplit les listes de thèmes, départements et régions.
     * </p>
     * 
     * @throws IllegalArgumentException {@exception} Le fichier CSV
     *                                  est introuvable.
     * @throws IOException              {@exception} Erreur lors de la lecture du
     *                                  fichier CSV.
     * @throws Exception                {@exception} Une erreur inattendue est
     *                                  survenue lors de la lecture du fichier.
     * 
     * @see #getCheminAbsolue(String)
     */
    public void recuperationDonnees() {
        File fichier = new File(Propriete.getCheminFichierCsv());

        // Vérifier si le fichier CSV existe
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
            if (headerLine == null || headerLine.isBlank()) {
                throw new ErreurCritique(
                        "Veuillez vérifier que le fichier CSV est correct, notamment la première ligne.",
                        Traitements.class,
                        new IllegalArgumentException("Le fichier CSV est vide ou mal formé."));
            }

            while ((ligne = reader.readLine()) != null) { // Lire le fichier si la ligne n'est pas vide

                Musee musee = new Musee();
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
                if (!(elements[10].trim().equals("N/A"))) {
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
     * Formate un String pour mettre la première lettre en
     * majuscule et retirer les espaces avant et après.
     * 
     * @param mot de type {@code String}
     * @return Le String formaté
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
    public void setPanelDescription(PanelDescription p) {
        donneesSelectionnees = p;
    }

    public PanelDescription getDonnesSelectionner() {
        return donneesSelectionnees;
    }

    /**
     * Filtrer les musées correspondant aux critères de sélection.
     * <p>
     * Parcourt les musées et vérifie s'ils correspondent aux critères de sélection
     * définis par l'utilisateur.
     * </p>
     */
    public void museesCorrespondants() {
        // Importe les données sélectionnées.
        List<String> departementsSelec = PanelDescription.getDepartementsSelectionnees();
        List<String> themesSelec = PanelDescription.getDomainesSelectionnees();
        List<String> regionsSelec = PanelDescription.getRegionsSelectionnees();

        boolean rechercheMuseeProteges = PanelRecherche.getProtectionMusee().isActive();

        // Filtre les musées qui correspondent aux critères de sélection.
        museesSelectionnes = listMusees.stream()
                .filter(x -> (regionsSelec.contains(x.getRegion()) || departementsSelec.contains(x.getDepartement())
                        || (regionsSelec.isEmpty() && departementsSelec.isEmpty() && !themesSelec.isEmpty()))
                        && x.getDomainesThematiques().containsAll(themesSelec)
                        && (!x.isProtected() || x.isProtected() && rechercheMuseeProteges))
                .toList();
    }

    // ###########################################################################################################//
    // Méthode de verifications d'éléments //
    // ###########################################################################################################//

    /**
     * Verification si le site web est accessible.
     * 
     * @param s {@code String} représentant l'url du site web.
     * @return {@code boolean} Vrai si le site web est accessible, sinon faux.
     */
    public static boolean checkWebSite(String s) {
        try {
            // Créer un nouvel objet HttpClient pour effectuer des requêtes
            HttpClient client = HttpClient.newHttpClient();

            // Création de la requête sur le site demandé par l'utilisateur
            HttpRequest requete = HttpRequest.newBuilder()
                .uri(URI.create(s))
                .timeout(Duration.ofSeconds(2))
                .GET()
                .build();

            // Essayer d'envoyer la requête
            HttpResponse<String> reponse = client.send(requete, HttpResponse.BodyHandlers.ofString());
            int status = reponse.statusCode(); // Récupérer le statut du site dans la réponse
            return status == 200; // Si le code de statut du site est 200, alors il est accessible

        } catch (IllegalArgumentException e) {
            throw new ErreurCritique(
                "Veuillez vérifier la syntaxe de l'URL.",
                Traitements.class,
                new IllegalArgumentException("L'URL fournie est invalide : " + s));

        } catch (SecurityException e) {
            throw new ErreurCritique(
                "Vérifiez les permissions ou les restrictions de sécurité.",
                Traitements.class,
                new SecurityException("Accès refusé à l'URL : " + s));

        } catch (IOException e) {
            return false;
            // throw new ErreurCritique(
            //     "Vérifiez votre connexion réseau ou l'accessibilité du site.",
            //     Traitements.class,
            //     new IOException("Erreur lors de l'envoi de la requête HTTP à l'URL"));

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new ErreurCritique(
                "Réessayez l'opération après avoir corrigé l'interruption.",
                Traitements.class,
                new InterruptedException("La requête a été interrompue pour l'URL : " + s));

        } catch (Exception e) {
            throw new ErreurCritique(
                "Contactez le support technique pour plus d'informations.",
                Traitements.class,
                new Exception("Erreur inattendue lors de la vérification de l'URL : " + s));
        }
    }

    /**
     * Verifier si la construction de l'URL est correcte
     * 
     * @param s {@code String} correspondant a l'url a analyser
     * @return {@code boolean} vrai si l'url est bien construit, sinon faux
     */
    public static boolean valideURL(String s) {
        String[] stringSplit = s.split("//"); // séparer l'url
        // Verifier si la première partie de l'url est correcte
        return "https:".equals(stringSplit[0]) || "http:".equals(stringSplit[0]);
    }
}