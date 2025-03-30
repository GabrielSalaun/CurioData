package src.fr.univrennes.istic.l2gen.ressource;

import java.awt.*;
import javax.swing.JFrame;
import javax.swing.JPanel;
import src.fr.univrennes.istic.l2gen.musee.Traitements;

/**
 * La classe {@code InterfaceUtilisateur}.
 * <p>
 * Cette classe regroupe les panneaux pour créer l'interface utilisateur de
 * l'application.
 * Elle gère la création, le positionnement et la configuration des panneaux et
 * de la fenêtre principale.
 * </p>
 *
 * @author Groupe A
 */
public class InterfaceUtilisateur extends JPanel {

    /**
     * Panneau de recherche pour la sélection des critères de recherche.
     */
    private PanelRecherche panelRecherche;

    /**
     * Panneau de type graphique pour la sélection du type de graphique à afficher.
     */
    private PanelTypeGraphique panelTypeGraphique;

    /**
     * Panneau de gauche contenant les panneaux de recherche, type graphique et
     * description.
     */
    private JPanel panelGauche;

    /**
     * Panneau de droite pour l'affichage des résultats et des diagrammes.
     */
    private PanelResultat panelDroit;

    /**
     * Couleur de fond 1 pour le panneau de droite.
     */
    private Color couleurBackground1;

    /**
     * Couleur de fond 2 pour le panneau de gauche.
     */
    private Color couleurBackground2;

    /**
     * Instance de la classe Traitements pour gérer les données et les traitements
     * associés.
     * <p>
     * Cette instance est utilisée pour initialiser les données et gérer les
     * interactions entre les panneaux.
     * </p>
     */
    private Traitements donnees;

    /**
     * Constructeur de l'interface utilisateur de l'application.
     * <p>
     * Crée les panneaux, spécifie leurs positions et tailles, définit leurs
     * couleurs de fond,
     * les ajoute à la fenêtre principale, et configure et affiche cette fenêtre.
     * </p>
     */
    public InterfaceUtilisateur() {
        couleurBackground1 = new Color(107, 114, 142);
        couleurBackground2 = new Color(80, 87, 122);

        donnees = new Traitements();
        donnees.initialisation();

        lancerPanels();
        lancerFrame();
    }

    // ###########################################################################################################//
    // Getters pour les tests //
    // ###########################################################################################################//

    /**
     * Récupère le panneau de gauche.
     *
     * @return {@code JPanel} le panneau de gauche
     */
    public JPanel getPanelGauche() {
        return panelGauche;
    }

    /**
     * Récupère le panneau de droite.
     *
     * @return {@code PanelResultat} le panneau de droite
     */
    public PanelResultat getPanelDroit() {
        return panelDroit;
    }

    /**
     * Récupère le panneau de recherche.
     *
     * @return {@code PanelRecherche} le panneau de recherche
     */
    public PanelRecherche getPanelRecherche() {
        return panelRecherche;
    }

    /**
     * Récupère le panneau de type graphique.
     *
     * @return {@code PanelTypeGraphique} le panneau de type graphique
     */
    public PanelTypeGraphique getPanelTypeGraphique() {
        return panelTypeGraphique;
    }

    // ###########################################################################################################//
    // Méthode pour la fenêtre principale de l'interface graphique //
    // ###########################################################################################################//

    /**
     * Initialise et configure les panneaux.
     * <p>
     * Crée les panneaux, définit leurs positions et tailles, et les ajoute à la
     * fenêtre principale.
     * </p>
     */
    public void lancerPanels() {
        // Créer les panneaux
        panelGauche = new JPanel();
        panelDroit = new PanelResultat(couleurBackground1);
        JPanel panelRapport = new JPanel();

        // Spécifier la position et la taille du JPanel
        panelGauche.setBounds(0, 0, 360, 680);
        panelDroit.setBounds(360, 0, 713, 681);

        // Définir la couleur de fond du JPanel
        panelGauche.setBackground(couleurBackground2);
        panelDroit.setBackground(couleurBackground1);

        panelRecherche = new PanelRecherche(donnees);
        panelGauche.add(panelRecherche);

        // Composants du panneau de type graphique
        panelTypeGraphique = new PanelTypeGraphique();
        panelGauche.add(panelTypeGraphique);

        PanelDescription panelDescription = new PanelDescription();
        panelGauche.add(panelDescription);
        panelDescription.setTraitement(donnees);

        // Ajouter l'objet description dans les autres objets pour récupérer les choix
        // utilisateurs
        panelTypeGraphique.getPanelDesc(panelDescription);
        panelRecherche.getPanelDesc(panelDescription);

        // Composants du panneau de rafraîchissement
        panelRapport = new PanelRafraichir(panelDroit);
        panelGauche.add(panelRapport);

        donnees.setPanelDescription(panelDescription); // Lier l'objet panel description a l'objet traitement pour être
                                                       // en capacité de recuperer les données selectionnées par
                                                       // l'utilisateur
    }

    /**
     * Lance la fenêtre principale de l'application.
     * <p>
     * Configure et affiche la fenêtre principale avec les panneaux.
     * </p>
     */
    public void lancerFrame() {
        JFrame frame = new JFrame("Application Musée");
        frame.setLayout(null);

        // Ajouter les panneaux à la fenêtre
        frame.add(panelGauche, BorderLayout.WEST);
        frame.add(panelDroit, BorderLayout.CENTER);

        // Configurer et afficher la fenêtre
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1080, 720);
        frame.setResizable(false);
        frame.setVisible(true);
    }

    /**
     * Lance l'application.
     *
     * @param args Arguments de la ligne de commande.
     */
    public static void main(String[] args) { // TODO : à supprimer
        new InterfaceUtilisateur();
    }
}
