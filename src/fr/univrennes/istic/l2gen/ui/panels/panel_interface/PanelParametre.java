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


public class PanelParametre extends JPanel {

    private JButton rapport;

    private JLabel statistiques;

    private Traitements donnees;

    private PanelResultat panelDroit;

    private JFrame frame;

    private GenerateurRapport generateur;

    private PanelConfigParametre panelInteraction;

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
