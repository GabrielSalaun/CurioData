package src.fr.univrennes.istic.l2gen.musee;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;

import fr.univrennes.istic.l2gen.visustats.DiagBarres;
import fr.univrennes.istic.l2gen.visustats.DiagCamemberts;
import fr.univrennes.istic.l2gen.visustats.DiagColonnes;
import fr.univrennes.istic.l2gen.visustats.IDataVisualiseur;
import ressource.PanelResultat;
import ressource.PanelTypeGraphique;

public class DiagrammeGenerator {
    private static Map<String, Map<String, Integer>> museesParThematiques;
    private static String[] granulites;
    private static String[] criteres;

    public static void genererDiagrammes(String[] granulites, String[] criteres) {
        DiagrammeGenerator.granulites = granulites;
        DiagrammeGenerator.criteres = criteres;

        creationDiagrammeDomainesThematiques();
    }

    private static void creationDiagrammeDomainesThematiques() {
        DiagrammeGenerator.museesParThematiques = new HashMap<>();

        try (Scanner reader = new Scanner(new File("data/musees.csv"))) {
            reader.nextLine();
            String title = "Nombres de musée pour chaque domaine thématique par granulitées";

            while (reader.hasNextLine()) { // tant qu'il y a une ligne à lire
                String line = reader.nextLine();
                String[] values = line.split(";");

                for (String granulite : granulites) {
                    if (values[1].contains(granulite) || values[2].contains(granulite)) {
                        String[] themes = values[0].split(",");

                        for (String theme : themes) {
                            if (museesParThematiques.get(theme) == null) {
                                Map<String, Integer> map = new HashMap<>();
                                map.put(granulite, 1);
                                museesParThematiques.put(theme, map);
                            } else {
                                if (museesParThematiques.get(theme).get(granulite) == null) {
                                    museesParThematiques.get(theme).put(granulite, 1);
                                } else {
                                    museesParThematiques.get(theme).put(granulite,
                                            museesParThematiques.get(theme).get(granulite) + 1);
                                }
                            }
                        }
                    }
                }
            }

            switch (PanelTypeGraphique.typeDiagramme) { // création du diagramme en fonction du type
                case DIAGCAMEMBERTS -> {
                    DiagCamemberts diag = new DiagCamemberts(title);
                    diag.legender(granulites);
                    addDonnees(diag);
                    diag.colorier(genererCouleurs(granulites.length));
                    sauvegarderSVG("DiagrammeDomainesThematiques.svg", diag.agencer().enSVG());
                    PanelResultat.diags.add(diag);
                }
                case DIAGBARRES -> {
                    DiagBarres diag = new DiagBarres(title);
                    diag.legender(granulites);
                    addDonnees(diag);
                    diag.colorier(genererCouleurs(granulites.length));
                    sauvegarderSVG("DiagrammeDomainesThematiques.svg", diag.agencer().enSVG());
                    PanelResultat.diags.add(diag);
                }
                case DIAGCOLONNES -> {
                    DiagColonnes diag = new DiagColonnes(title);
                    diag.legender(granulites);
                    addDonnees(diag);
                    diag.colorier(genererCouleurs(granulites.length));
                    sauvegarderSVG("DiagrammeDomainesThematiques.svg", diag.agencer().enSVG());
                    PanelResultat.diags.add(diag);
                }
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }

    /**
     * Génère un tableau de couleurs pour les diagrammes.
     * 
     * @param size taille du tableau en {@code int}
     * @return tableau de couleurs en {@code String[]}
     */
    private static String[] genererCouleurs(int size) {
        String[] couleurs = new String[size];
        for (int i = 0; i < size; i++) {
            switch (i % 8) { // génération des couleurs
                case 0 -> couleurs[i] = "red";
                case 1 -> couleurs[i] = "orange";
                case 2 -> couleurs[i] = "yellow";
                case 3 -> couleurs[i] = "lime";
                case 4 -> couleurs[i] = "green";
                case 5 -> couleurs[i] = "cyan";
                case 6 -> couleurs[i] = "blue";
                case 7 -> couleurs[i] = "magenta";
            }
        }
        return couleurs;
    }

    /**
     * Ajoute les données au diagramme.
     * 
     * @param diag diagramme en {@code IDataVisualiseur}
     */
    private static void addDonnees(IDataVisualiseur diag) {
        for (Entry<String, Map<String, Integer>> theme : museesParThematiques.entrySet()) {
            double[] donnees = new double[granulites.length];
            int i = 0;
            for (Integer val : theme.getValue().values()) {
                donnees[i] = val.intValue();
                i++;
            }

            diag.ajouterDonnees(theme.getKey(), donnees);
        }
    }

    /**
     * Sauvegarde le contenu SVG dans un fichier pour l'affichage.
     * 
     * @param nomFichier nom du fichier de sauvegarde en {@code String}
     * @param contenu    forme géométrique en {@code SVG}
     * @param chemin     chemin du fichier en {@code String}
     */
    private static void sauvegarderSVG(String nomFichier, String contenu) {
        File repertoire = new File("temporaire"); // définit le répertoire de sauvegarde
        if (!repertoire.exists()) { // vérifie si le répertoire existe
            repertoire.mkdir(); // crée le répertoire s'il n'existe pas
        }

        try (FileWriter ecriture = new FileWriter(repertoire + "/" + nomFichier)) {
            ecriture.write("<svg xmlns=\"http://www.w3.org/2000/svg\">\n");
            ecriture.write(contenu.replaceFirst("<g>",
                    "<g transform=\"matrix(0.20177865,0,0,0.20608515,14.038874,3.0691519)\">"));
            ecriture.write("\n</svg>");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
