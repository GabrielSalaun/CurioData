package src.fr.univrennes.istic.l2gen.musee;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import org.json.JSONArray;
import org.json.JSONObject;

public class Traitements {
    private static String cheminFichierCSV = "temporaire\\musees.csv";
    private static String cheminFichierJSON = "temporaire\\musees-de-france-base-museofile.json";

    // CONVERSION JSON -> CSV

    public static void main(String[] args) {
        Traitements traitements = new Traitements();
        traitements.traitement();
    }

    // convertir le fichier JSON en fichier CSV
    public void traitement() {
        String contenuJSON = lireFichier(); // lire le contenu du fichier JSON
        JSONArray tableauJSON = new JSONArray(contenuJSON); // convertir le contenu en tableau JSON
        sauvegardeCsv(tableauJSON); // enregistrer les données dans un fichier CSV  
    }

    // lire le contenu du fichier JSON
    private static String lireFichier() {
        StringBuilder contenu = new StringBuilder();
        // ouvrir le fichier en lecture et le ferme automatiquement
        try (BufferedReader reader = new BufferedReader(new FileReader(getCheminAbsolue(cheminFichierJSON)))) {
                String ligne;
                while ((ligne = reader.readLine()) != null) { // vérifier si la ligne n'est pas vide
                    contenu.append(ligne); // ajouter la ligne au contenu
                }
        } catch (IOException e) {
            System.out.println("Erreur lors de la lecture du fichier JSON");
            e.printStackTrace();
        }
        return contenu.toString();
    }

    // retourner le chemin absolu du fichier JSON
    public static String getCheminAbsolue(String cheminFichier) {
        String chemin = null;
        try {
            // obtenir le chemin canonique du fichier
            String cheminCanonical = new File(cheminFichier).getCanonicalPath();
            // créer un objet File à partir du chemin canonique pour obtenir le chemin absolu
            File cheminFile = new File(cheminCanonical);
            // obtenir le chemin absolu du fichier
            chemin = cheminFile.getAbsolutePath();
        } catch (IOException e) {
            System.out.println("Erreur dans le chemin absolu du fichier");
            e.printStackTrace();
        }
        return chemin;
    }

    // enregistrer les données dans un fichier CSV
    public static void sauvegardeCsv(JSONArray tableauJson) {
        // ouvrir le fichier en écriture et le fermer automatiquement
        try (BufferedWriter fichierCSV = new BufferedWriter(new FileWriter(getCheminAbsolue(cheminFichierCSV)))) {
            // écriture de l'en-tête du fichier CSV
            fichierCSV.write("domaine_thematique;departement;region;annee_creation;url\n");

            for (int i = 0; i < tableauJson.length(); i++) {
                JSONObject musee = tableauJson.getJSONObject(i); // récupérer l'objet JSON à l'index i

                JSONArray tableauDomaines = musee.optJSONArray("domaine_thematique");
                String domaineThematique;
                if (tableauDomaines != null) {
                    List<String> listeDomaines = tableauDomaines.toList().stream() // convertir le tableau en liste
                            .map(Object::toString) // convertir chaque élément en chaîne de caractères
                            .collect(Collectors.toList()); // collecter les éléments dans une liste
                    domaineThematique = String.join(",", listeDomaines);
                } else {
                    domaineThematique = "N/A";
                }

                String departement = musee.optString("departement", "N/A"); // "N/A" si la clé n'existe pas

                String region = musee.optString("region", "N/A");

                String anneeCreation;
                // vérifier si la clé existe et n'est pas nulle
                if (musee.has("annee_creation") && !musee.isNull("annee_creation")) { 
                    anneeCreation = musee.get("annee_creation").toString(); // convertir l'année en chaîne de caractères
                } else {
                    anneeCreation = "N/A";
                }

                String url = musee.optString("url", "N/A");

                // ecriture des données dans le fichier CSV
                fichierCSV.write(
                        String.format("%s;%s;%s;%s;%s\n", domaineThematique, departement, region, anneeCreation, url));
            }
        } catch (IOException e) {
            System.out.println("Erreur lors de l'écriture du fichier CSV");
            e.printStackTrace();
        }
    }

    // LECTURE CSV POUR LES LISTES DE DEPARTEMENTS ET DE REGIONS
}