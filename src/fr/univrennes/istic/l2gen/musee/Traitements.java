package src.fr.univrennes.istic.l2gen.musee;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import src.fr.univrennes.istic.l2gen.ressource.PanelDescription;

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
    private List<String> listTheme;

    /**
     * Liste des départements des musées.
     */
    private List<String> listDepartements;

    /**
     * Liste des régions des musées.
     */
    private List<String> listRegions;

    /**
     * Liste des musées sous protection car historiques.
     */
    private List<String> listProtections;

    /**
     * Liste de boolean de musées protégers
     */
    private List<Boolean> isProtected;

    /**
     * Liste noms musée
     */
    private List<String> nomsMusee;

    /**
     * Objet description, pour recuperer les éléments selectionnés par l'utilisateur
     */
    private PanelDescription donneesSelectionnees;

    /**
     * Création d'une map pour lier les noms des musées avec leurs caractéristiques
     */
    private HashMap<String, List<List<String>>> mapMusee;

    /**
     * Liste des noms de musées qui correspondent aux critères de selection
     */
    private List<String> museesSelectionnes;

    /**
     * Constructeur de l'objet {@code Traitements}.
     * <p>
     * Initialise les listes des thèmes, départements, régions et protections.
     * </p>
     */
    public Traitements() {
        listTheme = new ArrayList<>();
        listDepartements = new ArrayList<>();
        listRegions = new ArrayList<>();
        listProtections = new ArrayList<>();
        isProtected = new ArrayList<>();
        nomsMusee = new ArrayList<>();
        mapMusee = new HashMap<>();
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
     * @see #supprimerMultiplesThematiques()
     * @see #suppressionDoublons(List)
     * @see #harmonisationDesCaracteres(List)
     */
    public void initialisation() {
        // Convertir le fichier JSON en fichier CSV
        convertiseurJSONenCSV(); // Convertir le fichier JSON en fichier CSV
        recuperationDonnees(); // Récupérer les données du fichier CSV


        listTheme = supprimerMultiplesThematiques(listTheme); // Supprimer les multiples thématiques et les ajoutent
                                                              // individuellements
        // Enlever les espaces et mettre la première lettre en majuscule
        listTheme = harmonisationDesCaracteres(listTheme);
        // Supprimer les doublons dans les listes
        listTheme = suppressionDoublons(listTheme);
        listDepartements = suppressionDoublons(listDepartements);
        listRegions = suppressionDoublons(listRegions);

        listTheme = suppressionCaracSpe(listTheme); 

        

        // Trier les listes par ordre alphabétique 
        listTheme = triFusionListe(listTheme);
        listDepartements = triFusionListe(listDepartements);
        listRegions = triFusionListe(listRegions);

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
     * @see #sauvegardeCsv(JSONArray, String)
     * @see #getCheminAbsolue(String)
     */
    public void convertiseurJSONenCSV() {
        // Créer un objet File avec le chemin du fichier CSV
        File fichierCSV = new File(Propriete.getCheminFichierCsv());
        if (!fichierCSV.exists()) { // Vérifie si le fichier CSV n'existe pas
            String contenuJSON = lireFichier(Propriete.getCheminFichierJson()); // Lire le contenu du fichier JSON
            if (contenuJSON == null) { // Si le contenu du fichier JSON est null
                return; // Arrêter la méthode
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
     * @param cheminFichier {@String} Chemin du fichier JSON
     * @return {@String} Contenu du fichier sous forme de chaîne de caractères
     * @throws IllegalArgumentException {@IllegalArgumentException} Le chemin du
     *                                  fichier ne peut pas être null ou vide
     * @throws FileNotFoundException    {@FileNotFoundException} Fichier introuvable
     * @throws IOException              {@IOException} Erreur lors de la lecture du
     *                                  fichier JSON
     * @throws Exception                {@Exception} Une erreur inattendue est
     *                                  survenue lors de la lecture du fichier
     * 
     * @see #getCheminAbsolue(String)
     */
    public static String lireFichier(String cheminFichier) {
        if (cheminFichier == null || cheminFichier.isBlank()) { // Si le chemin du fichier est null ou vide
            throw new IllegalArgumentException("Le chemin du fichier ne peut pas être null ou vide.");
        }

        StringBuilder contenu = new StringBuilder();
        // Lire le fichier en utilisant le chemin absolu
        try (BufferedReader reader = new BufferedReader(new FileReader(getCheminAbsolue(cheminFichier)))) {
            String ligne;
            while ((ligne = reader.readLine()) != null) { // Lire le fichier ligne par ligne
                contenu.append(ligne); // Ajouter la ligne au contenu
            }

        } catch (IllegalArgumentException e) { // Si le chemin du fichier est null ou vide
            GestionErreur.logException("Le chemin du fichier ne peut pas être null ou vide.", Traitements.class, e);
            return null;

        } catch (FileNotFoundException e) { // Si le fichier est introuvable
            GestionErreur.logException("Fichier introuvable : " + cheminFichier, Traitements.class, e);
            return null;

        } catch (IOException e) { // Si une erreur est survenue lors de la lecture du fichier
            GestionErreur.logException("Erreur lors de la lecture du fichier JSON.", Traitements.class, e);
            return null;

        } catch (Exception e) { // Si une erreur inattendue est survenue lors de la lecture du fichier
            GestionErreur.logException("Une erreur inattendue est survenue lors de la lecture du fichier.",
                    Traitements.class, e);
            return null;

        }
        return contenu.toString();
    }

    /**
     * Getters du chemin absolu du fichier.
     * <p>
     * Retourne le chemin absolu du fichier en utilisant le chemin canonique.
     * </p>
     *
     * @param cheminFichier {@String} Chemin du fichier
     * @return {@String} Chemin absolu du fichier
     * @throws IOException              {@IOException} Erreur dans le chemin absolu
     *                                  du fichier
     * @throws FileNotFoundException    {@FileNotFoundException} Fichier introuvable
     * @throws IllegalArgumentException {@IllegalArgumentException} Le chemin du
     *                                  fichier ne peut pas être null ou vide
     * @throws Exception                {@Exception} Une erreur inattendue est
     *                                  survenue lors de la lecture du fichier
     */
    public static String getCheminAbsolue(String cheminFichier) {
        if (cheminFichier == null || cheminFichier.isBlank()) { // Si le chemin du fichier est null ou vide
            throw new IllegalArgumentException("Le chemin du fichier ne peut pas être null ou vide.");
        }

        try {
            // chemin canonique = chemin absolu sans les liens symboliques (ex: ., ..)
            String cheminCanonical = new File(cheminFichier).getCanonicalPath();
            File cheminFile = new File(cheminCanonical); // Créer un objet File avec le chemin canonique

            if (!cheminFile.exists()) { // Si le fichier n'existe pas
                throw new FileNotFoundException("Le fichier spécifié n'existe pas : " + cheminFichier);
            }

            return cheminFile.getAbsolutePath(); // Récupérer le chemin absolu du fichier

        } catch (FileNotFoundException e) { // Si le fichier est introuvable
            GestionErreur.logException("Fichier introuvable : " + cheminFichier, Traitements.class, e);

        } catch (IllegalArgumentException e) { // Si le chemin du fichier est null ou vide
            GestionErreur.logException("Le chemin du fichier ne peut pas être null ou vide.", Traitements.class, e);

        } catch (IOException e) { // Si une erreur est survenue dans le chemin absolu du fichier
            GestionErreur.logException("Erreur dans le chemin absolu du fichier.", Traitements.class, e);

        } catch (Exception e) { // Si une erreur inattendue est survenue lors de la lecture du fichier
            GestionErreur.logException("Une erreur inattendue est survenue lors de la lecture du fichier.",
                    Traitements.class, e);
        }
        return null;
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
     *                                  ou
     *                                  le chemin du fichier ne peuvent pas être
     *                                  null ou
     *                                  vides
     * @throws JSONException            {@JSONException} Erreur lors de la lecture
     *                                  du tableau JSON
     * @throws IOException              {@IOException} Erreur lors de l'écriture du
     *                                  fichier CSV
     * @throws Exception                {@Exception} Une erreur inattendue est
     *                                  survenue lors de la
     *                                  lecture du fichier
     * 
     * @see #getCheminAbsolue(String)
     * @see #saisiValide(JSONArray, String)
     * @see #getDomaineThematique(JSONObject)
     */
    public static void sauvegardeCsv(JSONArray tableauJson, String cheminFichier) {
        // Vérifier si le tableau JSON et le chemin du fichier ne sont pas null ou vides
        saisiValide(tableauJson, cheminFichier);
        // Écrire les données dans le fichier CSV
        try (BufferedWriter fichierCSV = new BufferedWriter(new FileWriter(Propriete.getCheminFichierCsv()))) {
            // Écrire les en-têtes du fichier CSV
            fichierCSV.write(
                    "domaine_thematique;departement;region;annee_creation;url;protection_batiment;nom_officiel\n");
            // Itérer sur le tableau JSON
            for (int i = 0; i < tableauJson.length(); i++) {
                JSONObject musee = tableauJson.getJSONObject(i);
                if (musee == null) {
                    throw new JSONException("Un des objets JSON est null.");
                }

                // Récupérer les données du musée
                String domaineThematique = getDomaineThematique(musee);
                String departement = musee.optString("departement", "N/A");
                String region = musee.optString("region", "N/A");
                String anneeCreation;
                if (musee.has("annee_creation") && !musee.isNull("annee_creation")) {
                    anneeCreation = musee.get("annee_creation").toString();
                } else {
                    anneeCreation = "N/A";
                }

                String url = musee.optString("url", "N/A");
                String protectionBatiment = musee.optString("protection_batiment", "N/A");
                String museeNom = musee.optString("nom_officiel", "N/A");

                // Écrire les données dans le fichier CSV
                // %s = chaîne de caractères et %n = saut de ligne
                fichierCSV.write(String.format("%s;%s;%s;%s;%s;%s;%s;%n",
                        domaineThematique,
                        departement,
                        region,
                        anneeCreation,
                        url,
                        protectionBatiment,
                        museeNom));
            }
        } catch (IllegalArgumentException e) {
            GestionErreur.logException("Le tableau JSON ou le chemin du fichier ne peuvent pas être null ou vides.",
                    Traitements.class, e);

        } catch (JSONException e) {
            GestionErreur.logException("Erreur lors de la lecture du tableau JSON.", Traitements.class, e);

        } catch (IOException e) {
            GestionErreur.logException("Erreur lors de l'écriture du fichier CSV.", Traitements.class, e);

        } catch (Exception e) {
            GestionErreur.logException("Une erreur inattendue est survenue lors de la lecture du fichier.",
                    Traitements.class, e);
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
     *                                  ou
     *                                  le chemin du fichier ne peuvent pas être
     *                                  null ou
     *                                  vides
     */
    private static void saisiValide(JSONArray tableauJson, String cheminFichier) {
        // Vérifie si le tableau JSON et le chemin du fichier ne sont pas null ou vides
        if (cheminFichier == null || cheminFichier.isBlank()) {
            throw new IllegalArgumentException("Le chemin du fichier ne peut pas être null ou vide.");
        }
        if (tableauJson == null || tableauJson.isEmpty()) {
            throw new IllegalArgumentException("Le tableau JSON ne peut pas être null ou vide.");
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


    // ###########################################################################################################//
    // Méthodes de traitement des données pour l'interface graphique //
    // ###########################################################################################################//

    /**
     * Récupère les données du fichier CSV pour les afficher sur l'application.
     * <p>
     * Lit le fichier CSV et remplit les listes de thèmes, départements et régions.
     * </p>
     * 
     * @throws IllegalArgumentException {@IllegalArgumentException} Le fichier CSV
     *                                  est
     *                                  introuvable
     * @throws IOException              {@IOException} Erreur lors de la lecture du
     *                                  fichier CSV
     * @throws Exception                {@Exception} Une erreur inattendue est
     *                                  survenue lors de la lecture du fichier
     * 
     * @see #getCheminAbsolue(String)
     */
    public void recuperationDonnees() {

        File fichier = new File(Propriete.getCheminFichierCsv());
        // Vérifier si le fichier CSV existe
        if (!fichier.exists() || !fichier.isFile()) {
            throw new IllegalArgumentException(
                    "Le fichier CSV spécifié est introuvable : " + Propriete.getCheminFichierCsv());
        }

        // Lire le fichier CSV
        try (BufferedReader reader = new BufferedReader(
                new FileReader(fichier))) {
            String ligne;
            reader.readLine(); // Passer la première ligne
            while (((ligne = reader.readLine())) != null) { // Lire le fichier si la ligne n'est pas vide
                List<String> domaineThematique = new ArrayList<>();
                List<String> departement = new ArrayList<>();
                List<String> region = new ArrayList<>();
                List<String> museeProtection = new ArrayList<>();

                String[] elements = ligne.split(";"); // Séparer les éléments par le point-virgule

                if (elements.length < 7) {
                    // Passer la ligne incomplète mais continuer le programme
                    GestionErreur.logException("Ligne ignorée car incomplète : " + ligne, Traitements.class,
                            new IllegalArgumentException());
                    continue;
                }

                listTheme.add(elements[0]); // Ajouter le domaine thématique à la liste

                domaineThematique.add(elements[0]);
                domaineThematique = supprimerMultiplesThematiques(domaineThematique);
                domaineThematique = harmonisationDesCaracteres(domaineThematique);

                listDepartements.add(elements[1]); // Ajouter le département à la liste

                departement.add(elements[1]);

                listRegions.add(elements[2]); // Ajouter la région à la liste

                region.add(elements[2]);

                if (!(elements[5].equals("N/A"))) {
                    isProtected.add(true);
                    museeProtection.add("true");

                } else {
                    isProtected.add(false);
                    museeProtection.add("false");
                }
                listProtections.add(elements[5]); // Ajouter la protection du bâtiment à la liste
                nomsMusee.add(elements[6]);

                List<List<String>> listeDeListes = new ArrayList<>();
                listeDeListes.add(domaineThematique);
                listeDeListes.add(departement);
                listeDeListes.add(region);
                listeDeListes.add(museeProtection);

                mapMusee.put(elements[6], listeDeListes);
            }
        } catch (IllegalArgumentException e) { // Si le fichier CSV est introuvable
            GestionErreur.logException("Le fichier CSV spécifié est introuvable : " + Propriete.getCheminFichierCsv(),
                    Traitements.class, e);

        } catch (IOException e) {
            GestionErreur.logException("Erreur lors de la lecture du fichier CSV.", Traitements.class, e);

        } catch (Exception e) { // Si une erreur inattendue est survenue lors de la lecture du fichier
            GestionErreur.logException("Une erreur inattendue est survenue lors de la lecture du fichier.",
                    Traitements.class, e);
        }
    }

    /**
     * Supprime les doublons dans une liste de {@code String}.
     * <p>
     * Parcourt la liste et ajoute les éléments uniques à une nouvelle liste.
     * </p>
     *
     * @param list {@List<String>} Liste de chaînes de caractères
     * @return Liste de chaînes de caractères sans doublons
     * @throws IllegalArgumentException {@IllegalArgumentException} La liste ne peut
     *                                  pas être null
     * @throws Exception                {@Exception} Une erreur inattendue est
     *                                  survenue lors de la lecture du fichier
     */
    public List<String> suppressionDoublons(List<String> list) {
        try {
            if (list == null) {
                throw new IllegalArgumentException("La liste ne peut pas être null.");
            }

            List<String> listSansDoublons = new ArrayList<>(); // initialiser la liste sans doublons
            listSansDoublons.add(list.get(0)); // Ajouter le premier élément à la liste sans doublons
            boolean dejaDansLaListe;

            for (int i = 0; i < list.size(); i++) { // Parcourir la liste
                dejaDansLaListe = false;
                for (int j = 0; j < listSansDoublons.size(); j++) { // Parcourir la liste sans doublons
                    if (list.get(i).equals(listSansDoublons.get(j))) { // Si l'élément est déjà dans la liste
                        dejaDansLaListe = true;
                    }
                }
                if (!dejaDansLaListe) { // Si l'élément n'est pas dans la liste
                    listSansDoublons.add(list.get(i)); // Ajouter l'élément à la liste sans doublons
                }
            }
            return listSansDoublons; // Retourner la liste sans doublons
        } catch (IllegalArgumentException e) { // Si la liste est null
            GestionErreur.logException("La liste ne peut pas être null.", Traitements.class, e);
            return null;
        } catch (Exception e) { // Si une erreur inattendue est survenue lors de la lecture du fichier
            GestionErreur.logException("Une erreur inattendue est survenue lors de la lecture du fichier.",
                    Traitements.class, e);
            return null;
        }
    }

    /**
     * Supprime les multiples thématiques.
     * <p>
     * Sépare les thématiques multiples et les ajoute individuellement à la liste.
     * </p>
     * 
     * @throws IllegalStateException {@IllegalStateException} La liste des thèmes
     *                               est null
     * @throws Exception             {@Exception} Une erreur inattendue est survenue
     *                               lors de la lecture du fichier
     */
    public List<String> supprimerMultiplesThematiques(List<String> l) {
        try {
            if (l == null) {
                throw new IllegalStateException("La liste des thématiques est null.");
            }

            if (l.isEmpty()) {
                return l; // Rien à faire si la liste est vide
            }

            List<String> listSansMltTh = new ArrayList<>(); // Liste sans multiples thématiques
            String thematique; // thématique
            String[] tableauTheme; // tableau de thématiques
            int size = l.size(); // taille de la liste des thèmes
            for (int i = 0; i < size; i++) { // Parcourir la liste des thèmes
                thematique = l.get(i); // Récupérer la thématique
                tableauTheme = thematique.split(","); // Séparer les thématiques par la virgule
                if (tableauTheme.length != 0) { // Si le tableau de thématiques n'est pas vide
                    for (int j = 0; j < tableauTheme.length; j++) {
                        listSansMltTh.add(tableauTheme[j]); // Ajouter les thématiques à la liste sans multiples
                    }
                }
            }
            return listSansMltTh; // Remplacer la liste des thèmes par la liste sans multiples
        } catch (IllegalStateException e) { // Si la liste des thèmes est null
            GestionErreur.logException("La liste des thématiques est null.", Traitements.class, e);

        } catch (Exception e) { // Si une erreur inattendue est survenue lors de la lecture du fichier
            GestionErreur.logException("Une erreur inattendue est survenue lors de la lecture du fichier.",
                    Traitements.class, e);
        }
        return new ArrayList<>(); // Retourner une liste vide en cas d'exception
    }

    public List<String> suppressionCaracSpe(List<String> l){
        List<String> resultat = new ArrayList<>();
        try {
            if (l == null) {
                throw new IllegalStateException("La liste des thématiques est null.");
            }

            if (l.isEmpty()) {
                return l; // Rien à faire si la liste est vide
            }

            for(int i = 0 ;i<l.size(); i++ ){
                if(!"N/A".equals(l.get(i))){
                    resultat.add(l.get(i)); 
                }
            }
        } catch (IllegalStateException e) {
            GestionErreur.logException("La liste des thématiques est null.", Traitements.class, e);
        }
        return resultat;
    }

    /**
     * Harmonise les caractères d'une liste de chaînes de caractères.
     * <p>
     * Supprime les espaces entre les éléments et ajoute une majuscule à la première
     * lettre de chaque mot.
     * </p>
     *
     * @param list {@List<String>} Liste de chaînes de caractères
     * @return Liste de chaînes de caractères harmonisées
     * @throws IllegalArgumentException {@IllegalArgumentException} La liste ne peut
     *                                  pas être null
     * @throws Exception                {@Exception} Une erreur inattendue est
     *                                  survenue lors de la lecture du fichier
     */
    public List<String> harmonisationDesCaracteres(List<String> list) {
        try {
            if (list == null) {
                throw new IllegalArgumentException("La liste ne peut pas être null.");
            }

            List<String> cleanList = new ArrayList<>(); // Liste harmonisée
            char[] caractere; // tableau de caractères
            String ligne; // ligne de caractères
            boolean isUpperCase; // avoir une majuscule

            for (int i = 0; i < list.size(); i++) {
                caractere = list.get(i).toCharArray(); // Convertir la chaîne de caractères en tableau de caractères
                ligne = "";
                isUpperCase = false;

                for (int j = 0; j < caractere.length; j++) { // Parcourir le tableau de caractères
                    boolean espaceEntreCaracteres = (j > 0 && j < caractere.length - 1 // Si l'indice est entre 0 et la
                                                                                       // taille du tableau
                            && !(caractere[j - 1] == ' ' && caractere[j + 1] == ' ')); // Espace entre les caractères
                    if (!(caractere[j] == ' ') || espaceEntreCaracteres) { // Si le caractère n'est pas un espace
                        if (!isUpperCase) { // Si le caractère n'est pas en majuscule
                            caractere[j] = Character.toUpperCase(caractere[j]);
                            isUpperCase = true;
                        }

                        ligne += caractere[j]; // Ajouter le caractère à la ligne
                    }
                }

                cleanList.add(ligne); // Ajouter la ligne à la liste
            }
            return cleanList; // Retourner la liste harmonisée
        } catch (IllegalArgumentException e) { // Si la liste est null
            GestionErreur.logException("La liste ne peut pas être null.", Traitements.class, e);
            return null;

        } catch (Exception e) { // Si une erreur inattendue est survenue lors de la lecture du fichier
            GestionErreur.logException("Une erreur inattendue est survenue lors de la lecture du fichier.",
                    Traitements.class, e);
            return null;
        }
    }

    /**
     * Getter la liste des thèmes.
     * <p>
     * Retourne la liste des thèmes des musées.
     * </p>
     *
     * @return {@List<String>} Liste des thèmes
     */
    public List<String> getTheme() {
        return listTheme;
    }

    /**
     * Getter de la liste des départements.
     * <p>
     * Retourne la liste des départements des musées.
     * </p>
     *
     * @return {@List<String>} Liste des départements
     */
    public List<String> getDepartements() {
        return listDepartements;
    }

    /**
     * Getter de la liste des régions.
     * <p>
     * Retourne la liste des régions des musées.
     * </p>
     *
     * @return {@List<String>} Liste des régions
     */
    public List<String> getRegions() {
        return listRegions;
    }

    /**
     * Getter de la liste des musées sous protection.
     * <p>
     * Retourne la liste des musées historiques sous protection.
     * </p>
     *
     * @return {@List<String>} Liste des musées sous protection
     */
    public List<String> getProtections() {
        return listProtections;
    }

    /**
     * Getter de la liste des musées qui correspondent à la sélection.
     * <p>
     * Retourne la liste des musées qui correspondent à la sélection.
     * </p>
     *
     * @return {@List<String>} Liste des musées de la sélection
     */
    public List<String> getMuseesSelectionnes() {
        return museesSelectionnes;
    }

    // ###########################################################################################################//
    // Méthode de filtrage par critère sélectionner //
    // ###########################################################################################################//

    /**
     * Setter Objet Description qui recupere les données demandée par l'utilisateur
     * 
     */
    public void setPanelDescription(PanelDescription p) {
        donneesSelectionnees = p;
    }

    public List<String> protectedMusee() {
        List<String> protectedMusee = new ArrayList<>();
        for (int i = 0; i < isProtected.size(); i++) {
            if (isProtected.get(i)) {
                protectedMusee.add(nomsMusee.get(i));
            }
        }
        return protectedMusee;
    }

    public void museesCorrespondants() {

        museesSelectionnes.clear();

        if (!(PanelDescription.getDomainesSelectionnees().isEmpty()
                || PanelDescription.getDepartementsSelectionnees().isEmpty()
                || PanelDescription.getRegionsSelectionnees().isEmpty())) {

            // Map contenant toutes les données de tous les musées
            Set<String> key = mapMusee.keySet();
            // Données entrée par l'utilisateur
            List<String> dtU = new ArrayList<>(PanelDescription.getDomainesSelectionnees());
            List<String> dU = new ArrayList<>(PanelDescription.getDepartementsSelectionnees());
            List<String> rU = new ArrayList<>(PanelDescription.getRegionsSelectionnees());
            dtU.remove(0);
            dU.remove(0);
            rU.remove(0);

            for (String m : key) { // On parcourt tous les musées

                // Décompose les listes pour les comparer au choix de l'utilisateur
                List<List<String>> elements = mapMusee.get(m);
                List<String> dt = elements.get(0);
                List<String> d = elements.get(1);
                List<String> r = elements.get(2);
                // List<String> p = elements.get(3);

                // Booléen qui permettront de savoir si toutes les conditions ont été rempli
                Boolean isPresentDT = true;
                Boolean isPresentD = true;
                Boolean isPresentR = true;

                // Comparaison des domaines thematique
                for (int i = 0; i < dtU.size() && isPresentDT; i++) {
                    isPresentDT = false;

                    for (int j = 0; j < dt.size(); j++) {

                        if (dtU.get(i).equals(dt.get(j))) {
                            isPresentDT = true;

                        }
                    }
                }

                // Comparaison des departements
                for (int i = 0; i < dU.size() && isPresentD; i++) {
                    isPresentD = false;

                    for (int j = 0; j < d.size(); j++) {

                        if (dU.get(i).equals(d.get(j))) {
                            isPresentD = true;

                        }
                    }
                }

                // Comparaison des regions
                for (int i = 0; i < rU.size() && isPresentR; i++) {
                    isPresentR = false;
                    for (int j = 0; j < r.size(); j++) {

                        if (rU.get(i).equals(r.get(j))) {
                            isPresentR = true;

                        }
                    }
                }
                if (isPresentD && (isPresentDT || isPresentR)) { // Si un musé comporte les mêmes thématiques,
                                                                 // départements ou regions, alors l'ajouter a la liste
                    museesSelectionnes.add(m);
                }
            }
        }
    }
    /**
     * Trie une liste de chaînes de caractères en utilisant l'algorithme de tri par
     * fusion.
     * <p>
     * Divise la liste en deux moitiés, trie chaque moitié récursivement et fusionne
     * les deux moitiés triées.
     * </p>
     *
     * @param liste {@List<String>} Liste de chaînes de caractères à trier
     * @return {@List<String>} Liste triée
     */
    public List<String> triFusionListe(List<String> liste){
        if (liste== null|| liste.size() <= 1) {
            return liste;
        }
        
        int milieu = liste.size() / 2;
        // Diviser la liste en deux moitiés
        List<String> gauche = new ArrayList<>(liste.subList(0, milieu)); 
        List<String> droite = new ArrayList<>(liste.subList(milieu, liste.size()));
        
        return fusion(triFusionListe(gauche), triFusionListe(droite));
    }

    /**
     * Fusionne deux listes triées en une seule liste triée.
     * <p>
     * Compare les éléments des deux listes et les ajoute à la liste résultat dans
     * l'ordre croissant.
     * </p>
     *
     * @param gauche  {@List<String>} Première liste triée
     * @param droite  {@List<String>} Deuxième liste triée
     * @return {@List<String>} Liste fusionnée et triée
     */
    private List<String> fusion(List<String> gauche, List<String> droite){
        List<String> resultat = new ArrayList<>();
        int i = 0, j = 0;
        // Parcourir les deux listes et comparer les éléments entre eux 
        while (i < gauche.size() && j < droite.size()) {
            if (gauche.get(i).compareTo(droite.get(j)) <= 0) {
                resultat.add(gauche.get(i));
                i++;
            } 
            else {
                resultat.add(droite.get(j));
                j++;
            }
        }
        // Ajouter les éléments restants de la liste gauche
        while (i < gauche.size()) {
            resultat.add(gauche.get(i));
            i++;
        }
        // Ajouter les éléments restants de la liste droite
        while (j < droite.size()) {
            resultat.add(droite.get(j));
            j++;
        }
        
        return resultat;
    }
}