package src.fr.univrennes.istic.l2gen.ressource;

import java.awt.*;
import javax.swing.JFrame;
import javax.swing.JPanel;
import src.fr.univrennes.istic.l2gen.musee.Traitements;

/**
 * Regrouper les Panels pour créer un application
 */
public class InterfaceUtilisateur extends JPanel {
    private PanelRecherche panelRecherche;
    private PanelTypeGraphique panelTypeGraphique;
    private PanelDescription panelDescription;
    private JPanel panelG;
    private PanelResultat panelD;
    private Color resultBackground;
    private Color background;
    private Traitements donnees;

    /**
     * Création de l'interface de l'application
     * - Création des panneaux
     * - Spécification de la position et de la taille des panneaux
     * - Spécification de la couleur d'arrière-plan des panneaux
     * - Ajout des panneaux au frame
     * - Configuration et affichage du frame
     */
    public InterfaceUtilisateur() {
        resultBackground = new Color(107, 114, 142);
        background = new Color(80, 87, 122);
        // Color components = new Color(71, 78, 104);

        donnees = new Traitements();
        donnees.initialisation();

        lancerPanels();
        lancerFrame();
    }

    //###########################################################################################################//
    // Getter pour les tests                                                                                     //
    //###########################################################################################################//

    /**
     * Récupérer le panel de gauche.
     * 
     * @return {@code JPanel} le panel de gauche
     */
    public JPanel getPanelG() {
        return panelG; // retourne le panel de gauche
    }

    /**
     * Récupérer le panel de droite.
     * 
     * @return {@code PanelResultat} le panel de droite
     */
    public PanelResultat getPanelD() {
        return panelD; // retourne le panel de droite
    }

    /**
     * Récupérer le panel de recherche.
     * 
     * @return {@code PanelRecherche} le panel de recherche
     */
    public PanelRecherche getPanelRecherche() {
        return panelRecherche; // retourne le panel de recherche
    }

    /**
     * Récupérer le panel de description.
     * 
     * @return {@code PanelDescription} le panel de description
     */
    public PanelTypeGraphique getPanelTypeGraphique() {
        return panelTypeGraphique; // retourne le panel de type graphique
    }

    //###########################################################################################################//
    // Méthode pour la Frame principale de l'interface graphique                                                 //
    //###########################################################################################################//

    public void lancerPanels() {
        // Créer les panneaux
        panelG = new JPanel();
        panelD = new PanelResultat(resultBackground);
        JPanel panelRapport = new JPanel();

        // Faire en sorte que les elements du panel gauche se supperposent
        // panelG.setLayout();

        // Spécifier la position et la taille du JPanel
        panelG.setBounds(0, 0, 360, 680); // 40 pixels de moins en hauteur pour bien afficher le menu de selection.
        panelD.setBounds(360, 0, 713, 681); // 39 pixels de moins en hauteur et 7 pixels de moins en largeur pour bien
                                            // afficher la bar de scroll du bas et de droite.

        // Spécifier la couleur d'arrière-plan du JPanel
        panelG.setBackground(background);
        panelD.setBackground(resultBackground);

        panelRecherche = new PanelRecherche();
        panelRecherche.initialisationPanel();

        // recuperation des donnees du fichier csv dans le panel recherche, puis son
        // actualisation
        panelRecherche.setThemes(donnees.getThem());
        panelRecherche.setDepartements(donnees.getDepartements());
        panelRecherche.setRegions(donnees.getRegions());
        panelRecherche.actualiseJcombobox();
        // Mettre en place les actions listeners apres initialisation complète du panel
        // recherche
        panelRecherche.setActionListener();

        panelG.add(panelRecherche);
        // Composants panel type graphique
        panelTypeGraphique = new PanelTypeGraphique();
        panelG.add(panelTypeGraphique);

        // Composants panel rapport
        panelRapport = new PanelRapport(panelD);
        panelG.add(panelRapport);

        panelDescription = new PanelDescription();
        panelG.add(panelDescription);

        // Ajouter l'objet description dans les autres objets pour récuperer les choix
        // utilisateurs
        panelTypeGraphique.getPanelDesc(panelDescription);
        panelRecherche.getPanelDesc(panelDescription);

    }

    public void lancerFrame() {
        JFrame frame = new JFrame("Application Musée");
        frame.setLayout(null);

        // Ajouter les panneaux au frame
        frame.add(panelG, BorderLayout.WEST);
        frame.add(panelD, BorderLayout.CENTER);

        // Configurer et afficher le frame
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1080, 720);
        frame.setResizable(false); // Empeche le redimensionnement de la fenetre.
        frame.setVisible(true);
    }

    /**
     * Lancement de l'application
     */
    public static void main(String[] args) {
        new InterfaceUtilisateur();
    }

}
