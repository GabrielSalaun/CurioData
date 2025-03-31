package src.fr.univrennes.istic.l2gen.musee;

import java.util.List;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;
import fr.univrennes.istic.l2gen.visustats.DiagBarres;
import fr.univrennes.istic.l2gen.visustats.DiagCamemberts;
import fr.univrennes.istic.l2gen.visustats.DiagColonnes;
import fr.univrennes.istic.l2gen.visustats.IDataVisualiseur;
import src.fr.univrennes.istic.l2gen.ressource.PanelDescription;
import src.fr.univrennes.istic.l2gen.ressource.PanelResultat;
import src.fr.univrennes.istic.l2gen.ressource.PanelTypeGraphique;

/**
 * Classe {@code DiagrammeGenerator}.
 * <p>
 * Cette classe génère des diagrammes des données choisies en fonctions des
 * granulites, des domaines thematiques et de la forme de diagramme voulu.
 * Le contenu SVG est sauvegardé sur un fichier pour être affiché.
 * </p>
 * 
 */

public class DiagrammeGenerator {

    /**
     * Liste des musées en fonction des granulites, pour chaque domaine thématique.
     */
    private static Map<String, Map<String, Integer>> museesParThematiques;

    /**
     * Liste des musées en fonction des granulites, pour chaque critère de
     * sélection.
     */
    private static Map<String, Integer> museesParCriteres;

    /**
     * Liste des critères de sélection.
     */
    private static List<String> criteres;

    /**
     * Liste des granulites sélectionnées.
     */
    private static List<String> granulites;

    /**
     * Constructeur privé pour empêcher l'instanciation de la classe utilitaire.
     */
    private DiagrammeGenerator() {
        try {
            throw new UnsupportedOperationException("Cette classe utilitaire ne peut être instancier");
        } catch (UnsupportedOperationException e) {
            GestionErreur.logException("Classe utilitaire instanciée", getClass(), e);
        }
    }

    /**
     * Genere le diagramme qui représente les domaines thematiques des granulites
     */
    public static void genererDiagrammes() {
        // Initilaisation des listes pour la gneration.
        criteres = new ArrayList<>();
        granulites = new ArrayList<>();

        // Ajoute toutes les regions et départements à granulités.
        List<String> listRegion = PanelDescription.getRegionsSelectionnees();
        listRegion.addAll(PanelDescription.getDepartementsSelectionnees());
        granulites = listRegion;

        // Ajoutes les domaines thématiques sélectionnés à criteres.
        criteres = PanelDescription.getDomainesSelectionnees();

        // Appel les méthodes de creation de diagramme.
        creationDiagrammeDomainesThematiques();
        creationDiagrammeCriteres();
    }

    /**
     * Génère le diagramme "Nombres de musée pour chaque domaine thématique par
     * granulitées".
     */
    private static void creationDiagrammeDomainesThematiques() {
        // Initialise une HashMap pour stocker les données pour la generation.
        DiagrammeGenerator.museesParThematiques = new HashMap<>();

        // Génère le diagramme des domaines thématiques en fonction des granulitées.
        try (Scanner reader = new Scanner(new File("data/musees.csv"))) {
            reader.nextLine(); // Saute la premiere ligne (titres des categories).
            String title = "Nombres de musée pour chaque domaine thématique par granulitées";

            // Tant qu'il y a une ligne à lire on traite les donnees de la prochaine ligne.
            while (reader.hasNextLine()) {

                // Initialise la ligne et les differentes valeurs quelle contient.
                String line = reader.nextLine();
                String[] values = line.split(";");

                // Pour toute les granulites on actualise museesParThematiques.
                for (String granulite : granulites) {
                    // Si la region ou le departement d'une ligne est l'une des granulites choisis.
                    if (values[1].contains(granulite) || values[2].contains(granulite)) {
                        // Separe le String des domaines thematiques en plusieurs pour chaque domaines.
                        String[] themes = values[0].split(",");

                        // Pour tout les themes de la ligne.
                        for (String theme : themes) {
                            // Si la Map ne contient pas le theme on l'ajoute.
                            if (museesParThematiques.get(theme) == null) {
                                // Ajoute un nouveau theme dans la Map et ajoute la granulite dans celui-ci.
                                Map<String, Integer> map = new HashMap<>();
                                map.put(granulite, 1);
                                museesParThematiques.put(theme, map);
                            } else {
                                // Si un domaine ne contient pas la granulite on l'ajoute.
                                if (museesParThematiques.get(theme).get(granulite) == null) {
                                    museesParThematiques.get(theme).put(granulite, 1);
                                } else {
                                    // Incremente le nombre de musees de la granulite.
                                    museesParThematiques.get(theme).put(granulite,
                                            museesParThematiques.get(theme).get(granulite) + 1);
                                }
                            }
                        }
                    }
                }
            }

            // Convertit la liste des granulites en Array.
            String[] granulitesArray = new String[granulites.size()];
            for (int i = 0; i < granulites.size(); i++) {
                granulitesArray[i] = granulites.get(i);
            }

            // Creation du diagramme en fonction du type de diagramme voulus.
            switch (PanelTypeGraphique.typeDiagramme) {
                case DIAGCAMEMBERTS -> {
                    // Creer un diagramme de type Camembert.
                    DiagCamemberts diag = new DiagCamemberts(title);

                    // Initialisation du diagramme avec les valeurs.
                    diag.legender(granulitesArray);
                    addDonneesDomaines(diag);
                    diag.colorier(genererCouleurs(granulites.size()));

                    // Sauvegarde du diagramme en svg et export à PanelResultat.
                    sauvegarderSVG("DiagrammeDomainesThematiques.svg", diag.agencer().enSVG());
                    PanelResultat.diags.add(diag);
                }
                case DIAGBARRES -> {
                    // Creer un diagramme de type FaisceauH.
                    DiagBarres diag = new DiagBarres(title);

                    // Initialisation du diagramme avec les valeurs.
                    diag.legender(granulitesArray);
                    addDonneesDomaines(diag);
                    diag.colorier(genererCouleurs(granulites.size()));

                    // Sauvegarde du diagramme en svg et export à PanelResultat.
                    sauvegarderSVG("DiagrammeDomainesThematiques.svg", diag.agencer().enSVG());
                    PanelResultat.diags.add(diag);
                }
                case DIAGCOLONNES -> {
                    // Creer un diagramme de type FaisceauV.
                    DiagColonnes diag = new DiagColonnes(title);

                    // Initialisation du diagramme avec les valeurs.
                    diag.legender(granulitesArray);
                    addDonneesDomaines(diag);
                    diag.colorier(genererCouleurs(granulites.size()));

                    // Sauvegarde du diagramme en svg et export à PanelResultat.
                    sauvegarderSVG("DiagrammeDomainesThematiques.svg", diag.agencer().enSVG());
                    PanelResultat.diags.add(diag);
                }
            }
        } catch (FileNotFoundException e) {
            GestionErreur.logException("Erreur Fichier introuvable", DiagrammeGenerator.class, e);
        }
    }

    private static void creationDiagrammeCriteres() {
        // Initialisation de la Map des nombre de musees par criteres.
        DiagrammeGenerator.museesParCriteres = new HashMap<>();

        // Génère le diagramme des domaines thématiques en fonction des granulitées.
        try (Scanner reader = new Scanner(new File("data/musees.csv"))) {
            reader.nextLine(); // Saute la premiere ligne (titres des categories).
            String title = "Nombres de musée de chaque granulites correspondants aux critères de sélection";

            // Tant qu'il y a une ligne à lire on traite les donnees de la prochaine ligne.
            while (reader.hasNextLine()) {

                // Initialise la ligne et les differentes valeurs quelle contient.
                String line = reader.nextLine();
                String[] values = line.split(";");
                boolean corresponds = true;

                // Parcours la liste des granulites.
                for (String granulite : granulites) {
                    // Si le musée est dans une granulite.
                    if (values[1].contains(granulite) || values[2].contains(granulite)) {
                        // Parcours les criteres et mets correspond à faux si le musée ne possede pas
                        // tout les criteres.
                        for (String critere : criteres) {
                            if (!values[0].contains(critere)) {
                                corresponds = false;
                            }
                        }

                        // Ajoute le musée à la liste des musées correspondant si il correspond aux
                        // criteres.
                        if (corresponds) {
                            if (museesParCriteres.get(granulite) == null) {
                                museesParCriteres.put(granulite, 1);
                            } else {
                                museesParCriteres.put(granulite, museesParCriteres.get(granulite) + 1);
                            }
                        }
                    }
                }
            }

            // Convertit la liste des granulites en Array.
            String[] granulitesArray = new String[museesParCriteres.size()];
            for (int i = 0; i < museesParCriteres.size(); i++) {
                granulitesArray[i] = (String) museesParCriteres.keySet().toArray()[i];
            }

            // Creation du diagramme en fonction du type de diagramme voulus.
            switch (PanelTypeGraphique.typeDiagramme) {
                case DIAGCAMEMBERTS -> {
                    DiagCamemberts diag = new DiagCamemberts(title);
                    diag.legender(granulitesArray);
                    addDonneesCriteres(diag);
                    // diag.colorier(genererCouleurs(granulitesArray.length));
                    sauvegarderSVG("DiagrammeCriteres.svg", diag.agencer().enSVG());
                    PanelResultat.diags.add(diag);
                }
                case DIAGBARRES -> {
                    DiagBarres diag = new DiagBarres(title);
                    diag.legender(granulitesArray);
                    addDonneesCriteres(diag);
                    // diag.colorier(genererCouleurs(granulitesArray.length));
                    sauvegarderSVG("DiagrammeCriteres.svg", diag.agencer().enSVG());
                    PanelResultat.diags.add(diag);
                }
                case DIAGCOLONNES -> {
                    DiagColonnes diag = new DiagColonnes(title);
                    diag.legender(granulitesArray);
                    addDonneesCriteres(diag);
                    // diag.colorier(genererCouleurs(granulitesArray.length));
                    sauvegarderSVG("DiagrammeCriteres.svg", diag.agencer().enSVG());
                    PanelResultat.diags.add(diag);
                }
            }
        } catch (FileNotFoundException e) {
            GestionErreur.logException("Erreur Fichier introuvable", DiagrammeGenerator.class, e);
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
    private static void addDonneesDomaines(IDataVisualiseur diag) {
        for (Entry<String, Map<String, Integer>> theme : museesParThematiques.entrySet()) {
            double[] donnees = new double[granulites.size()];
            int i = 0;
            for (Integer val : theme.getValue().values()) {
                donnees[i] = val.intValue();
                i++;
            }

            diag.ajouterDonnees(theme.getKey(), donnees);
        }
    }

    /**
     * Ajoute les données au diagramme.
     * 
     * @param diag diagramme en {@code IDataVisualiseur}
     */
    private static void addDonneesCriteres(IDataVisualiseur diag) {
        for (String granulite : museesParCriteres.keySet()) {
            diag.ajouterDonnees(granulite, museesParCriteres.get(granulite));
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
            GestionErreur.logException("Erreur d'écriture dans le fichier", DiagrammeGenerator.class, e);
        }
    }
}