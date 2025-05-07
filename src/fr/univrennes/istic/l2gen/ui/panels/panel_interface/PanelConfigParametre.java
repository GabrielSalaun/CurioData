package src.fr.univrennes.istic.l2gen.ui.panels.panel_interface;

import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.Dimension;
import java.awt.GridLayout;
import src.fr.univrennes.istic.l2gen.ui.components.CheckBox;
import src.fr.univrennes.istic.l2gen.utilis.UIManagerConfigurateur;

/**
 * La classe {@code PanelConfigParametre} représente un panneau de configuration
 * des paramètres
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
     * Label pour le graphique Domaine.
     */
    private JLabel graphiqueDomaine;

    /**
     * Case à cocher pour le graphique Domaine.
     */
    private CheckBox graphiqueDomaineCheckBox;

    /**
     * Label pour le graphique Critere.
     */
    private JLabel graphiqueCritere;

    /**
     * Case à cocher pour le graphique Critere.
     */
    private CheckBox graphiqueCritereCheckBox;

    /**
     * Label pour le graphique Age.
     */
    private JLabel graphiqueAge;

    /**
     * Case à cocher pour le graphique Age.
     */
    private CheckBox graphiqueAgeCheckBox;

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
        // Définit la disposition du panneau en utilisant GridLayout avec 2 colonnes et
        // un espacement vertical de 4
        setLayout(new GridLayout(0, 2, 0, 4));
        // Définit la taille préférée du panneau
        setPreferredSize(new Dimension(240, 180));
        // Appelle la méthode pour ajouter les composants au panneau
        contenuConfigPanel();
        // Rend le panneau visible
        setVisible(true);
    }

    /**
     * Méthode permettant d'ajouter les composants au panneau.
     * <p>
     * Ajoute des labels et des cases à cocher pour chaque option de statistiques.
     * </p>
     */
    public void contenuConfigPanel() {
        // Initialisation du label pour l'âge des musées
        ageMusee = new JLabel("  Âge des musées :");
        // Ajout du label au panneau
        add(ageMusee);

        // Initialisation de la case à cocher pour l'âge des musées avec des couleurs
        // personnalisées
        ageMuseeCheckBox = new CheckBox(20, UIManagerConfigurateur.getCouleurElements(),
                UIManagerConfigurateur.getCouleurBackground3(), UIManagerConfigurateur.getCouleurBackground1());
        // Ajout de la case à cocher au panneau
        add(ageMuseeCheckBox);

        // Initialisation du label pour le nombre de musées par domaine
        nbMuseeDomaine = new JLabel("  Nombre de musées par domaine :");
        // Ajout du label au panneau
        add(nbMuseeDomaine);

        // Initialisation de la case à cocher pour le nombre de musées par domaine avec
        // des couleurs personnalisées
        nbMuseeDomaineCheckBox = new CheckBox(20, UIManagerConfigurateur.getCouleurElements(),
                UIManagerConfigurateur.getCouleurBackground3(), UIManagerConfigurateur.getCouleurBackground1());
        // Ajout de la case à cocher au panneau
        add(nbMuseeDomaineCheckBox);

        // Initialisation du label pour le nombre de musées par région
        nbMuseeRegion = new JLabel("  Nombre de musées par région :");
        // Ajout du label au panneau
        add(nbMuseeRegion);

        // Initialisation de la case à cocher pour le nombre de musées par région avec
        // des couleurs personnalisées
        nbMuseeRegionCheckBox = new CheckBox(20, UIManagerConfigurateur.getCouleurElements(),
                UIManagerConfigurateur.getCouleurBackground3(), UIManagerConfigurateur.getCouleurBackground1());
        // Ajout de la case à cocher au panneau
        add(nbMuseeRegionCheckBox);

        // Initialisation du label pour le nombre de musées par département
        nbMuseeDepartement = new JLabel("  Nombre de musées par département :");
        // Ajout du label au panneau
        add(nbMuseeDepartement);

        // Initialisation de la case à cocher pour le nombre de musées par département
        // avec des couleurs personnalisées
        nbMuseeDepartementCheckBox = new CheckBox(20, UIManagerConfigurateur.getCouleurElements(),
                UIManagerConfigurateur.getCouleurBackground3(), UIManagerConfigurateur.getCouleurBackground1());
        // Ajout de la case à cocher au panneau
        add(nbMuseeDepartementCheckBox);

        // Initialisation des labels pour les graphiques
        graphiqueDomaine = new JLabel("  Graphique Domaines:");
        graphiqueCritere = new JLabel("  Graphique Critères:");
        graphiqueAge = new JLabel("  Graphique Ages :");

        // Initialisation des cases à cocher pour les graphiques avec des couleurs
        // personnalisées
        graphiqueDomaineCheckBox = new CheckBox(20, UIManagerConfigurateur.getCouleurElements(),
                UIManagerConfigurateur.getCouleurBackground3(), UIManagerConfigurateur.getCouleurBackground1());
        graphiqueCritereCheckBox = new CheckBox(20, UIManagerConfigurateur.getCouleurElements(),
                UIManagerConfigurateur.getCouleurBackground3(), UIManagerConfigurateur.getCouleurBackground1());
        graphiqueAgeCheckBox = new CheckBox(20, UIManagerConfigurateur.getCouleurElements(),
                UIManagerConfigurateur.getCouleurBackground3(), UIManagerConfigurateur.getCouleurBackground1());

        // Ajout des cases et de leurs label au panneu
        add(graphiqueDomaine);
        add(graphiqueDomaineCheckBox);

        add(graphiqueCritere);
        add(graphiqueCritereCheckBox);

        add(graphiqueAge);
        add(graphiqueAgeCheckBox);

        // Initialisation du label pour la liste détaillée des musées
        listeMusee = new JLabel("  Liste détaillées (Nom, URL) :");
        // Ajout du label au panneau
        add(listeMusee);

        // Initialisation de la case à cocher pour la liste détaillée des musées avec
        // des couleurs personnalisées
        listeMuseeCheckBox = new CheckBox(20, UIManagerConfigurateur.getCouleurElements(),
                UIManagerConfigurateur.getCouleurBackground3(), UIManagerConfigurateur.getCouleurBackground1());
        // Ajout de la case à cocher au panneau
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
     * Retourne la case à cocher pour le graphique Domaine.
     *
     * @return La case à cocher pour le graphique Domaine.
     */
    public CheckBox getGraphiqueDomaineCheckBox() {
        return graphiqueDomaineCheckBox;
    }

    /**
     * Retourne la case à cocher pour le graphique Critere.
     *
     * @return La case à cocher pour le graphique Critere.
     */
    public CheckBox getGraphiqueCritereCheckBox() {
        return graphiqueCritereCheckBox;
    }

    /**
     * Retourne la case à cocher pour le graphique Age.
     *
     * @return La case à cocher pour le graphique Age.
     */
    public CheckBox getGraphiqueAgeCheckBox() {
        return graphiqueAgeCheckBox;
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
