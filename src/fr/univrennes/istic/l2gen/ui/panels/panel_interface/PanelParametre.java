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
 * La classe {@code PanelParametre} représente un panneau d'interface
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
public class PanelParametre extends JPanel {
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
    public PanelParametre(Traitements donnees, PanelResultat panelDroit, JFrame frame) {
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
        // Création d'un panneau avec une disposition en grille
        // pour organiser les labels et les cases à cocher
        JPanel panelInteraction = new JPanel(new GridLayout(0, 2, 0, 4));
        // Configuration de la taille préférée du panneau
        panelInteraction.setPreferredSize(new Dimension(340, 180));

        // Ajout des labels et des cases à cocher pour chaque option
        JLabel ageMusee = new JLabel("  Âge des musées :");
        ageMuseeCheckBox = new CheckBox(20, UIManagerConfigurateur.getCouleurElements(),
                UIManagerConfigurateur.getCouleurBackground3(), UIManagerConfigurateur.getCouleurBackground1());
        panelInteraction.add(ageMusee); // Ajout du label
        panelInteraction.add(ageMuseeCheckBox); // Ajout de la case à cocher

        JLabel nbMuseeDomaine = new JLabel("  Nombre de musées par domaine :");
        nbMuseeDomaineCheckBox = new CheckBox(20, UIManagerConfigurateur.getCouleurElements(),
                UIManagerConfigurateur.getCouleurBackground3(), UIManagerConfigurateur.getCouleurBackground1());
        panelInteraction.add(nbMuseeDomaine); // Ajout du label
        panelInteraction.add(nbMuseeDomaineCheckBox); // Ajout de la case à cocher

        JLabel nbMuseeRegion = new JLabel("  Nombre de musées par région :");
        nbMuseeRegionCheckBox = new CheckBox(20, UIManagerConfigurateur.getCouleurElements(),
                UIManagerConfigurateur.getCouleurBackground3(), UIManagerConfigurateur.getCouleurBackground1());
        panelInteraction.add(nbMuseeRegion); // Ajout du label
        panelInteraction.add(nbMuseeRegionCheckBox); // Ajout de la case à cocher

        JLabel nbMuseeDepartement = new JLabel("  Nombre de musées par département :");
        nbMuseeDepartementCheckBox = new CheckBox(20, UIManagerConfigurateur.getCouleurElements(),
                UIManagerConfigurateur.getCouleurBackground3(), UIManagerConfigurateur.getCouleurBackground1());
        panelInteraction.add(nbMuseeDepartement); // Ajout du label
        panelInteraction.add(nbMuseeDepartementCheckBox); // Ajout de la case à cocher

        JLabel graphiqueDomaine = new JLabel("  Graphique Domaines:");
        graphiqueDomaineCheckBox = new CheckBox(20, UIManagerConfigurateur.getCouleurElements(),
                UIManagerConfigurateur.getCouleurBackground3(), UIManagerConfigurateur.getCouleurBackground1());
        panelInteraction.add(graphiqueDomaine); // Ajout du label
        panelInteraction.add(graphiqueDomaineCheckBox); // Ajout de la case à cocher

        JLabel graphiqueCritere = new JLabel("  Graphique Critères:");
        graphiqueCritereCheckBox = new CheckBox(20, UIManagerConfigurateur.getCouleurElements(),
                UIManagerConfigurateur.getCouleurBackground3(), UIManagerConfigurateur.getCouleurBackground1());
        panelInteraction.add(graphiqueCritere); // Ajout du label
        panelInteraction.add(graphiqueCritereCheckBox); // Ajout de la case à cocher

        JLabel graphiqueAge = new JLabel("  Graphique Ages :");
        graphiqueAgeCheckBox = new CheckBox(20, UIManagerConfigurateur.getCouleurElements(),
                UIManagerConfigurateur.getCouleurBackground3(), UIManagerConfigurateur.getCouleurBackground1());
        panelInteraction.add(graphiqueAge); // Ajout du label
        panelInteraction.add(graphiqueAgeCheckBox); // Ajout de la case à cocher

        JLabel listeMusee = new JLabel("  Liste détaillées (Nom, URL) :");
        listeMuseeCheckBox = new CheckBox(20, UIManagerConfigurateur.getCouleurElements(),
                UIManagerConfigurateur.getCouleurBackground3(), UIManagerConfigurateur.getCouleurBackground1());
        panelInteraction.add(listeMusee); // Ajout du label
        panelInteraction.add(listeMuseeCheckBox); // Ajout de la case à cocher

        add(panelInteraction, BorderLayout.CENTER); // Ajout du panneau de configuration au panneau principal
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
        JLabel statistiques = new JLabel("  Veuillez cocher les cases pour les faire apparaître dans le rapport :");
        statistiques.setPreferredSize(new Dimension(300, 50));
        add(statistiques, BorderLayout.NORTH);

        Boutons rapport = new Boutons("  Générer le rapport");
        rapport.setPreferredSize(new Dimension(300, 50));
        add(rapport, BorderLayout.SOUTH);

        // Ajout des listeners pour les cases à cocher
        ageMuseeCheckBox.addActionListener(e -> generateur.setAfficherAgesMusees(ageMuseeCheckBox.isSelected()));
        nbMuseeDomaineCheckBox
                .addActionListener(e -> generateur.setAfficherNbMuseesDomaines(nbMuseeDomaineCheckBox.isSelected()));
        nbMuseeRegionCheckBox
                .addActionListener(e -> generateur.setAfficherNbMuseesRegions(nbMuseeRegionCheckBox.isSelected()));
        nbMuseeDepartementCheckBox.addActionListener(
                e -> generateur.setAfficherNbMuseesDepartements(nbMuseeDepartementCheckBox.isSelected()));
        graphiqueDomaineCheckBox
                .addActionListener(e -> generateur.setAfficherGraphiqueDomaine(graphiqueDomaineCheckBox.isSelected()));
        graphiqueCritereCheckBox
                .addActionListener(e -> generateur.setAfficherGraphiqueCritere(graphiqueCritereCheckBox.isSelected()));
        graphiqueAgeCheckBox.addActionListener(e -> generateur.setAfficherGraphiqueAge(graphiqueAgeCheckBox.isSelected()));
        listeMuseeCheckBox.addActionListener(e -> generateur.setAfficherListeMusees(listeMuseeCheckBox.isSelected()));

        // Listener pour le bouton de génération de rapport
        rapport.addActionListener(e -> {
            String rapportHTML = generateur.genererRapportHTML("Rapport",
                    "Rapport de l'application CurioData, d'après vos critères.");
            donnees.museesCorrespondants(); // Appel de la méthode pour obtenir les musées correspondants
            panelDroit.affichageResultats(); // Affichage des résultats dans le panneau de droite
            generateur.enregistrerRapport(rapportHTML); // Enregistrement du rapport HTML

            // Ouverture du fichier HTML généré dans le navigateur par défaut
            File htmlFile = new File(Propriete.getCheminFichierRapportHtml());
            try {

                // Vérification du système d'exploitation
                String os = System.getProperty("os.name").toLowerCase();
                boolean firefoxLance = false; // Variable pour vérifier si Firefox a été lancé

                // Lancement de Firefox si disponible, sinon ouvrir avec le navigateur par
                // défaut
                // Si windows et que le chemin de Firefox existe
                if (os.contains("win") && new File(Propriete.getCheminFichierFirefoxWindows()).exists()) {
                    Runtime.getRuntime().exec(new String[] { Propriete.getCheminFichierFirefoxWindows(), htmlFile.getAbsolutePath() });
                    firefoxLance = true;

                    // Si Linux et que le chemin de Firefox existe
                } else if (os.contains("linux") && new File(Propriete.getCheminFichierFirefoxLinux()).exists()) { // Linux
                    Runtime.getRuntime().exec(new String[] { Propriete.getCheminFichierFirefoxLinux(), htmlFile.getAbsolutePath() });
                    firefoxLance = true;

                    // Si Mac et que le chemin de Firefox existe
                } else if (os.contains("mac") && new File(Propriete.getCheminFichierFirefoxMac()).exists()) { // Mac
                    Runtime.getRuntime().exec(new String[] { Propriete.getCheminFichierFirefoxMac(), htmlFile.getAbsolutePath() });
                    firefoxLance = true;
                }

                // Si Firefox n'est pas disponible, ouvrir avec le navigateur par défaut
                if (!firefoxLance) {
                    Desktop.getDesktop().browse(htmlFile.toURI());
                }

            } catch (IOException ex) {
                throw new ErreurCritique("Veuillez vérifier le code", PanelParametre.class,
                        new IOException("Erreur d'ouverture du fichier HTML"));
            } catch (Exception ex) {
                throw new ErreurCritique("Veuillez vérifier le code", PanelParametre.class,
                        new IOException("Erreur inattendue lors de l'ouverture du fichier HTML"));
            } finally {
                frame.dispose(); // Ferme la fenêtre après la génération du rapport
            }
        });
    }
}
