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

public class Traitements {
    private static final String CHEMINFICHIERCSV = "data\\musees.csv";
    private static final String CHEMINFICHIERJSON = "data\\musees-de-france-base-museofile.json";

    // List de données 
    private List<String> listThem;
    private List<String> listDepartements;
    private List<String> listRegions;


    /**
     * Création de l'objet traitement
     *  
     */
    public Traitements(){
        listThem = new ArrayList<>();
        listDepartements = new ArrayList<>();
        listRegions = new ArrayList<>();

        recuperationDonnees();
        supprimerMultiplesThematiques();
        listThem = suppressionDoublons(listThem);
        listDepartements = suppressionDoublons(listDepartements);
        listRegions = suppressionDoublons(listRegions);

        listThem = harmonisationDesCaracteres(listThem);

    }


    public static void main(String[] args) {
        Traitements traitements = new Traitements();
        traitements.traitement();
    }

    // convertir le fichier JSON en fichier CSV
    public void traitement() {
        String contenuJSON = lireFichier(CHEMINFICHIERJSON); // lire le contenu du fichier JSON
        JSONArray tableauJSON = new JSONArray(contenuJSON); // convertir le contenu en tableau JSON
        sauvegardeCsv(tableauJSON, CHEMINFICHIERCSV); // enregistrer les données dans un fichier CSV  
    }

    // lire le contenu du fichier JSON
    public static String lireFichier(String cheminFichier) {
        StringBuilder contenu = new StringBuilder();
        // ouvrir le fichier en lecture et le ferme automatiquement
        try (BufferedReader reader = new BufferedReader(new FileReader(getCheminAbsolue(cheminFichier)))) {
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
    public static void sauvegardeCsv(JSONArray tableauJson, String cheminFichier) {
        // ouvrir le fichier en écriture et le fermer automatiquement
        try (BufferedWriter fichierCSV = new BufferedWriter(new FileWriter(getCheminAbsolue(cheminFichier)))) {
            // écriture de l'en-tête du fichier CSV
            fichierCSV.write("domaine_thematique;departement;region;annee_creation;url\n");

            for (int i = 0; i < tableauJson.length(); i++) {
                JSONObject musee = tableauJson.getJSONObject(i); // récupérer l'objet JSON à l'index i

                JSONArray tableauDomaines = musee.optJSONArray("domaine_thematique");
                String domaineThematique;
                if (tableauDomaines != null) {
                    List<String> listeDomaines = tableauDomaines.toList().stream() // convertir le tableau en liste
                            .map(Object::toString) // convertir chaque élément en chaîne de caractères
                            .toList(); // collecter les éléments dans une liste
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
                        String.format("%s;%s;%s;%s;%s%n", domaineThematique, departement, region, anneeCreation, url));
            }
        } catch (IOException e) {
            System.out.println("Erreur lors de l'écriture du fichier CSV");
            e.printStackTrace();
        }
    }

    // LECTURE CSV POUR LES LISTES DE DEPARTEMENTS ET DE REGIONS


    /**
     * Recuperation des données du fichier csv pour les afficher sur l'application
     * 
     */
    public void recuperationDonnees(){
        //Utilisation de la classe traitement ppour recuperer le chamin absolue du fichier csv
        String cheminAbs = Traitements.getCheminAbsolue("data/musees.csv");

        try (BufferedReader reader = new BufferedReader(new FileReader(cheminAbs))){
            String line;

            //Passer la premiere ligne
            reader.readLine();

            while (((line = reader.readLine())) != null) {
                String[] elements = line.split(";");

                listThem.add(elements[0]);
                listDepartements.add(elements[1]);
                listRegions.add(elements[2]);
            }

        }catch(IOException e){
            System.out.println("Erreur lors de la lecture du fichier CSV");
            e.printStackTrace();
        }
    }

    /**
     * Suppression de doublons dans une liste de {@code String}
     * 
     * @param list Liste de string avec doublons
     * @return Liste de String sans doublons
     */
    public List<String> suppressionDoublons(List<String> list){
        List<String> listSansDoublons = new ArrayList<>();
        listSansDoublons.add(list.get(0));
        boolean dejaDansLaListe;

        for(int i = 0; i < list.size(); i++){
            dejaDansLaListe = false;
            for(int j = 0 ; j < listSansDoublons.size(); j++){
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
     * Supprimer les multiples thématiques
     * 
     */
    public void supprimerMultiplesThematiques(){
        List<String> listSansMltTh = new ArrayList<>();
        String t;
        String[] tabThem;
        int size = listThem.size();
        for(int i = 0; i < size; i++){
            t = listThem.get(i);
            tabThem = t.split(",");
            if(tabThem.length != 0){
                for(int j = 0 ; j < tabThem.length; j++){
                    listSansMltTh.add(tabThem[j]);
                }
            }
        }
        listThem = listSansMltTh;
    }

    /**
     * Suppression des espaces entres les éléments ainsi qu'ajout d'une majuscule a la première Lettre du mot
     * 
     * @param list {@code List<String>} a modifier
     * @return {@code List<String>} Liste sans espaces avec une majuscule a la première lettre
     */
    public List<String> harmonisationDesCaracteres(List<String> list){
        List<String> cleanList = new ArrayList<>();
        char[] car;
        String line;
        boolean haveMaj;

        for(int i = 0; i < list.size(); i++){
            car = list.get(i).toCharArray();
            line = "";
            haveMaj = false;

            for(int j = 0; j < car.length; j++){
                boolean espaceEntreCaracteres = (j>0 && j < car.length-1 && !(car[j-1] == ' ' && car[j+1] == ' '));
                if(!(car[j] == ' ') || espaceEntreCaracteres){
                    if(!haveMaj){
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


    public List<String> getThem(){
        return listThem;
    }

    public List<String> getDepartements(){
        return listDepartements;
    }

    public List<String> getRegions(){
        return listRegions;
    }
}