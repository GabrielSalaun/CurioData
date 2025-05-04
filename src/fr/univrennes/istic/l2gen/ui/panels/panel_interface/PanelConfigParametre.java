package src.fr.univrennes.istic.l2gen.ui.panels.panel_interface;

import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.Dimension;
import java.awt.GridLayout;
import src.fr.univrennes.istic.l2gen.ui.components.CheckBox;
import src.fr.univrennes.istic.l2gen.utilis.UIManagerConfigurateur;

/**
 * La classe {@code PanelConfigParametre} représente un panneau de configuration des paramètres
 * pour la génération d'un rapport personnalisé.
 * <p>
 * Ce panneau inclut des options pour sélectionner les statistiques à afficher
 * dans le rapport, telles que l'âge des musées, le nombre de musées par
 * domaine, région, département, ainsi que des graphiques et une liste détaillée
 * des musées.
 * </p>
 *
 * @author CurioData
 */
public class PanelConfigParametre extends JPanel {

    /**
     * Label pour l'âge des musées.
     */
    private JLabel ageMusee;

    /**
     * Case à cocher pour l'âge des musées.
     */
    private CheckBox ageMuseeCheckBox;

    /**
     * Label pour le nombre de musées par domaine.
     */
    private JLabel nbMuseeDomaine;

    /**
     * Case à cocher pour le nombre de musées par domaine.
     */
    private CheckBox nbMuseeDomaineCheckBox;

    /**
     * Label pour le nombre de musées par région.
     */
    private JLabel nbMuseeRegion;

    /**
     * Case à cocher pour le nombre de musées par région.
     */
    private CheckBox nbMuseeRegionCheckBox;

    /**
     * Label pour le nombre de musées par département.
     */
    private JLabel nbMuseeDepartement;

    /**
     * Case à cocher pour le nombre de musées par département.
     */
    private CheckBox nbMuseeDepartementCheckBox;

    /**
     * Label pour les graphiques.
     */
    private JLabel graphiques;

    /**
     * Case à cocher pour les graphiques.
     */
    private CheckBox graphiquesCheckBox;

    /**
     * Label pour la liste détaillée des musées.
     */
    private JLabel listeMusee;

    /**
     * Case à cocher pour la liste détaillée des musées.
     */
    private CheckBox listeMuseeCheckBox;

    /**
     * Constructeur de la classe {@code PanelConfigParametre}.
     * <p>
     * Initialise le panneau avec une disposition en grille,
     * et appelle la méthode {@code contenuPanel()} pour ajouter les composants.
     * </p>
     */
    public PanelConfigParametre() {
        setLayout(new GridLayout(0, 2, 0, 4));
        setPreferredSize(new Dimension(240, 180));
        contenuPanel();
        setVisible(true);
    }

    /**
     * Méthode permettant d'ajouter les composants au panneau.
     * <p>
     * Ajoute des labels et des cases à cocher pour chaque option de statistiques.
     * </p>
     */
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

    /**
     * Retourne la case à cocher pour l'âge des musées.
     *
     * @return La case à cocher pour l'âge des musées.
     */
    public CheckBox getAgeMuseeCheckBox() {
        return ageMuseeCheckBox;
    }

    /**
     * Retourne la case à cocher pour le nombre de musées par domaine.
     *
     * @return La case à cocher pour le nombre de musées par domaine.
     */
    public CheckBox getNbMuseeDomaineCheckBox() {
        return nbMuseeDomaineCheckBox;
    }

    /**
     * Retourne la case à cocher pour le nombre de musées par région.
     *
     * @return La case à cocher pour le nombre de musées par région.
     */
    public CheckBox getNbMuseeRegionCheckBox() {
        return nbMuseeRegionCheckBox;
    }

    /**
     * Retourne la case à cocher pour le nombre de musées par département.
     *
     * @return La case à cocher pour le nombre de musées par département.
     */
    public CheckBox getNbMuseeDepartementCheckBox() {
        return nbMuseeDepartementCheckBox;
    }

    /**
     * Retourne la case à cocher pour les graphiques.
     *
     * @return La case à cocher pour les graphiques.
     */
    public CheckBox getGraphiquesCheckBox() {
        return graphiquesCheckBox;
    }

    /**
     * Retourne la case à cocher pour la liste détaillée des musées.
     *
     * @return La case à cocher pour la liste détaillée des musées.
     */
    public CheckBox getListeMuseeCheckBox() {
        return listeMuseeCheckBox;
    }
}
