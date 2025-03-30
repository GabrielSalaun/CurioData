package src.fr.univrennes.istic.l2gen.ressource;

import java.awt.*;
import javax.swing.JFrame;
import javax.swing.JPanel;
import src.fr.univrennes.istic.l2gen.musee.Traitements;

/**
 * La classe {@code InterfaceUtilisateur}.
 * <p>
 * Cette classe regroupe les panneaux pour créer l'interface utilisateur de l'application.
 * Elle gère la création, le positionnement et la configuration des panneaux et de la fenêtre principale.
 * </p>
 *
 * @author Groupe A
 */
public class InterfaceUtilisateur extends JPanel {
    private PanelRecherche panelRecherche;
    private PanelTypeGraphique panelTypeGraphique;
    private PanelDescription panelDescription;
    private JPanel panelGauche;
    private PanelResultat panelDroit;
    private Color resultBackground;
    private Color background;
    private Traitements donnees;

    /**
     * Constructeur de l'interface utilisateur de l'application.
     * <p>
     * Crée les panneaux, spécifie leurs positions et tailles, définit leurs couleurs de fond,
     * les ajoute à la fenêtre principale, et configure et affiche cette fenêtre.
     * </p>
     */
    public InterfaceUtilisateur() {
        resultBackground = new Color(107, 114, 142);
        background = new Color(80, 87, 122);

        donnees = new Traitements();
        donnees.initialisation();

        lancerPanels();
        lancerFrame();
    }

    //###########################################################################################################//
    // Getters pour les tests                                                                                    //
    //###########################################################################################################//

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

    //###########################################################################################################//
    // Méthode pour la fenêtre principale de l'interface graphique                                               //
    //###########################################################################################################//

    /**
     * Initialise et configure les panneaux.
     * <p>
     * Crée les panneaux, définit leurs positions et tailles, et les ajoute à la fenêtre principale.
     * </p>
     */
    public void lancerPanels() {
        // Créer les panneaux
        panelGauche = new JPanel();
        panelDroit = new PanelResultat(resultBackground);
        JPanel panelRapport = new JPanel();

        // Spécifier la position et la taille du JPanel
        panelGauche.setBounds(0, 0, 360, 680);
        panelDroit.setBounds(360, 0, 713, 681);

        // Définir la couleur de fond du JPanel
        panelGauche.setBackground(background);
        panelDroit.setBackground(resultBackground);

        panelRecherche = new PanelRecherche();
        panelRecherche.initialisationPanel();

        // Récupération des données du fichier CSV dans le panneau de recherche et mise à jour
        panelRecherche.setThemes(donnees.getTheme());
        panelRecherche.setDepartements(donnees.getDepartements());
        panelRecherche.setRegions(donnees.getRegions());
        panelRecherche.actualiseJcombobox();

        // Mettre en place les écouteurs d'actions après l'initialisation complète du panneau de recherche
        panelRecherche.setActionListener();

        panelGauche.add(panelRecherche);

        // Composants du panneau de type graphique
        panelTypeGraphique = new PanelTypeGraphique();
        panelGauche.add(panelTypeGraphique);

        

        panelDescription = new PanelDescription();
        panelGauche.add(panelDescription);
        panelDescription.setTraitement(donnees);

        // Ajouter l'objet description dans les autres objets pour récupérer les choix utilisateurs
        panelTypeGraphique.getPanelDesc(panelDescription);
        panelRecherche.getPanelDesc(panelDescription);

        // Composants du panneau de rapport
        panelRapport = new PanelRapport(panelDroit);
        panelGauche.add(panelRapport);

        donnees.setPanelDescription(panelDescription); // Lier l'objet panel description a l'objet traitement pour être en capacité de recuperer les données selectionnées par l'utilisateur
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
