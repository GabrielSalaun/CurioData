package src.fr.univrennes.istic.l2gen.service.generation;

import java.util.List;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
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
 * Classe utilitaire responsable de la génération de diagrammes SVG à partir des
 * données muséales sélectionnées.
 * <p>
 * La classe {@code GenerateurDiagramme} permet de produire différents types de
 * représentations graphiques (par exemple, diagrammes circulaires ou
 * histogrammes) à partir de données filtrées selon des critères tels que la
 * granularité géographique (région, département), les domaines thématiques, ou
 * d'autres dimensions définies par l’utilisateur.
 * </p>
 *
 * <h3>Fonctionnalités principales :</h3>
 * <ul>
 * <li>Génération de fichiers SVG représentant les données agrégées</li>
 * <li>Support de plusieurs types de diagrammes (camembert, faisceaux
 * horizontaux ou verticaux, etc.)</li>
 * <li>Possibilité d’adapter le rendu graphique selon les options sélectionnées
 * dans l’interface utilisateur</li>
 * <li>Export automatique des fichiers dans un répertoire temporaire ou
 * spécifique pour affichage ou génération de rapports</li>
 * </ul>
 *
 * <p>
 * Les fichiers SVG générés peuvent être intégrés dans une interface graphique,
 * insérés dans un rapport HTML,
 * ou exportés pour une utilisation externe.
 * </p>
 *
 * @author CurioData
 * @version 1.0
 */
public class GenerateurDiagramme {

    /**
     * Set des granularites sélectionnées.
     */
    private static Set<String> granularites;

    /**
     * Instance de {@link Traitements} contenant les données muséales à traiter.
     */
    private static Traitements donnees;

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
     * Génère l’ensemble des diagrammes à afficher dans le panel de résultats
     * et à inclure dans le rapport, en fonction des critères de sélection.
     * <p>
     * Cette méthode initialise les granularités (régions et départements
     * sélectionnés), récupère la liste des musées sélectionnés, puis appelle les
     * méthodes de génération des diagrammes :
     * <ul>
     * <li>{@link #creationDiagrammeDomainesThematiques(Traitements)}</li>
     * <li>{@link #creationDiagrammeCriteres()}</li>
     * <li>{@link #creationDiagrammeAgeMusees(Traitements)}</li>
     * </ul>
     * Si aucun musée ne correspond aux critères, elle déclenche une
     * {@link ErreurFonctionnelle} pour signaler l’absence de données exploitables.
     * </p>
     */
    public static void genererDiagrammes() {
        // Initilaisation des listes pour la generation.
        granularites = new TreeSet<>();

        donnees = PanelDescription.getDonnees();

        // Ajoute toutes les regions et départements à granularités.
        generateGranularite();

        // Récupère les musées de la sélection.
        museesSelectionnees = donnees.getMuseesSelectionnes();

        donnees.getDonnesSelectionner();
        donnees
                .getDonnesSelectionner();
        // Appel les méthodes de creation de diagramme.
        if (!museesSelectionnees.isEmpty()) {
            creationDiagrammeDomainesThematiques();
            creationDiagrammeCriteres();
            creationDiagrammeAgeMusees();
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
     * Génère la liste des granularités à partir des musées sélectionnés.
     * <p>
     * Cette méthode extrait les départements et régions des musées sélectionnés
     * et les ajoute à la liste {@code granularites}. Elle utilise un ensemble pour
     * éviter les doublons.
     * </p>
     */
    private static void generateGranularite() {
        Set<String> departements = donnees.getMuseesSelectionnes().stream().map(x -> x.getDepartement())
                .collect(Collectors.toSet());
        Set<String> regions = donnees.getMuseesSelectionnes().stream().map(x -> x.getRegion())
                .collect(Collectors.toSet());

        granularites.addAll(departements);
        granularites.addAll(regions);
    }

    /**
     * Génère un diagramme représentant le nombre de musées pour chaque domaine
     * thématique, répartis par granularité géographique.
     * <p>
     * Cette méthode agrège les données issues des musées disponibles dans l'objet
     * {@link Traitements} en fonction des domaines thématiques et des granularités
     * sélectionnées (ex : régions, départements). Elle applique également un filtre
     * optionnel basé sur la protection des musées si l'option est activée dans
     * {@link PanelRecherche#getProtectionMusee()}.
     * </p>
     *
     * <p>
     * Le type de diagramme (camembert, barres horizontales ou verticales) est
     * déterminé dynamiquement à partir de la valeur sélectionnée dans
     * {@link PanelTypeGraphique#typeDiagramme}. Le diagramme final est ensuite :
     * </p>
     * <ul>
     * <li>Construit dynamiquement à partir des données agrégées</li>
     * <li>Colorié à l’aide d’une palette générée automatiquement</li>
     * <li>Légendé avec les noms des granularités sélectionnées</li>
     * <li>Sauvegardé au format SVG sous un nom défini dans
     * {@link Propriete#getNomDiagrammeDomaineThematique()}</li>
     * <li>Assigné au panneau de résultats {@link PanelResultat#diagDomaines}</li>
     * </ul>
     *
     * <p>
     * <b>Exemples de granularités prises en charge :</b> régions, départements.
     * </p>
     */
    private static void creationDiagrammeDomainesThematiques() {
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

        for (Musee musee : donnees.getMusees()) {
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
     * Génère un diagramme illustrant le nombre de musées correspondant à chaque
     * granularité sélectionnée.
     * <p>
     * Cette méthode parcourt la liste des musées sélectionnés
     * ({@code museesSelectionnees}) et comptabilise, pour chaque élément de la
     * liste {@code granularites}, le nombre de musées situés dans cette région ou
     * ce département. Le résultat est visualisé sous forme de diagramme, dont le
     * type est défini par {@link PanelTypeGraphique#typeDiagramme}.
     * </p>
     *
     * <p>
     * Le diagramme généré est ensuite :
     * </p>
     * <ul>
     * <li>Légendé avec les noms des granularités sélectionnées</li>
     * <li>Colorié dynamiquement à l'aide d'une palette générée</li>
     * <li>Sauvegardé au format SVG avec un nom défini dans
     * {@link Propriete#getNomDiagrammeCritere()}</li>
     * <li>Assigné à {@link PanelResultat#diagCriteres} pour affichage dans
     * l'interface</li>
     * </ul>
     *
     * <p>
     * Cette méthode prend en compte à la fois les régions et les départements
     * définis comme granularités. Si un musée correspond à plusieurs granularités,
     * il sera comptabilisé une seule fois pour celle rencontrée en premier.
     * </p>
     *
     * @implNote La méthode trie les granularités pour garantir un ordre d'affichage
     *           cohérent dans la légende du graphique.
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
            }
            if (granularites.contains(d)) {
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

        switch (PanelTypeGraphique.typeDiagramme) {

            default -> {
                // initialisation des donéées à ajoutées au diagramme.
                double[] donnees = new double[nbMuseesPresents.size()];
                // Pour chaque entrées de la Map nbMuseesPresents.
                for (Entry<String, Integer> e : nbMuseesPresents.entrySet()) {
                    // Met la valeur qui correspond au compte dans données au nombre de musée de la
                    // granularité.
                    donnees[x] = e.getValue();
                    // Actualise le compte.
                    x++;
                }
                // Ajoute les données initialisées au diagramme avec leurs granularité.
                diag.ajouterDonnees("", donnees);
            }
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
     * Génère un diagramme représentant le nombre de musées créés par année.
     * <p>
     * Cette méthode parcourt la liste des musées sélectionnés dans la variable
     * globale {@code museesSelectionnees}, extrait leur année de création, et
     * compte le nombre d'occurrences par année. Les résultats sont ensuite
     * représentés visuellement dans un diagramme, dont le type est défini par
     * {@link PanelTypeGraphique#typeDiagramme}.
     * </p>
     *
     * <p>
     * Le diagramme final est ensuite :
     * </p>
     * <ul>
     * <li>Légendé à l’aide des années triées</li>
     * <li>Colorié dynamiquement selon le nombre de catégories</li>
     * <li>Sauvegardé au format SVG à l’aide de
     * {@link Propriete#getNomDiagrammeAnneeCreation()}</li>
     * <li>Assigné à {@link PanelResultat#diagAgesMusees} pour affichage dans
     * l’interface</li>
     * </ul>
     *
     * @implNote La méthode trie les années avant d’en faire des légendes pour
     *           assurer un affichage cohérent dans le graphique.
     * @implSpec Si un musée ne possède pas d'année de création valide (null ou
     *           vide), il sera pris en compte tel quel. Un filtrage pourrait être
     *           envisagé.
     */
    private static void creationDiagrammeAgeMusees() {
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

        switch (PanelTypeGraphique.typeDiagramme) {

            default -> {
                // Initialisation d'une variable pour garder le compte du nombre d'itération de
                // la bouble ci-dessous.
                int x = 0;
                // initialisation des donéées à ajoutées au diagramme.
                double[] donnees = new double[nbMuseesParAnnees.size()];
                // Pour chaque entrées de la Map nbMuseesParAnnees.
                for (Entry<String, Integer> e : nbMuseesParAnnees.entrySet()) {
                    // Met la valeur qui correspond au compte dans données au nombre de musée de la
                    // granularité.
                    donnees[x] = e.getValue();
                    // Actualise le compte.
                    x++;
                }
                // Ajoute les données initialisées au diagramme avec leur année.
                diag.ajouterDonnees("", donnees);
            }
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
     * Génère un tableau cyclique de couleurs prédéfinies pour la représentation
     * graphique.
     * <p>
     * Les couleurs sont sélectionnées parmi une liste fixe de 8 teintes :
     * {@code "red"}, {@code "orange"}, {@code "yellow"}, {@code "lime"},
     * {@code "green"}, {@code "cyan"}, {@code "blue"} et {@code "magenta"}. Si le
     * paramètre {@code size} est supérieur à 8, les couleurs sont répétées dans
     * l'ordre défini.
     * </p>
     *
     * @param size le nombre total de couleurs à générer ; doit être strictement
     *             positif
     * @return un tableau de {@code String} contenant les couleurs générées
     * @throws ErreurCritique si {@code size} est négatif ou si une anomalie
     *                        survient lors de la génération
     *
     * @implNote Cette méthode utilise l'opérateur {@code switch (i % 8)} pour
     *           assurer une répartition circulaire des couleurs.
     * @see ErreurCritique pour la gestion des erreurs critiques dans le module
     *      graphique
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
     * Sauvegarde le contenu SVG généré par un visualiseur dans un fichier local.
     * <p>
     * Cette méthode encode et enregistre une représentation SVG dans un fichier,
     * à l'emplacement défini par {@link Propriete#getCheminDossierDiagramme()}.
     * Si le dossier de destination n'existe pas, il est automatiquement créé.
     * Le fichier est écrit en UTF-8, avec les balises d'ouverture et de fermeture
     * SVG conformes à la norme XML.
     * </p>
     *
     * @param nomFichier le nom du fichier de sortie, sans le chemin
     * @param diag       une instance de {@link IDataVisualiseur} contenant les
     *                   données SVG
     *
     * @throws ErreurCritique si une erreur d'entrée/sortie survient lors de
     *                        l’écriture ou si une exception imprévue est levée
     *                        durant la sauvegarde
     *
     * @implNote Le fichier est suffixé avec l'extension par le code appelant si
     *           nécessaire.
     * @see IDataVisualiseur#enSVG()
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
            ecriture.write(diag.enSVG()); // Écrit le contenu SVG généré par le visualiseur
            // Ajoute une balise de fermeture pour le SVG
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