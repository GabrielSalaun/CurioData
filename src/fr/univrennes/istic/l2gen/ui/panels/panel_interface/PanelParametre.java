package src.fr.univrennes.istic.l2gen.ui.panels.panel_interface;

import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import java.awt.Dimension;
import java.awt.GridLayout;
import javax.swing.JPanel;
//import java.awt.event.ActionEvent;
//import java.awt.event.ActionListener;

public class PanelParametre extends JPanel {
    private JButton rapport;
    private JLabel statistiques;

    public PanelParametre() {
        // Paramètres d'affichage du panneau avec une grille de 6 lignes et 2 colonnes
        // avec un espacement de 0 pixels entre les cellules
        // et un espacement de 0 pixels entre les lignes
        setLayout(new GridLayout(5, 2, 0, 5));
        setPreferredSize(new Dimension(360, 360)); //à changer en fonction
        contenuPanel();
    }

    public void contenuPanel() {

        // Ajout du panneau des statistiques
        statistiques = new JLabel("  Statistiques :");
        add(statistiques);

        // Initialisation du panneau de recherche de l'âge des musées
        JLabel ageMusee = new JLabel("  Âge des musées :");
        add(ageMusee);
        JCheckBox ageMuseeCheckBox = new JCheckBox();
        add(ageMuseeCheckBox);

        // Initialisation du panneau de Nombre de musées par domaine
        JLabel nbMuseeDomaine = new JLabel("  Nombre de musées par domaine :");
        add(nbMuseeDomaine);
        JCheckBox nbMuseeDomaineCheckBox = new JCheckBox();
        add(nbMuseeDomaineCheckBox);

        // Initialisation du panneau de Nombre de musées par région
        JLabel nbMuseeRegion = new JLabel("  Nombre de musées par région :");
        add(nbMuseeRegion);
        JCheckBox nbMuseeRegionCheckBox = new JCheckBox();
        add(nbMuseeRegionCheckBox);

        // Initialisation du panneau de Nombre de musées par département
        JLabel nbMuseeDepartement = new JLabel("  Nombre de musées par département :");
        add(nbMuseeDepartement);
        JCheckBox nbMuseeDepartementCheckBox = new JCheckBox();
        add(nbMuseeDepartementCheckBox);

        // Initialisation du panneau des Graphes
        JLabel graphiques = new JLabel("  Graphique :");
        add(graphiques);
        JCheckBox graphiquesCheckBox = new JCheckBox();
        add(graphiquesCheckBox);

        // Initialisation du panneau de Liste Musées Détaillé
        JLabel listeMusee = new JLabel("  Liste détaillées (Nom, URL) :");
        add(listeMusee);
        JCheckBox listeMuseeCheckBox = new JCheckBox();
        add(listeMuseeCheckBox);

        // Initialisation du bouton pour générer le rapport
        rapport = new JButton("  Générer le rapport");
        add(rapport);
    }
}
