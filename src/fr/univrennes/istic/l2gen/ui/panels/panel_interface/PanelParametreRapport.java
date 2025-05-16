package src.fr.univrennes.istic.l2gen.ui.panels.panel_interface;

import javax.swing.JLabel;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.io.File;
import java.io.IOException;
import src.fr.univrennes.istic.l2gen.constants.Propriete;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurCritique;
import src.fr.univrennes.istic.l2gen.service.generation.GenerateurRapport;
import src.fr.univrennes.istic.l2gen.service.gestion.Traitements;
import src.fr.univrennes.istic.l2gen.ui.components.Boutons;
import src.fr.univrennes.istic.l2gen.ui.components.CheckBox;
import src.fr.univrennes.istic.l2gen.utilis.UIManagerConfigurateur;

/**
 * La classe {@code PanelParametreRapport} représente un panneau d'interface
 * utilisateur permettant de configurer les paramètres et générer un rapport
 * personnalisé.
 * <p>
 * Ce panneau offre à l'utilisateur une interface pour sélectionner les
 * différentes options et critères à inclure dans le rapport final. Il permet de
 * choisir les statistiques à afficher, telles que :
 * </p>
 * <ul>
 * <li>L'âge des musées,</li>
 * <li>Le nombre de musées par domaine,</li>
 * <li>Le nombre de musées par région et département,</li>
 * <li>Les types de graphiques à afficher (barres, secteurs, etc.),</li>
 * <li>Une liste détaillée des musées répondant aux critères sélectionnés.</li>
 * </ul>
 * <p>
 * Le panneau fournit une interface intuitive permettant à l'utilisateur de
 * personnaliser son rapport en fonction de différents critères, avant de lancer
 * la génération d'un rapport complet.
 * </p>
 * <p>
 * La classe hérite de {@code JPanel} et utilise différents composants
 * d'interface graphique pour permettre la sélection de paramètres (par exemple,
 * des menus déroulants, des cases à cocher et des boutons).
 * </p>
 *
 * @author CurioData
 * @version 1.0
 * @see javax.swing.JPanel
 */
public class PanelParametreRapport extends JPanel {

    /**
     * Champ représentant la case à cocher pour afficher l'âge des musées.
     * <p>
     * Cette case permet à l'utilisateur de sélectionner si l'âge des musées
     * doit être inclus dans le rapport généré.
     * </p>
     */
    private CheckBox ageMuseeCheckBox;

    /**
     * Champ représentant la case à cocher pour afficher le nombre de musées
     * par domaine.
     * <p>
     * Cette case permet à l'utilisateur de sélectionner si le nombre de musées
     * par domaine doit être inclus dans le rapport généré.
     * </p>
     */
    private CheckBox nbMuseeDomaineCheckBox;

    /**
     * Champ représentant la case à cocher pour afficher le nombre de musées
     * par région.
     * <p>
     * Cette case permet à l'utilisateur de sélectionner si le nombre de musées
     * par région doit être inclus dans le rapport généré.
     * </p>
     */
    private CheckBox nbMuseeRegionCheckBox;

    /**
     * Champ représentant la case à cocher pour afficher le nombre de musées
     * par département.
     * <p>
     * Cette case permet à l'utilisateur de sélectionner si le nombre de musées
     * par département doit être inclus dans le rapport généré.
     * </p>
     */
    private CheckBox nbMuseeDepartementCheckBox;

    /**
     * Champ représentant la case à cocher pour afficher les graphiques par domaine.
     * <p>
     * Cette case permet à l'utilisateur de sélectionner si les graphiques par
     * domaine
     * doivent être inclus dans le rapport généré.
     * </p>
     */
    private CheckBox graphiqueDomaineCheckBox;

    /**
     * Champ représentant la case à cocher pour afficher les graphiques par critère.
     * <p>
     * Cette case permet à l'utilisateur de sélectionner si les graphiques par
     * critère
     * doivent être inclus dans le rapport généré.
     * </p>
     */
    private CheckBox graphiqueCritereCheckBox;

    /**
     * Champ représentant la case à cocher pour afficher les graphiques par âge.
     * <p>
     * Cette case permet à l'utilisateur de sélectionner si les graphiques par âge
     * doivent être inclus dans le rapport généré.
     * </p>
     */
    private CheckBox graphiqueAgeCheckBox;

    /**
     * Champ représentant la case à cocher pour afficher la liste des musées.
     * <p>
     * Cette case permet à l'utilisateur de sélectionner si la liste des musées
     * doit être incluse dans le rapport généré.
     * </p>
     */
    private CheckBox listeMuseeCheckBox;

    /**
     * Champ représentant les données à traiter.
     * <p>
     * Cette variable est utilisée pour stocker les données nécessaires au
     * traitement et à la génération du rapport.
     * </p>
     */
    private Traitements donnees;

    /**
     * Champ représentant le panneau de résultat.
     * <p>
     * Ce panneau est utilisé pour afficher les résultats du traitement
     * après la génération du rapport.
     * </p>
     */
    private PanelResultat panelDroit;

    /**
     * Champ représentant la fenêtre principale de l'application.
     * <p>
     * Cette variable est utilisée pour gérer la fenêtre de l'application
     * et pour la fermer après la génération du rapport.
     * </p>
     */
    private JFrame frame;

    /**
     * Champ représentant le générateur de rapport.
     * <p>
     * Cette variable est utilisée pour générer le rapport HTML en fonction
     * des options sélectionnées par l'utilisateur.
     * </p>
     */
    private GenerateurRapport generateur;

    /**
     * Constructeur de la classe {@code PanelParametre}.
     * <p>
     * Initialise le panneau avec une disposition en bordure,
     * et appelle la méthode {@code contenuPanel()} pour ajouter les composants.
     * </p>
     *
     * @param donnees    Les données à utiliser pour le traitement.
     * @param panelDroit Le panneau de résultat où les résultats seront affichés.
     * @param frame      La fenêtre principale de l'application.
     */
    public PanelParametreRapport(Traitements donnees, PanelResultat panelDroit, JFrame frame) {
        this.donnees = donnees;
        this.panelDroit = panelDroit;
        this.frame = frame;
        this.generateur = new GenerateurRapport();

        // Utilisation de BorderLayout pour organiser les composants
        setLayout(new BorderLayout(5, 0));
        setPreferredSize(new Dimension(400, 360));
        contenuConfigPanel(); // Ajout des composants de configuration
        contenuPanel(); // Ajout des autres composants
        setVisible(true);
    }

    /**
     * Méthode permettant d'ajouter les composants de configuration au panneau.
     * <p>
     * Ajoute des labels et des cases à cocher pour chaque option de statistiques.
     * selon les critères sélectionnés par l'utilisateur , le rapport sera
     * généré en conséquence.
     * </p>
     */
    private void contenuConfigPanel() {
        JPanel panelInteraction = creerPanelInteraction(); // Création du panneau d'interaction
        ajouterOptions(panelInteraction); // Ajout des options de statistiques
        add(panelInteraction, BorderLayout.CENTER); // Ajout du panneau d'interaction au panneau principal
    }

    /**
     * Méthode permettant de créer un panneau d'interaction avec une grille.
     * <p>
     * Cette méthode crée un panneau avec une disposition en grille de 0 lignes et
     * 2 colonnes, avec un espacement de 0 pixels entre les composants et 4 pixels
     * entre les lignes.
     * </p>
     *
     * @return Un panneau d'interaction configuré.
     */
    private JPanel creerPanelInteraction() {
        // Création d'un panneau avec une grille de 0 lignes et 2 colonnes
        // avec un espacement de 0 pixels entre les composants et 4 pixels entre
        JPanel panelInteraction = new JPanel(new GridLayout(0, 2, 0, 4));
        // Taille du panneau d'interaction
        panelInteraction.setPreferredSize(new Dimension(340, 180));
        return panelInteraction;
    }

    /**
     * Méthode permettant d'ajouter les options de statistiques au panneau
     * d'interaction.
     * <p>
     * Ajoute des labels et des cases à cocher pour chaque option de statistiques.
     * </p>
     *
     * @param panelInteraction Le panneau d'interaction où les options seront
     *                         ajoutées.
     */
    private void ajouterOptions(JPanel panelInteraction) {
        // Création des labels et des cases à cocher pour chaque option
        JLabel ageMusee = new JLabel("  Âge des musées :");
        ageMuseeCheckBox = creerCheckBox(); // Création de la case à cocher
        panelInteraction.add(ageMusee);
        panelInteraction.add(ageMuseeCheckBox);

        JLabel nbMuseeDomaine = new JLabel("  Nombre de musées par domaine :");
        nbMuseeDomaineCheckBox = creerCheckBox(); // Création de la case à cocher
        panelInteraction.add(nbMuseeDomaine);
        panelInteraction.add(nbMuseeDomaineCheckBox);

        JLabel nbMuseeRegion = new JLabel("  Nombre de musées par région :");
        nbMuseeRegionCheckBox = creerCheckBox(); // Création de la case à cocher
        panelInteraction.add(nbMuseeRegion);
        panelInteraction.add(nbMuseeRegionCheckBox);

        JLabel nbMuseeDepartement = new JLabel("  Nombre de musées par département :");
        nbMuseeDepartementCheckBox = creerCheckBox(); // Création de la case à cocher
        panelInteraction.add(nbMuseeDepartement);
        panelInteraction.add(nbMuseeDepartementCheckBox);

        JLabel graphiqueDomaine = new JLabel("  Graphique Domaines:");
        graphiqueDomaineCheckBox = creerCheckBox(); // Création de la case à cocher
        panelInteraction.add(graphiqueDomaine);
        panelInteraction.add(graphiqueDomaineCheckBox);

        JLabel graphiqueCritere = new JLabel("  Graphique Critères:");
        graphiqueCritereCheckBox = creerCheckBox(); // Création de la case à cocher
        panelInteraction.add(graphiqueCritere);
        panelInteraction.add(graphiqueCritereCheckBox);

        JLabel graphiqueAge = new JLabel("  Graphique Ages :");
        graphiqueAgeCheckBox = creerCheckBox(); // Création de la case à cocher
        panelInteraction.add(graphiqueAge);
        panelInteraction.add(graphiqueAgeCheckBox);

        JLabel listeMusee = new JLabel("  Liste détaillées (Nom, URL) :");
        listeMuseeCheckBox = creerCheckBox(); // Création de la case à cocher
        panelInteraction.add(listeMusee);
        panelInteraction.add(listeMuseeCheckBox);
    }

    /**
     * Méthode permettant de créer une case à cocher avec des couleurs
     * personnalisées.
     * <p>
     * Cette méthode crée une instance de {@code CheckBox} avec des couleurs
     * spécifiques pour le texte, le fond et la bordure.
     * </p>
     *
     * @return Une instance de {@code CheckBox} configurée.
     */
    private CheckBox creerCheckBox() {
        // Création d'une case à cocher avec des couleurs personnalisées
        return new CheckBox(
                20,
                UIManagerConfigurateur.getCouleurElements(),
                UIManagerConfigurateur.getCouleurBackground3(),
                UIManagerConfigurateur.getCouleurBackground1());
    }

    /**
     * Méthode permettant d'ajouter les autres composants au panneau.
     * <p>
     * Ajoute un label d'instructions et un bouton pour générer le rapport.
     * Verifie le sistem d'exploitation de l'utilisateur et ouvre le rapport HTML
     * généré dans le navigateur par défaut.
     * </p>
     */
    public void contenuPanel() {
        // Création d'un label d'instructions
        JLabel statistiques = new JLabel("  Veuillez cocher les cases pour les faire apparaître dans le rapport :");
        statistiques.setPreferredSize(new Dimension(300, 50)); // Taille du label
        add(statistiques, BorderLayout.NORTH);

        // Création d'un bouton pour générer le rapport
        Boutons rapport = new Boutons("  Générer le rapport");
        rapport.setPreferredSize(new Dimension(300, 50)); // Taille du bouton
        add(rapport, BorderLayout.SOUTH);

        ajouterListenersCheckBox(); // Ajout des écouteurs d'action aux cases à cocher
        ajouterListenerBoutonRapport(rapport); // Ajout de l'écouteur d'action au bouton de génération de rapport
    }

    /**
     * Méthode permettant d'ajouter des écouteurs d'action aux cases à cocher.
     * <p>
     * Ces écouteurs mettent à jour les paramètres du générateur de rapport
     * en fonction des cases à cocher sélectionnées par l'utilisateur.
     * </p>
     */
    private void ajouterListenersCheckBox() {
        // Ajout d'écouteurs d'action aux cases à cocher
        ageMuseeCheckBox.addActionListener(a -> generateur.setAfficherAgesMusees(ageMuseeCheckBox.isSelected()));
        nbMuseeDomaineCheckBox
                .addActionListener(a -> generateur.setAfficherNbMuseesDomaines(nbMuseeDomaineCheckBox.isSelected()));
        nbMuseeRegionCheckBox
                .addActionListener(a -> generateur.setAfficherNbMuseesRegions(nbMuseeRegionCheckBox.isSelected()));
        nbMuseeDepartementCheckBox.addActionListener(
                a -> generateur.setAfficherNbMuseesDepartements(nbMuseeDepartementCheckBox.isSelected()));
        graphiqueDomaineCheckBox
                .addActionListener(a -> generateur.setAfficherGraphiqueDomaine(graphiqueDomaineCheckBox.isSelected()));
        graphiqueCritereCheckBox
                .addActionListener(a -> generateur.setAfficherGraphiqueCritere(graphiqueCritereCheckBox.isSelected()));
        graphiqueAgeCheckBox
                .addActionListener(a -> generateur.setAfficherGraphiqueAge(graphiqueAgeCheckBox.isSelected()));
        listeMuseeCheckBox.addActionListener(a -> generateur.setAfficherListeMusees(listeMuseeCheckBox.isSelected()));
    }

    /**
     * Ajoute un écouteur d'action au bouton de génération de rapport.
     * <p>
     * Lorsque le bouton est cliqué, il génère un rapport HTML en fonction des
     * critères sélectionnés par l'utilisateur et l'ouvre dans le navigateur par
     * défaut.
     * </p>
     *
     * @param rapport Le bouton de génération de rapport.
     */
    private void ajouterListenerBoutonRapport(Boutons rapport) {
        // Ajout d'un écouteur d'action au bouton de génération de rapport
        rapport.addActionListener(a -> {
            // génération du rapport HTML
            String rapportHTML = generateur.genererRapportHTML("Rapport",
                    "Rapport de l'application CurioData, d'après vos critères.");
            donnees.museesCorrespondants(); // Récupération des musées correspondants
            panelDroit.affichageResultats(); // Affichage des résultats
            generateur.enregistrerRapport(rapportHTML); // Enregistrement du rapport HTML

            File htmlFile = new File(Propriete.getCheminFichierRapportHtml());
            try {
                // Ouverture du rapport HTML dans le navigateur par défaut
                ouvrirRapportDansNavigateur(htmlFile);
            } catch (IOException ex) {
                throw new ErreurCritique("Veuillez vérifier le code", PanelParametreRapport.class,
                        new IOException("Erreur d'ouverture du fichier HTML"));
            } catch (Exception ex) {
                throw new ErreurCritique("Veuillez vérifier le code", PanelParametreRapport.class,
                        new IOException("Erreur inattendue lors de l'ouverture du fichier HTML"));
            } finally {
                frame.dispose();
            }
        });
    }

    /**
     * Ouvre le rapport HTML généré dans le navigateur par défaut de l'utilisateur.
     * <p>
     * Cette méthode vérifie le système d'exploitation de l'utilisateur et utilise
     * la commande appropriée pour ouvrir le fichier HTML dans le navigateur.
     * </p>
     *
     * @param htmlFile Le fichier HTML à ouvrir.
     * @throws IOException Si une erreur se produit lors de l'ouverture du fichier.
     */
    private void ouvrirRapportDansNavigateur(File htmlFile) throws IOException {
        // Vérification du système d'exploitation et ouverture du fichier HTML
        String os = System.getProperty("os.name").toLowerCase();
        boolean firefoxLance = false; // Indicateur pour savoir si Firefox a été lancé

        // vérification de Windows, Linux ou MacOS
        if (os.contains("win") && new File(Propriete.getCheminFichierFirefoxWindows()).exists()) {
            // Lancement de Firefox sur Windows
            Runtime.getRuntime()
                    .exec(new String[] { Propriete.getCheminFichierFirefoxWindows(), htmlFile.getAbsolutePath() });
            firefoxLance = true; // Indicateur mis à jour

        } else if (os.contains("linux") && new File(Propriete.getCheminFichierFirefoxLinux()).exists()) {
            // Lancement de Firefox sur Linux
            Runtime.getRuntime()
                    .exec(new String[] { Propriete.getCheminFichierFirefoxLinux(), htmlFile.getAbsolutePath() });
            firefoxLance = true;

        } else if (os.contains("mac") && new File(Propriete.getCheminFichierFirefoxMac()).exists()) {
            // Lancement de Firefox sur MacOS
            Runtime.getRuntime()
                    .exec(new String[] { Propriete.getCheminFichierFirefoxMac(), htmlFile.getAbsolutePath() });
            firefoxLance = true; // Indicateur mis à jour
        }

        if (!firefoxLance) {
            // Si Firefox n'est pas lancé, ouvrir le fichier HTML dans le navigateur par
            // défaut
            Desktop.getDesktop().browse(htmlFile.toURI());
        }
    }
}
