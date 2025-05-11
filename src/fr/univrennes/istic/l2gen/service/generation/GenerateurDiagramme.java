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
import fr.univrennes.istic.l2gen.visustats.IDataVisualiseur;
import src.fr.univrennes.istic.l2gen.constants.Propriete;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurCritique;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurFonctionnelle;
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
 * granularites, des domaines thematiques et de la forme de diagramme voulu.
 * Le contenu SVG est sauvegardé sur un fichier pour être affiché.
 * </p>
 * 
 */

public class GenerateurDiagramme {

    /**
     * Liste des granularites sélectionnées.
     */
    private static List<String> granularites;

    /**
     * Liste des musées sélectionnées.
     */
    private static List<Musee> museesSelectionnees;

    /**
     * Constructeur privé pour empêcher l'instanciation de la classe utilitaire.
     */
    private GenerateurDiagramme() {
        // Empêche l'instanciation de la classe utilitaire
        throw new UnsupportedOperationException("Cette classe utilitaire ne peut être instancier");
    }

    /**
     *Génère l’ensemble des diagrammes à afficher dans le panel de résultats
     * et à inclure dans le rapport, en fonction des critères de sélection.
     * <p>
     * Cette méthode initialise les granularités (régions et départements sélectionnés),
     * récupère la liste des musées sélectionnés, puis appelle les méthodes de génération
     * des diagrammes :
     * <ul>
     *     <li>{@link #creationDiagrammeDomainesThematiques(Traitements)}</li>
     *     <li>{@link #creationDiagrammeCriteres()}</li>
     *     <li>{@link #creationDiagrammeAgeMusees(Traitements)}</li>
     * </ul>
     * Si aucun musée ne correspond aux critères, elle déclenche une
     * {@link ErreurFonctionnelle} pour signaler l’absence de données exploitables.
     * </p>
     */
    public static void genererDiagrammes() {
        // Initilaisation des listes pour la generation.
        granularites = new ArrayList<>();

        Traitements donnees = PanelDescription.getDonnees();

        // Ajoute toutes les regions et départements à granularités.
        granularites.addAll(PanelDescription.getRegionsSelectionnees());
        granularites.addAll(PanelDescription.getDepartementsSelectionnees());

        // Récupère les musées de la sélection.
        museesSelectionnees = donnees.getMuseesSelectionnes();

        // Appel les méthodes de creation de diagramme.
        if (!museesSelectionnees.isEmpty()) {
            creationDiagrammeDomainesThematiques(donnees);
            creationDiagrammeCriteres();
            creationDiagrammeAgeMusees(donnees);
        } else {
            PanelResultat.diagDomaines = null;
            PanelResultat.diagAgesMusees = null;
            PanelResultat.diagCriteres = null;
            // Utilisation directement de la classe TraitementsExceptions pour afficher une
            // exception car l'utilisation de la classe ErreurFonctionnelle laisse
            // apparaitre une erreur de compilation à cause de swing.
            throw new ErreurFonctionnelle(
                    "Aucun musée ne correspond aux critères de sélection. Veuillez modifier les critères de recherche.",
                    GenerateurDiagramme.class,
                    null);
        }
    }

    /**
     * Génère le diagramme "Nombres de musée pour chaque domaine thématique par
     * granularités".
     * <p>
     * La méthode parcourt l'ensemble des musées fournis par {@code data.getMusees()} et
     * compte, pour chaque domaine thématique, le nombre de musées correspondants dans
     * chaque granularité sélectionnée. Les musées peuvent être filtrés selon leur statut
     * de protection, en fonction du paramètre {@code PanelRecherche.getProtectionMusee()}.
     * Le diagramme est ensuite généré dynamiquement selon le type spécifié dans
     * {@link PanelTypeGraphique#typeDiagramme}, légendé, colorié, sauvegardé en SVG
     * et assigné à {@link PanelResultat}.
     * </p>
     * @param data une instance de {@code Traitements}
     */
    private static void creationDiagrammeDomainesThematiques(Traitements data) {
        // Initialisation du titre du diagramme.
        String title = "Nombres de musee pour chaque domaine thematique par granulitees";

        // Initialise la map du nombre d'instance des thématiques présentes dans la
        // sélection par granularité.
        Map<String, Map<String, Integer>> thematiquePresentes = new TreeMap<>();

        // Initialise le diagramme qui représente les données avec le titre.
        IDataVisualiseur diag = new DiagCamemberts(title);

        // Convertit la liste des granularités en Array.
        String[] granulitesArray = new String[granularites.size()];
        for (int i = 0; i < granularites.size(); i++) {
            granulitesArray[i] = granularites.stream().sorted().toList().get(i);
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

        /*
         * #########################################################################
         * Ajouts des données au diagramme.
         * #########################################################################
         */

        for (Musee musee : data.getMusees()) {
            // Pour toute les granularités on actualise museesParThematiques.
            for (String granulite : granularites) {
                // Si la region ou le departement d'un musée est l'une des granularités
                // choisis. et que le musée fait partit des musées protégés si l'option de
                // filtrage des musées protégés est active.
                if ((musee.getRegion().equals(granulite) || musee.getDepartement().equals(granulite))
                        && (musee.isProtected() && PanelRecherche.getProtectionMusee().isActive()
                                || !musee.isProtected())) {

                    // Pour tout les themes du musée.
                    for (String theme : musee.getDomainesThematiques()) {
                        // Si la Map ne contient pas le theme on l'ajoute.
                        if (thematiquePresentes.get(theme) == null) {
                            // Ajoute un nouveau theme dans la Map et ajoute la granularité dans celui-ci.
                            Map<String, Integer> map = new TreeMap<>();
                            map.put(granulite, 1);
                            thematiquePresentes.put(theme, map);
                        } else {
                            // Si un domaine ne contient pas la granularité on l'ajoute.
                            if (thematiquePresentes.get(theme).get(granulite) == null) {
                                thematiquePresentes.get(theme).put(granulite, 1);
                            } else {
                                // Incremente le nombre de musees de la granularité.
                                thematiquePresentes.get(theme).put(granulite,
                                        thematiquePresentes.get(theme).get(granulite) + 1);
                            }
                        }
                    }
                }
            }
        }

        // Pour toutes les entrées de la map du nombres de domaines thématiques par
        // granularités.
        for (Entry<String, Map<String, Integer>> entry : thematiquePresentes.entrySet()) {

            // Initialisation du theme et du nombres de musées par granularités qui lui sont
            // associés.
            String theme = entry.getKey();
            Map<String, Integer> nbGranulitesDuTheme = entry.getValue();

            // Trie la liste des granularités.
            List<String> sortedgranulites = granularites.stream().sorted().toList();

            // Initialise les donées à rentrer dans le diagramme.
            double[] donnees = new double[granularites.size()];
            Arrays.fill(donnees, 0);

            // Pour chaque granularité par ordre trié.
            for (int i = 0; i < sortedgranulites.size(); i++) {
                // pour chaque granularité du theme.
                for (String granulite : nbGranulitesDuTheme.keySet()) {
                    // Si les deux granularité sont égales.
                    if (granulite.equals(sortedgranulites.get(i))) {
                        // On met la position correspondante dans données à la valeur associée à la
                        // granularité dans la Map nbGranularitesDuTheme.
                        donnees[i] = nbGranulitesDuTheme.get(granulite);
                    }
                }

            }

            // Une fois les données completement initialisées on les ajoutent au diagrammes
            // avec le theme qui leurs corresponds.
            diag.ajouterDonnees(theme, donnees);
        }

        /*
         * #########################################################################
         * Fin de l'ajout des données.
         * #########################################################################
         */

        // Légendage du diagramme avec les granularités.
        diag.legender(granulitesArray);

        // Colorie le diagramme.
        diag.colorier(genererCouleurs(granularites.size()));

        // Sauvegarde du diagramme en svg et export à PanelResultat.
        sauvegarderSVG(Propriete.getNomDiagrammeDomaineThematique(), diag.agencer());
        PanelResultat.diagDomaines = diag;
    }

    /**
     * Génère le diagramme "Nombres de musée de chaque granularites correspondants
     * aux critères de sélection".
     * <p>
     * La méthode parcourt les musées sélectionnés via la variable globale
     * {@code museesSelectionnees}, en comptant ceux correspondant aux
     * granularités présentes dans la liste {@code granularites}. Les résultats
     * sont ensuite visualisés dans un diagramme dont le type dépend de
     * {@link PanelTypeGraphique#typeDiagramme}. Le diagramme est ensuite
     * légendé, colorié, sauvegardé en SVG, et affiché via {@link PanelResultat}.
     * </p>
     */
    private static void creationDiagrammeCriteres() {
        // Initialisation du titre du diagramme.
        String title = "Nombres de musee de chaque granularites correspondants aux criteres de selection";

        // Initialise la map des musées présents par granularités.
        Map<String, Integer> nbMuseesPresents = new TreeMap<>();

        // Initialise le diagramme qui représente les données avec le titre.
        IDataVisualiseur diag = new DiagCamemberts(title);

        // Convertit la liste des granularites en Array.
        String[] granulitesArray = new String[granularites.size()];
        for (int i = 0; i < granularites.size(); i++) {
            granulitesArray[i] = granularites.stream().sorted().toList().get(i);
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

        /*
         * #########################################################################
         * Ajouts des données au diagramme.
         * #########################################################################
         */

        // Cherche le nombre de musées sélectionnées par granularités.
        museesSelectionnees.stream().forEach(x -> {
            // Cherche la région et le département du musée.
            String r = x.getRegion();
            String d = x.getDepartement();

            // Si la listes des granularités contient la région du musée.
            if (granularites.contains(r)) {
                // Si la région n'existe dans la map.
                if (nbMuseesPresents.get(r) == null) {
                    // On ajoute la région à la map.
                    nbMuseesPresents.put(r, 1);
                } else {
                    // On ajoute 1 au nombre de musées de la région dans la map.
                    nbMuseesPresents.put(r, nbMuseesPresents.get(r) + 1);
                }
            } // Si la listes des granularités ne contient pas la région du musée.
            else if (granularites.contains(d)) {
                // Si le département n'existe dans la map.
                if (nbMuseesPresents.get(d) == null) {
                    // On ajoute le département à la map.
                    nbMuseesPresents.put(d, 1);
                } else {
                    // On ajoute 1 au nombre de musées de la région dans la map.
                    nbMuseesPresents.put(d, nbMuseesPresents.get(d) + 1);
                }
            }
        });

        // Initialisation d'une variable pour garder le compte du nombre d'itération de
        // la bouble ci-dessous.
        int x = 0;

        // Pour chaque entrées de la Map nbMuseesPresents.
        for (Entry<String, Integer> e : nbMuseesPresents.entrySet()) {
            // initialisation des donéées à ajoutées au diagramme.
            double[] donnees = new double[nbMuseesPresents.size()];
            Arrays.fill(donnees, 0);

            // Met la valeur qui correspond au compte dans données au nombre de musée de la
            // granularité.
            donnees[x] = e.getValue();

            // Ajoute les données initialisées au diagramme avec leurs granularité.
            diag.ajouterDonnees(e.getKey(), donnees);

            // Actualise le compte.
            x++;
        }

        /*
         * #########################################################################
         * Fin de l'ajout des données au diagramme.
         * #########################################################################
         */

        // Légendage du diagramme avec les granularités.
        diag.legender(granulitesArray);

        // Colorie le diagramme.
        diag.colorier(genererCouleurs(granulitesArray.length));

        // Sauvegarde du diagramme en svg et export à PanelResultat.
        sauvegarderSVG(Propriete.getNomDiagrammeCritere(), diag.agencer());
        PanelResultat.diagCriteres = diag;
    }

    /**
     * Génère le diagramme "Nombres de musée par année de création".
     * <p>
     * Cette méthode récupère les données des musées sélectionnés via la variable
     * globale {@code museesSelectionnees}, comptabilise le nombre de musées créés
     * chaque année, puis génère un diagramme selon le type sélectionné dans
     * {@link PanelTypeGraphique#typeDiagramme}. Les données sont ensuite ajoutées
     * au diagramme, légendées, coloriées, puis sauvegardées en SVG et affichées
     * dans {@link PanelResultat}.
     * </p>
     * @param data une instance de {@code Traitements}
     */
    private static void creationDiagrammeAgeMusees(Traitements data) {
        // Initialisation du titre du diagramme.
        String title = "Nombres de musee par annee de creation";

        // Initialise la map du nombre de musées par années.
        Map<String, Integer> nbMuseesParAnnees = new TreeMap<>();

        // Initialise le diagramme qui représente les données avec le titre.
        IDataVisualiseur diag = new DiagCamemberts(title);

        // Creation du diagramme en fonction du type de diagramme voulus.
        switch (PanelTypeGraphique.typeDiagramme) {
            // Creer un diagramme de type Camembert.
            case DIAGCAMEMBERTS -> diag = new DiagCamemberts(title);
            // Creer un diagramme de type FaisceauH.
            case DIAGBARRES -> diag = new DiagBarres(title);
            // Creer un diagramme de type FaisceauV.
            case DIAGCOLONNES -> diag = new DiagColonnes(title);
        }

        /*
         * #########################################################################
         * Ajouts des données au diagramme.
         * #########################################################################
         */

        // Cherche le nombre de musées par années de création.
        museesSelectionnees.stream().forEach(x -> {
            // Cherche l'anné de création du musée.
            String a = x.getAnneeDeCreation();

            // SI l'année de création n'est pas dans la map nbMuseesParAnnees.
            if (nbMuseesParAnnees.get(a) == null) {
                // On ajoute l'année à la map.
                nbMuseesParAnnees.put(a, 1);
            } else {
                // On ajoute 1 au nombre de musées de l'année dans la map.
                nbMuseesParAnnees.put(a, nbMuseesParAnnees.get(a) + 1);
            }
        });

        // Initialisation d'une variable pour garder le compte du nombre d'itération de
        // la bouble ci-dessous.
        int x = 0;

        // Pour chaque entrées de la Map nbMuseesParAnnees.
        for (Entry<String, Integer> e : nbMuseesParAnnees.entrySet()) {
            // initialisation des donéées à ajoutées au diagramme.
            double[] donnees = new double[nbMuseesParAnnees.size()];
            Arrays.fill(donnees, 0);

            // Met la valeur qui correspond au compte dans données au nombre de musée de la
            // granularité.
            donnees[x] = e.getValue();

            // Ajoute les données initialisées au diagramme avec leur année.
            diag.ajouterDonnees(e.getKey(), donnees);

            // Actualise le compte.
            x++;
        }

        /*
         * #########################################################################
         * Fin de l'ajout des données.
         * #########################################################################
         */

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
        PanelResultat.diagAgesMusees = diag;
    }

    /**
     * Génère un tableau de couleurs pour les diagrammes.
     * <p>
     * Les couleurs sont attribuées selon un cycle fixe de 8 couleurs prédéfinies :
     * {@code "red"}, {@code "orange"}, {@code "yellow"}, {@code "lime"},
     * {@code "green"}, {@code "cyan"}, {@code "blue"} et {@code "magenta"}.
     * Si {@code size} dépasse 8, les couleurs sont répétées dans le même ordre.
     * </p>
     * @param size taille du tableau en {@code int}
     * @return tableau de couleurs en {@code String[]}
     * @throws ErreurCritique si une erreur de génération inattendue survient
     *                        (par exemple, une valeur de taille incohérente)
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
                default -> throw new ErreurCritique(
                        "Veuillez choisir un nombre de couleurs entre 1 et 8",
                        GenerateurDiagramme.class,
                        new IllegalArgumentException("Erreur dans la génération des couleurs"));
            }
        }
        return couleurs;
    }

    /**
     * Sauvegarde le contenu SVG dans un fichier pour l'affichage.
     * <p>
     * Cette méthode crée un fichier SVG à partir des données fournies par une instance
     * de {@link IDataVisualiseur}. Le fichier est enregistré dans le répertoire défini
     * par la propriété {@code Propriete.getCheminDossierDiagramme()}. Le répertoire
     * est créé s'il n'existe pas. Le contenu du fichier est encodé en UTF-8.
     * </p>
     * @param nomFichier nom du fichier de sauvegarde en {@code String}
     * @param contenu    forme géométrique en {@code SVG}
     * @param chemin     chemin du fichier en {@code String}
     * @throws ErreurCritique si une erreur survient lors de l’écriture dans le fichier
     *                        ou si une exception inattendue est levée durant la sauvegarde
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
            ecriture.write("<svg width=\"" + diag.largeur() + "px\" height=\"" + (diag.hauteur() + 100)
                    + "px\" xmlns=\"http://www.w3.org/2000/svg\">\n");
            ecriture.write(diag.enSVG());
            ecriture.write("\n</svg>");
        } catch (IOException e) {
            throw new ErreurCritique(
                "Veuillez choisir un nom de fichier valide",
                GenerateurDiagramme.class, 
                new IOException("Erreur d'écriture dans le fichier"));
        } catch (Exception e) {
            throw new ErreurCritique(
                "Veuillez vérifier le code de votre diagramme",
                GenerateurDiagramme.class, 
                new Exception("Erreur inattendue lors de la sauvegarde du fichier SVG"));
        }
    }
}