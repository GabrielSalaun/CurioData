package src.fr.univrennes.istic.l2gen.ui.windows;

import java.awt.Color;
import java.awt.Font;
import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import src.fr.univrennes.istic.l2gen.service.gestion.Traitements;
import src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelDescription;
import src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelFinition;
import src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelRecherche;
import src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelResultat;
import src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelTypeGraphique;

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
    private static PanelTypeGraphique panelTypeGraphique;

    /**
     * Panneau de finition pour le rafraîchissement des résultats.
     */
    private PanelFinition panelRapport;

    /**
     * Panneau de description pour afficher les détails des résultats.
     */
    private PanelDescription panelDescription;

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
    public static Color couleurBackground1 = new Color(184, 216, 216);

    /**
     * Couleur de fond 2 pour le panneau de gauche.
     */
    public static Color couleurBackground2 = new Color(122, 158, 159);

    /**
     * Couleur de fond 3 pour le panneau de gauche.
     */
    public static Color couleurBackground3 = new Color(106, 133, 138);

    /**
     * Couleur des éléments de l'interface utilisateur.
     */
    public static Color couleurElements = new Color(79, 99, 103);

    /**
     * Couleur rouge allant avec la palette de couleur
     */
    public static Color couleurRouge = new Color(254, 95, 85);

    /**
     * Font pour les titres
     */
    public static Font titresFonts = new Font("Arial", Font.PLAIN, 20);

    /**
     * Font pour le corps de texte
     */
    public static Font corpsFonts = new Font("Arial", Font.PLAIN, 12);
    /**
     * Fenêtre principale de l'application.
     */
    private JFrame frame;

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

    }

    public void initialisation() {
        lancerPanels();
        lancerFrame();
        panelDroit.setJFrame(frame);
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
    public static PanelTypeGraphique getPanelTypeGraphique() {
        return panelTypeGraphique;
    }

    /**
     * Récupère le panneau de type description.
     *
     * @return {@code PanelTypeGraphique} le panneau de type graphique
     */
    public PanelDescription getPanelDescription() {
        return panelDescription;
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

        // Spécifier la position et la taille du JPanel
        panelGauche.setBounds(0, 0, 360, 720);
        panelDroit.setBounds(360, 0, 820, 720);

        // Définir la couleur de fond du JPanel
        panelGauche.setBackground(couleurBackground2);
        panelDroit.setBackground(couleurBackground1);

        JLabel titre = new JLabel("Critères : ", JLabel.CENTER); // JLabel titre au centre
        titre.setForeground(Color.BLACK);
        titre.setFont(titresFonts);
        panelGauche.add(titre); // Ajout du titre à la ligne supérieure du panneau

        // Composants du panneau de recherche
        panelRecherche = new PanelRecherche(donnees);
        panelGauche.add(panelRecherche);

        // Composants du panneau de type graphique
        panelTypeGraphique = new PanelTypeGraphique();
        panelGauche.add(panelTypeGraphique);

        // Composants du panneau de description
        panelDescription = new PanelDescription();
        panelGauche.add(panelDescription);
        panelDescription.setTraitement(donnees);

        // Ajouter l'objet description dans les autres objets pour récupérer les choix
        // utilisateurs
        panelTypeGraphique.getPanelDesc(panelDescription);
        panelRecherche.getPanelDesc(panelDescription);

        // Composants du panneau de rafraîchissement
        panelRapport = new PanelFinition(panelDroit);
        panelGauche.add(panelRapport);

        donnees.setPanelDescription(panelDescription);

        panelRapport.setDonnees(donnees);
    }

    /**
     * Lance la fenêtre principale de l'application.
     * <p>
     * Configure et affiche la fenêtre principale avec les panneaux.
     * </p>
     */
    public void lancerFrame() {
        frame = new JFrame("Application Musée");
        frame.setLayout(null);

        // Ajouter les panneaux à la fenêtre
        frame.add(panelGauche, BorderLayout.WEST);
        frame.add(panelDroit, BorderLayout.CENTER);

        // Configurer et afficher la fenêtre
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1180, 720);
        frame.setResizable(true);
        frame.setVisible(true);
    }

    public void setTraitement(Traitements traitement) {
        this.donnees = traitement;
    }
}
