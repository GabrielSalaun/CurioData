package src.fr.univrennes.istic.l2gen.ui.panels.panel_interface;

import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.Dimension;
import java.awt.GridLayout;
import src.fr.univrennes.istic.l2gen.ui.components.CheckBox;
import src.fr.univrennes.istic.l2gen.utilis.UIManagerConfigurateur;

public class PanelConfigParametre extends JPanel {
    private JLabel ageMusee;
    private CheckBox ageMuseeCheckBox;
    private JLabel nbMuseeDomaine;
    private CheckBox nbMuseeDomaineCheckBox;
    private JLabel nbMuseeRegion;
    private CheckBox nbMuseeRegionCheckBox;
    private JLabel nbMuseeDepartement;
    private CheckBox nbMuseeDepartementCheckBox;
    private JLabel graphiques;
    private CheckBox graphiquesCheckBox;
    private JLabel listeMusee;
    private CheckBox listeMuseeCheckBox;

    public PanelConfigParametre() {
        setLayout(new GridLayout(0, 2, 0, 4));
        setPreferredSize(new Dimension(240, 180)); // Réduction plus importante de la hauteur pour rendre le panneau plus petit verticalement
        
        contenuPanel();
        setVisible(true);
    }

    public void contenuPanel() {
        // Initialisation du panneau de recherche de l'âge des musées
        ageMusee = new JLabel("  Âge des musées :");
        add(ageMusee);
        ageMuseeCheckBox = new CheckBox(20, UIManagerConfigurateur.getCouleurElements(),
                UIManagerConfigurateur.getCouleurBackground3(), UIManagerConfigurateur.getCouleurBackground1());
        add(ageMuseeCheckBox);

        // Initialisation du panneau de Nombre de musées par domaine
        nbMuseeDomaine = new JLabel("  Nombre de musées par domaine :");
        add(nbMuseeDomaine);
        nbMuseeDomaineCheckBox = new CheckBox(20, UIManagerConfigurateur.getCouleurElements(),
                UIManagerConfigurateur.getCouleurBackground3(), UIManagerConfigurateur.getCouleurBackground1());
        add(nbMuseeDomaineCheckBox);

        // Initialisation du panneau de Nombre de musées par région
        nbMuseeRegion = new JLabel("  Nombre de musées par région :");
        add(nbMuseeRegion);
        nbMuseeRegionCheckBox = new CheckBox(20, UIManagerConfigurateur.getCouleurElements(),
                UIManagerConfigurateur.getCouleurBackground3(), UIManagerConfigurateur.getCouleurBackground1());
        add(nbMuseeRegionCheckBox);

        // Initialisation du panneau de Nombre de musées par département
        nbMuseeDepartement = new JLabel("  Nombre de musées par département :");
        add(nbMuseeDepartement);
        nbMuseeDepartementCheckBox = new CheckBox(20, UIManagerConfigurateur.getCouleurElements(),
                UIManagerConfigurateur.getCouleurBackground3(), UIManagerConfigurateur.getCouleurBackground1());
        add(nbMuseeDepartementCheckBox);

        // Initialisation du panneau des Graphes
        graphiques = new JLabel("  Graphique :");
        add(graphiques);
        graphiquesCheckBox = new CheckBox(20, UIManagerConfigurateur.getCouleurElements(),
                UIManagerConfigurateur.getCouleurBackground3(), UIManagerConfigurateur.getCouleurBackground1());
        add(graphiquesCheckBox);

        // Initialisation du panneau de Liste Musées Détaillé
        listeMusee = new JLabel("  Liste détaillées (Nom, URL) :");
        add(listeMusee);
        listeMuseeCheckBox = new CheckBox(20, UIManagerConfigurateur.getCouleurElements(),
                UIManagerConfigurateur.getCouleurBackground3(), UIManagerConfigurateur.getCouleurBackground1());
        add(listeMuseeCheckBox);
    }

    // Ajout des getters pour checkbox
    public CheckBox getAgeMuseeCheckBox() {
        return ageMuseeCheckBox;
    }

    public CheckBox getNbMuseeDomaineCheckBox() {
        return nbMuseeDomaineCheckBox;
    }

    public CheckBox getNbMuseeRegionCheckBox() {
        return nbMuseeRegionCheckBox;
    }

    public CheckBox getNbMuseeDepartementCheckBox() {
        return nbMuseeDepartementCheckBox;
    }

    public CheckBox getGraphiquesCheckBox() {
        return graphiquesCheckBox;
    }

    public CheckBox getListeMuseeCheckBox() {
        return listeMuseeCheckBox;
    }

}


