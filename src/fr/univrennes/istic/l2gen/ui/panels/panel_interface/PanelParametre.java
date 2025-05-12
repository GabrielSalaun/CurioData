package src.fr.univrennes.istic.l2gen.ui.panels.panel_interface;

import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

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

    // Champs de PanelConfigParametre
    private JLabel ageMusee;
    private CheckBox ageMuseeCheckBox;
    private JLabel nbMuseeDomaine;
    private CheckBox nbMuseeDomaineCheckBox;
    private JLabel nbMuseeRegion;
    private CheckBox nbMuseeRegionCheckBox;
    private JLabel nbMuseeDepartement;
    private CheckBox nbMuseeDepartementCheckBox;
    private JLabel graphiqueDomaine;
    private CheckBox graphiqueDomaineCheckBox;
    private JLabel graphiqueCritere;
    private CheckBox graphiqueCritereCheckBox;
    private JLabel graphiqueAge;
    private CheckBox graphiqueAgeCheckBox;
    private JLabel listeMusee;
    private CheckBox listeMuseeCheckBox;

    // Champs de PanelParametre
    private JButton rapport;
    private JLabel statistiques;
    private Traitements donnees;
    private PanelResultat panelDroit;
    private JFrame frame;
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
        setPreferredSize(new Dimension(360, 360));
        contenuConfigPanel(); // Ajout des composants de configuration
        contenuPanel();       // Ajout des autres composants
        setVisible(true);
    }

    /**
     * Méthode permettant d'ajouter les composants de configuration au panneau.
     * <p>
     * Ajoute des labels et des cases à cocher pour chaque option de statistiques.
     * </p>
     */
    private void contenuConfigPanel() {
        JPanel panelInteraction = new JPanel(new GridLayout(0, 2, 0, 4));
        panelInteraction.setPreferredSize(new Dimension(240, 180));

        ageMusee = new JLabel("  Âge des musées :");
        ageMuseeCheckBox = new CheckBox(20, UIManagerConfigurateur.getCouleurElements(),
                UIManagerConfigurateur.getCouleurBackground3(), UIManagerConfigurateur.getCouleurBackground1());
        panelInteraction.add(ageMusee);
        panelInteraction.add(ageMuseeCheckBox);

        nbMuseeDomaine = new JLabel("  Nombre de musées par domaine :");
        nbMuseeDomaineCheckBox = new CheckBox(20, UIManagerConfigurateur.getCouleurElements(),
                UIManagerConfigurateur.getCouleurBackground3(), UIManagerConfigurateur.getCouleurBackground1());
        panelInteraction.add(nbMuseeDomaine);
        panelInteraction.add(nbMuseeDomaineCheckBox);

        nbMuseeRegion = new JLabel("  Nombre de musées par région :");
        nbMuseeRegionCheckBox = new CheckBox(20, UIManagerConfigurateur.getCouleurElements(),
                UIManagerConfigurateur.getCouleurBackground3(), UIManagerConfigurateur.getCouleurBackground1());
        panelInteraction.add(nbMuseeRegion);
        panelInteraction.add(nbMuseeRegionCheckBox);

        nbMuseeDepartement = new JLabel("  Nombre de musées par département :");
        nbMuseeDepartementCheckBox = new CheckBox(20, UIManagerConfigurateur.getCouleurElements(),
                UIManagerConfigurateur.getCouleurBackground3(), UIManagerConfigurateur.getCouleurBackground1());
        panelInteraction.add(nbMuseeDepartement);
        panelInteraction.add(nbMuseeDepartementCheckBox);

        graphiqueDomaine = new JLabel("  Graphique Domaines:");
        graphiqueDomaineCheckBox = new CheckBox(20, UIManagerConfigurateur.getCouleurElements(),
                UIManagerConfigurateur.getCouleurBackground3(), UIManagerConfigurateur.getCouleurBackground1());
        panelInteraction.add(graphiqueDomaine);
        panelInteraction.add(graphiqueDomaineCheckBox);

        graphiqueCritere = new JLabel("  Graphique Critères:");
        graphiqueCritereCheckBox = new CheckBox(20, UIManagerConfigurateur.getCouleurElements(),
                UIManagerConfigurateur.getCouleurBackground3(), UIManagerConfigurateur.getCouleurBackground1());
        panelInteraction.add(graphiqueCritere);
        panelInteraction.add(graphiqueCritereCheckBox);

        graphiqueAge = new JLabel("  Graphique Ages :");
        graphiqueAgeCheckBox = new CheckBox(20, UIManagerConfigurateur.getCouleurElements(),
                UIManagerConfigurateur.getCouleurBackground3(), UIManagerConfigurateur.getCouleurBackground1());
        panelInteraction.add(graphiqueAge);
        panelInteraction.add(graphiqueAgeCheckBox);

        listeMusee = new JLabel("  Liste détaillées (Nom, URL) :");
        listeMuseeCheckBox = new CheckBox(20, UIManagerConfigurateur.getCouleurElements(),
                UIManagerConfigurateur.getCouleurBackground3(), UIManagerConfigurateur.getCouleurBackground1());
        panelInteraction.add(listeMusee);
        panelInteraction.add(listeMuseeCheckBox);

        add(panelInteraction, BorderLayout.CENTER);
    }

    /**
     * Méthode permettant d'ajouter les autres composants au panneau.
     */
    public void contenuPanel() {
        statistiques = new JLabel("  Veuillez cocher les cases pour les faire apparaître dans le rapport :");
        statistiques.setPreferredSize(new Dimension(300, 50));
        add(statistiques, BorderLayout.NORTH);

        rapport = new Boutons("  Générer le rapport");
        rapport.setPreferredSize(new Dimension(300, 50));
        add(rapport, BorderLayout.SOUTH);

        // Ajout des listeners pour les cases à cocher
        ageMuseeCheckBox.addActionListener(e -> generateur.setAfficherAgesMusees(ageMuseeCheckBox.isSelected()));
        nbMuseeDomaineCheckBox.addActionListener(e -> generateur.setAfficherNbMuseesDomaines(nbMuseeDomaineCheckBox.isSelected()));
        nbMuseeRegionCheckBox.addActionListener(e -> generateur.setAfficherNbMuseesRegions(nbMuseeRegionCheckBox.isSelected()));
        nbMuseeDepartementCheckBox.addActionListener(e -> generateur.setAfficherNbMuseesDepartements(nbMuseeDepartementCheckBox.isSelected()));
        graphiqueDomaineCheckBox.addActionListener(e -> generateur.setAfficherGraphDomaine(graphiqueDomaineCheckBox.isSelected()));
        graphiqueCritereCheckBox.addActionListener(e -> generateur.setAfficherGraphCritere(graphiqueCritereCheckBox.isSelected()));
        graphiqueAgeCheckBox.addActionListener(e -> generateur.setAfficherGraphAge(graphiqueAgeCheckBox.isSelected()));
        listeMuseeCheckBox.addActionListener(e -> generateur.setAfficherListeMusees(listeMuseeCheckBox.isSelected()));

        // Listener pour le bouton de génération de rapport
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
                throw new ErreurCritique("Veuillez vérifier le code", PanelParametre.class,
                        new IOException("Erreur d'ouverture du fichier HTML"));
            } finally {
                frame.dispose();
            }
        });
    }
}
