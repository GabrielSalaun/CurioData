package src.fr.univrennes.istic.l2gen.service.generation;

import java.util.List;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;
import fr.univrennes.istic.l2gen.visustats.DiagBarres;
import fr.univrennes.istic.l2gen.visustats.DiagCamemberts;
import fr.univrennes.istic.l2gen.visustats.DiagColonnes;
import fr.univrennes.istic.l2gen.visustats.Diagramme;
import fr.univrennes.istic.l2gen.visustats.IDataVisualiseur;
import src.fr.univrennes.istic.l2gen.constants.Propriete;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurCritique;
import src.fr.univrennes.istic.l2gen.service.gestion.Musee;
import src.fr.univrennes.istic.l2gen.service.gestion.Traitements;
import src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelDescription;
import src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelRecherche;
import src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelResultat;
import src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelTypeGraphique;

/**
 * Classe {@code DiagrammeGenerator}.
 * <p>
 * Cette classe génère des diagrammes des données choisies en fonctions des
 * granulites, des domaines thematiques et de la forme de diagramme voulu.
 * Le contenu SVG est sauvegardé sur un fichier pour être affiché.
 * </p>
 * 
 */

public class GenerateurDiagramme {

    /**
     * Liste des granulites sélectionnées.
     */
    private static List<String> granulites;

    /**
     * Liste des musées sélectionnées.
     */
    private static List<Musee> museesSelectionnees;

    /**
     * Constructeur privé pour empêcher l'instanciation de la classe utilitaire.
     */
    private GenerateurDiagramme() {
        throw new UnsupportedOperationException("Cette classe utilitaire ne peut être instancier");
    }

    /**
     * Genere le diagramme qui représente les domaines thematiques des granulites
     */
    public static void genererDiagrammes() {
        // Initilaisation des listes pour la generation.
        granulites = new ArrayList<>();

        Traitements donnees = PanelDescription.getDonnees();

        // Ajoute toutes les regions et départements à granulités.
        granulites.addAll(PanelDescription.getRegionsSelectionnees());
        granulites.addAll(PanelDescription.getDepartementsSelectionnees());

        // Récupère les musées de la sélection.
        museesSelectionnees = donnees.getMuseesSelectionnes();

        // Appel les méthodes de creation de diagramme.
        creationDiagrammeDomainesThematiques(donnees);
        creationDiagrammeCriteres();
        creationDiagrammeAgeMusees(donnees);
    }

    /**
     * Génère le diagramme "Nombres de musée pour chaque domaine thématique par
     * granulitées".
     */
    private static void creationDiagrammeDomainesThematiques(Traitements data) {

        String title = "Nombres de musée pour chaque domaine thématique par granulitées";

        // Initialise le set des thématiques présentes dans la sélection.
        Map<String, Map<String, Integer>> thematiquePresentes = new TreeMap<>();

        IDataVisualiseur diag = new DiagCamemberts(title);

        // Convertit la liste des granulites en Array.
        String[] granulitesArray = new String[granulites.size()];
        for (int i = 0; i < granulites.size(); i++) {
            granulitesArray[i] = granulites.stream().sorted().toList().get(i);
        }

        // Creation du diagramme en fonction du type de diagramme voulus.
        switch (PanelTypeGraphique.typeDiagramme) {
            case DIAGCAMEMBERTS -> {
                // Creer un diagramme de type Camembert.
                diag = new DiagCamemberts(title);
            }
            case DIAGBARRES -> {
                // Creer un diagramme de type FaisceauH.
                diag = new DiagBarres(title);
            }
            case DIAGCOLONNES -> {
                // Creer un diagramme de type FaisceauV.
                diag = new DiagColonnes(title);
            }
        }

        // Initialisation du diagramme avec les valeurs.
        diag.legender(granulitesArray);

        /*
         * #########################################################################
         * Ajouts des données au diagramme.
         * #########################################################################
         */

        for (Musee musee : data.getMusees()) {
            // Pour toute les granulites on actualise museesParThematiques.
            for (String granulite : granulites) {
                // Si la region ou le departement d'une ligne est l'une des granulites choisis.
                if ((musee.getRegion().equals(granulite) || musee.getDepartement().equals(granulite))
                        && (musee.isProtected() && PanelRecherche.getProtectionMusee().isActive()
                                || !musee.isProtected())) {

                    // Pour tout les themes de la ligne.
                    for (String theme : musee.getDomainesThematiques()) {
                        // Si la Map ne contient pas le theme on l'ajoute.
                        if (thematiquePresentes.get(theme) == null) {
                            // Ajoute un nouveau theme dans la Map et ajoute la granulite dans celui-ci.
                            Map<String, Integer> map = new TreeMap<>();
                            map.put(granulite, 1);
                            thematiquePresentes.put(theme, map);
                        } else {
                            // Si un domaine ne contient pas la granulite on l'ajoute.
                            if (thematiquePresentes.get(theme).get(granulite) == null) {
                                thematiquePresentes.get(theme).put(granulite, 1);
                            } else {
                                // Incremente le nombre de musees de la granulite.
                                thematiquePresentes.get(theme).put(granulite,
                                        thematiquePresentes.get(theme).get(granulite) + 1);
                            }
                        }
                    }
                }
            }
        }

        for (Entry<String, Map<String, Integer>> entry : thematiquePresentes.entrySet()) {

            String theme = entry.getKey();
            Map<String, Integer> nbGranulitesDuTheme = entry.getValue();

            List<String> sortedgranulites = granulites.stream().sorted().toList();

            double[] donnees = new double[granulites.size()];
            Arrays.fill(donnees, 0);

            for (int i = 0; i < sortedgranulites.size(); i++) {
                for (String granulite : nbGranulitesDuTheme.keySet()) {
                    if (granulite.equals(sortedgranulites.get(i))) {
                        donnees[i] = nbGranulitesDuTheme.get(granulite);
                    }
                }

            }

            diag.ajouterDonnees(theme, donnees);
        }

        // #########################################################################

        // Colorie le diagramme.
        diag.colorier(genererCouleurs(granulites.size()));

        // Sauvegarde du diagramme en svg et export à PanelResultat.
        sauvegarderSVG(Propriete.getNomDiagrammeDomaineThematique(), diag.agencer());
        PanelResultat.diags.add(diag);
    }

    private static void creationDiagrammeCriteres() {
        String title = "Nombres de musée de chaque granulites correspondants aux critères de sélection";

        // Initialise la map des musées présents par granulités.
        Map<String, Integer> nbMuseesPresents = new TreeMap<>();

        IDataVisualiseur diag = new DiagCamemberts(title);

        // Convertit la liste des granulites en Array.
        String[] granulitesArray = new String[granulites.size()];
        for (int i = 0; i < granulites.size(); i++) {
            granulitesArray[i] = granulites.stream().sorted().toList().get(i);
        }

        // Creation du diagramme en fonction du type de diagramme voulus.
        switch (PanelTypeGraphique.typeDiagramme) {
            case DIAGCAMEMBERTS -> {
                // Creer un diagramme de type Camembert.
                diag = new DiagCamemberts(title);
            }
            case DIAGBARRES -> {
                // Creer un diagramme de type FaisceauH.
                diag = new DiagBarres(title);
            }
            case DIAGCOLONNES -> {
                // Creer un diagramme de type FaisceauV.
                diag = new DiagColonnes(title);
            }
        }

        // Initialisation du diagramme avec les valeurs.
        diag.legender(granulitesArray);

        /*
         * #########################################################################
         * Ajouts des données au diagramme.
         * #########################################################################
         */

        // Cherche toutes le nombre de musées sélectionnées par granulités.
        museesSelectionnees.stream().forEach(x -> {
            String r = x.getRegion();
            String d = x.getDepartement();

            if (granulites.contains(r)) {
                if (nbMuseesPresents.get(r) == null) {
                    nbMuseesPresents.put(r, 1);
                } else {
                    nbMuseesPresents.put(r, nbMuseesPresents.get(r) + 1);
                }
            } else if (granulites.contains(d)) {
                if (nbMuseesPresents.get(d) == null) {
                    nbMuseesPresents.put(d, 1);
                } else {
                    nbMuseesPresents.put(d, nbMuseesPresents.get(d) + 1);
                }
            }
        });

        int i = 0;

        for (Entry<String, Integer> e : nbMuseesPresents.entrySet()) {
            double[] donnees = new double[nbMuseesPresents.size()];
            Arrays.fill(donnees, 0);

            donnees[i] = e.getValue();

            diag.ajouterDonnees(e.getKey(), donnees);

            i++;
        }

        // #########################################################################

        // Colorie le diagramme.
        diag.colorier(genererCouleurs(granulitesArray.length));

        // Sauvegarde du diagramme en svg et export à PanelResultat.
        sauvegarderSVG(Propriete.getNomDiagrammeCritere(), diag.agencer());
        PanelResultat.diags.add(diag);
    }

    private static void creationDiagrammeAgeMusees(Traitements data) {
        String title = "Nombres de musée par année de création";

        // Initialise la map du nombre de musées par années.
        Map<String, Integer> nbMuseesParAnnees = new TreeMap<>();

        IDataVisualiseur diag = new DiagCamemberts(title);

        // Creation du diagramme en fonction du type de diagramme voulus.
        switch (PanelTypeGraphique.typeDiagramme) {
            case DIAGCAMEMBERTS -> {
                // Creer un diagramme de type Camembert.
                diag = new DiagCamemberts(title);
            }
            case DIAGBARRES -> {
                // Creer un diagramme de type FaisceauH.
                diag = new DiagBarres(title);
            }
            case DIAGCOLONNES -> {
                // Creer un diagramme de type FaisceauV.
                diag = new DiagColonnes(title);
            }
        }

        /*
         * #########################################################################
         * Ajouts des données au diagramme.
         * #########################################################################
         */

        museesSelectionnees.stream().forEach(x -> {
            String a = x.getAnneeDeCreation();

            if (nbMuseesParAnnees.get(a) == null) {
                nbMuseesParAnnees.put(a, 1);
            } else {
                nbMuseesParAnnees.put(a, nbMuseesParAnnees.get(a) + 1);
            }
        });

        int x = 0;

        for (Entry<String, Integer> e : nbMuseesParAnnees.entrySet()) {
            double[] donnees = new double[nbMuseesParAnnees.size()];
            Arrays.fill(donnees, 0);

            donnees[x] = e.getValue();

            diag.ajouterDonnees(e.getKey(), donnees);

            x++;
        }

        // #########################################################################

        // Convertit la liste des années en Array.
        String[] anneesArray = new String[nbMuseesParAnnees.size()];
        for (int i = 0; i < nbMuseesParAnnees.size(); i++) {
            anneesArray[i] = nbMuseesParAnnees.keySet().stream().sorted().toList().get(i);
        }

        // Initialisation du diagramme avec les valeurs.
        diag.legender(anneesArray);

        // Colorie le diagramme.
        diag.colorier(genererCouleurs(anneesArray.length));

        // Sauvegarde du diagramme en svg et export à PanelResultat.
        sauvegarderSVG(Propriete.getNomDiagrammeAnneeCreation(), diag.agencer());
        PanelResultat.diags.add(diag);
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
     * Sauvegarde le contenu SVG dans un fichier pour l'affichage.
     * 
     * @param nomFichier nom du fichier de sauvegarde en {@code String}
     * @param contenu    forme géométrique en {@code SVG}
     * @param chemin     chemin du fichier en {@code String}
     */
    private static void sauvegarderSVG(String nomFichier, IDataVisualiseur diag) {
        File repertoire = new File(Propriete.getCheminDossierDiagramme()); // Crée un objet File pour le répertoire
        if (!repertoire.exists()) { // Vérifie si le répertoire existe
            // Crée le répertoire s'il n'existe pas
            repertoire.mkdir();
        }

        // Crée le fichier dans le répertoire temporaire
        File fichier = new File(repertoire, nomFichier);
        try (BufferedWriter ecriture = new BufferedWriter( // BufferedWriter pour écrire dans le fichier
                new OutputStreamWriter( // OutputStreamWriter permet de spécifier l'encodage
                        new FileOutputStream(fichier), // FileOutputStream pour préciser le fichier
                        StandardCharsets.UTF_8))) {
            // Utilisation de la norme UTF-8 pour l'encodage pour résoudre les problèmes
            // d'incompatibilité d'encodage à cause de la présence de caractères spéciaux

            // Écrit le contenu SVG dans le fichier
            ecriture.write("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
            ecriture.write("<svg width=\"" + diag.largeur() + "px\" height=\"" + diag.hauteur()
                    + "px\" xmlns=\"http://www.w3.org/2000/svg\">\n");
            ecriture.write(diag.enSVG());
            ecriture.write("\n</svg>");
        } catch (IOException e) {
            throw new ErreurCritique("Erreur d'écriture dans le fichier", GenerateurDiagramme.class, e);
        }
    }
}