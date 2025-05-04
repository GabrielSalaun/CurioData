package src.fr.univrennes.istic.l2gen.ui.panels.panel_interface;

import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.BorderLayout;
import java.io.File;
import java.io.IOException;
import src.fr.univrennes.istic.l2gen.constants.Propriete;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurCritique;
import src.fr.univrennes.istic.l2gen.service.generation.GenerateurRapport;
import src.fr.univrennes.istic.l2gen.service.gestion.Traitements;
import src.fr.univrennes.istic.l2gen.ui.components.Boutons;

/**
 * La classe {@code PanelParametre} représente un panneau d'interface
 * utilisateur permettant de configurer et générer un rapport personnalisé.
 * <p>
 * Ce panneau inclut des options pour sélectionner les statistiques à afficher
 * dans le rapport, telles que l'âge des musées, le nombre de musées par
 * domaine, région, département, ainsi que des graphiques et une liste détaillée
 * des musées.
 * </p>
 *
 * @author CurioData
 */
public class PanelParametre extends JPanel {

    /**
     * Bouton permettant de générer le rapport avec les options sélectionnées.
     */
    private JButton rapport;

    /**
     * Label indiquant la section des statistiques à afficher dans le rapport.
     */
    private JLabel statistiques;

    /**
     * Instance de la classe {@code Traitements} pour gérer les données.
     */
    private Traitements donnees;

    /**
     * Panneau de résultat où les résultats seront affichés.
     */
    private PanelResultat panelDroit;

    /**
     * Fenêtre principale de l'application.
     */
    private JFrame frame;

    /**
     * Instance de la classe {@code GenerateurRapport} pour générer le rapport.
     */
    private GenerateurRapport generateur;

    /**
     * Panneau d'interaction pour configurer les paramètres du rapport.
     */
    private PanelConfigParametre panelInteraction;

    /**
     * Constructeur de la classe {@code PanelParametre}.
     * <p>
     * Initialise le panneau avec une disposition en bordure,
     * et appelle la méthode {@code contenuPanel()} pour ajouter les composants.
     * </p>
     *
     * @param donnees Les données à utiliser pour le traitement.
     * @param panelDroit Le panneau de résultat où les résultats seront affichés.
     * @param frame La fenêtre principale de l'application.
     */
    public PanelParametre(Traitements donnees, PanelResultat panelDroit, JFrame frame) {
        this.donnees = donnees;
        this.panelDroit = panelDroit;
        this.frame = frame;
        this.generateur = new GenerateurRapport();
        this.panelInteraction = new PanelConfigParametre();

        setLayout(new BorderLayout(5, 0));
        setPreferredSize(new Dimension(360, 360));
        contenuPanel();
        setVisible(true);
    }

    /**
     * Méthode permettant d'ajouter les composants au panneau.
     * <p>
     * Ajoute des labels et des cases à cocher pour chaque option de statistiques,
     * ainsi qu'un bouton pour générer le rapport.
     * </p>
     */
    public void contenuPanel() {
        statistiques = new JLabel("  Veuillez cocher les cases pour les faire apparaître dans le rapport :");
        add(statistiques, BorderLayout.NORTH);
        add(panelInteraction, BorderLayout.CENTER);

        panelInteraction.getAgeMuseeCheckBox().addActionListener(e -> {
            generateur.setAfficherAgesMusees(panelInteraction.getAgeMuseeCheckBox().isSelected());
        });

        panelInteraction.getNbMuseeDomaineCheckBox().addActionListener(e -> {
            generateur.setAfficherNbMuseesDomaines(panelInteraction.getNbMuseeDomaineCheckBox().isSelected());
        });

        panelInteraction.getNbMuseeRegionCheckBox().addActionListener(e -> {
            generateur.setAfficherNbMuseesRegions(panelInteraction.getNbMuseeRegionCheckBox().isSelected());
        });

        panelInteraction.getNbMuseeDepartementCheckBox().addActionListener(e -> {
            generateur.setAfficherNbMuseesDepartements(panelInteraction.getNbMuseeDepartementCheckBox().isSelected());
        });

        panelInteraction.getGraphiquesCheckBox().addActionListener(e -> {
            generateur.setAfficherGraphs(panelInteraction.getGraphiquesCheckBox().isSelected());
        });

        panelInteraction.getListeMuseeCheckBox().addActionListener(e -> {
            generateur.setAfficherListeMusees(panelInteraction.getListeMuseeCheckBox().isSelected());
        });

        rapport = new Boutons("  Générer le rapport");
        add(rapport, BorderLayout.SOUTH);

        rapport.addActionListener(e -> {
            String rapportHTML = generateur.genererRapportHTML("Rapport",
                    "Rapport de l'application CurioData, d'après vos critères.");
            donnees.museesCorrespondants();
            panelDroit.affichageResultats();
            generateur.enregistrerRapport(rapportHTML);

            File htmlFile = new File(Propriete.getCheminFichierRapportHtml());
            try {
                Desktop.getDesktop().browse(htmlFile.toURI());

            } catch (IOException ex) {
                throw new ErreurCritique(
                        "Veuillez vérifier le code",
                        PanelFinition.class,
                        new IOException("Erreur d'ouverture du fichier HTML"));
            } finally {
                frame.dispose();
            }
        });
    }
}
