package src.fr.univrennes.istic.l2gen.musee;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * Classe {@code Traitements}.
 * Cette classe permet de traiter les données des musées en convertissant un fichier JSON
 * en fichier CSV, en récupérant les données et en effectuant divers traitements sur celles-ci.
 */
public class Traitements {
    private static final String CHEMINFICHIERCSV = "data\\musees.csv";
    private static final String CHEMINFICHIERJSON = "data\\musees-de-france-base-museofile.json";

    // Liste de données
    private List<String> listTheme;
    private List<String> listDepartements;
    private List<String> listRegions;

    /**
     * Constructeur de l'objet Traitements.
     * Initialise les listes de thèmes, départements et régions, récupère les données,
     * supprime les multiples thématiques, élimine les doublons et harmonise les caractères.
     */
    public Traitements() {
        listTheme = new ArrayList<>();
        listDepartements = new ArrayList<>();
        listRegions = new ArrayList<>();

        recuperationDonnees();
        supprimerMultiplesThematiques();
        listTheme = suppressionDoublons(listTheme);
        listDepartements = suppressionDoublons(listDepartements);
        listRegions = suppressionDoublons(listRegions);

        listTheme = harmonisationDesCaracteres(listTheme);
    }

    /**
     * Point d'entrée pour exécuter le traitement des données.
     * Crée une instance de Traitements et exécute le traitement des données.
     *
     * @param args Arguments de la ligne de commande
     */
    public static void main(String[] args) {
        Traitements traitements = new Traitements();
        traitements.traitement();
    }

    /**
     * Convertit le fichier JSON en fichier CSV.
     * Lit le contenu du fichier JSON, le convertit en tableau JSON et enregistre
     * les données dans un fichier CSV.
     */
    public void traitement() {
        String contenuJSON = lireFichier(CHEMINFICHIERJSON); // Lire le contenu du fichier JSON
        JSONArray tableauJSON = new JSONArray(contenuJSON); // Convertir le contenu en tableau JSON
        sauvegardeCsv(tableauJSON, CHEMINFICHIERCSV); // Enregistrer les données dans un fichier CSV
    }

    /**
     * Lit le contenu d'un fichier.
     * Ouvre le fichier en lecture et retourne son contenu sous forme de chaîne de caractères.
     *
     * @param cheminFichier Chemin du fichier à lire
     * @return Contenu du fichier sous forme de chaîne de caractères
     * @throws IOException Erreur lors de la lecture du fichier JSON
     */
    public static String lireFichier(String cheminFichier) {
        StringBuilder contenu = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(getCheminAbsolue(cheminFichier)))) {
            String ligne;
            while ((ligne = reader.readLine()) != null) {
                contenu.append(ligne);
            }
        } catch (IOException e) {
            System.out.println("Erreur lors de la lecture du fichier JSON");
            e.printStackTrace();
        }
        return contenu.toString();
    }

    /**
     * Retourne le chemin absolu d'un fichier.
     * Obtient le chemin canonique du fichier et retourne son chemin absolu.
     *
     * @param cheminFichier Chemin du fichier
     * @return Chemin absolu du fichier
     * @throws IOException Erreur dans le chemin absolu du fichier
     */
    public static String getCheminAbsolue(String cheminFichier) {
        String chemin = null;
        try {
            String cheminCanonical = new File(cheminFichier).getCanonicalPath();
            File cheminFile = new File(cheminCanonical);
            chemin = cheminFile.getAbsolutePath();
        } catch (IOException e) {
            System.out.println("Erreur dans le chemin absolu du fichier");
            e.printStackTrace();
        }
        return chemin;
    }

    /**
     * Enregistre les données dans un fichier CSV.
     * Ouvre le fichier en écriture et écrit les données du tableau JSON dans le fichier CSV.
     *
     * @param tableauJson Tableau JSON contenant les données à enregistrer
     * @param cheminFichier Chemin du fichier CSV
     * @throws IOException Erreur lors de l'écriture du fichier CSV
     */
    public static void sauvegardeCsv(JSONArray tableauJson, String cheminFichier) {
        try (BufferedWriter fichierCSV = new BufferedWriter(new FileWriter(getCheminAbsolue(cheminFichier)))) {
            fichierCSV.write("domaine_thematique;departement;region;annee_creation;url\n");

            for (int i = 0; i < tableauJson.length(); i++) {
                JSONObject musee = tableauJson.getJSONObject(i);

                JSONArray tableauDomaines = musee.optJSONArray("domaine_thematique");
                String domaineThematique;
                if (tableauDomaines != null) {
                    List<String> listeDomaines = tableauDomaines.toList().stream()
                            .map(Object::toString)
                            .toList();
                    domaineThematique = String.join(",", listeDomaines);
                } else {
                    domaineThematique = "N/A";
                }

                String departement = musee.optString("departement", "N/A");
                String region = musee.optString("region", "N/A");

                String anneeCreation;
                if (musee.has("annee_creation") && !musee.isNull("annee_creation")) {
                    anneeCreation = musee.get("annee_creation").toString();
                } else {
                    anneeCreation = "N/A";
                }

                String url = musee.optString("url", "N/A");

                fichierCSV.write(
                        String.format("%s;%s;%s;%s;%s%n", domaineThematique, departement, region, anneeCreation, url));
            }
        } catch (IOException e) {
            System.out.println("Erreur lors de l'écriture du fichier CSV");
            e.printStackTrace();
        }
    }

    /**
     * Récupère les données du fichier CSV pour les afficher sur l'application.
     * Lit le fichier CSV et remplit les listes de thèmes, départements et régions.
     * @throws IOException Erreur lors de la lecture du fichier CSV
     */
    public void recuperationDonnees() {
        String cheminAbs = Traitements.getCheminAbsolue("data/musees.csv");

        try (BufferedReader reader = new BufferedReader(new FileReader(cheminAbs))) {
            String line;
            reader.readLine(); // Passer la première ligne

            while (((line = reader.readLine())) != null) {
                String[] elements = line.split(";");
                listTheme.add(elements[0]);
                listDepartements.add(elements[1]);
                listRegions.add(elements[2]);
            }
        } catch (IOException e) {
            System.out.println("Erreur lors de la lecture du fichier CSV");
            e.printStackTrace();
        }
    }

    /**
     * Supprime les doublons dans une liste de {@code String}.
     * Parcourt la liste et ajoute les éléments uniques à une nouvelle liste.
     *
     * @param list Liste de chaînes de caractères avec doublons
     * @return Liste de chaînes de caractères sans doublons
     */
    public List<String> suppressionDoublons(List<String> list) {
        List<String> listSansDoublons = new ArrayList<>();
        listSansDoublons.add(list.get(0));
        boolean dejaDansLaListe;

        for (int i = 0; i < list.size(); i++) {
            dejaDansLaListe = false;
            for (int j = 0; j < listSansDoublons.size(); j++) {
                if (list.get(i).equals(listSansDoublons.get(j))) {
                    dejaDansLaListe = true;
                }
            }

            if (!dejaDansLaListe) {
                listSansDoublons.add(list.get(i));
            }
        }
        return listSansDoublons;
    }

    /**
     * Supprime les multiples thématiques.
     * Sépare les thématiques multiples et les ajoute individuellement à la liste.
     */
    public void supprimerMultiplesThematiques() {
        List<String> listSansMltTh = new ArrayList<>();
        String t;
        String[] tabThem;
        int size = listTheme.size();
        for (int i = 0; i < size; i++) {
            t = listTheme.get(i);
            tabThem = t.split(",");
            if (tabThem.length != 0) {
                for (int j = 0; j < tabThem.length; j++) {
                    listSansMltTh.add(tabThem[j]);
                }
            }
        }
        listTheme = listSansMltTh;
    }

    /**
     * Harmonise les caractères d'une liste de chaînes de caractères.
     * Supprime les espaces entre les éléments et ajoute une majuscule à la première lettre de chaque mot.
     *
     * @param list Liste de chaînes de caractères à modifier
     * @return Liste de chaînes de caractères harmonisées
     */
    public List<String> harmonisationDesCaracteres(List<String> list) {
        List<String> cleanList = new ArrayList<>();
        char[] car;
        String line;
        boolean haveMaj;

        for (int i = 0; i < list.size(); i++) {
            car = list.get(i).toCharArray();
            line = "";
            haveMaj = false;

            for (int j = 0; j < car.length; j++) {
                boolean espaceEntreCaracteres = (j > 0 && j < car.length - 1 && !(car[j - 1] == ' ' && car[j + 1] == ' '));
                if (!(car[j] == ' ') || espaceEntreCaracteres) {
                    if (!haveMaj) {
                        car[j] = Character.toUpperCase(car[j]);
                        haveMaj = true;
                    }

                    line += car[j];
                }
            }

            cleanList.add(line);
        }

        return cleanList;
    }

    /**
     * Retourne la liste des thèmes.
     *
     * @return Liste des thèmes
     */
    public List<String> getThem() {
        return listTheme;
    }

    /**
     * Retourne la liste des départements.
     *
     * @return Liste des départements
     */
    public List<String> getDepartements() {
        return listDepartements;
    }

    /**
     * Retourne la liste des régions.
     *
     * @return Liste des régions
     */
    public List<String> getRegions() {
        return listRegions;
    }
}
