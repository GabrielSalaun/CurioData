package src.fr.univrennes.istic.l2gen.ui.windows;

import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.WindowConstants;
import java.awt.Image;
import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.List;

import src.fr.univrennes.istic.l2gen.service.gestion.Traitements;
import src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelDescription;
import src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelFinition;
import src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelRecherche;
import src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelRechercheCriteres;
import src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelResultat;
import src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelTypeGraphique;
import src.fr.univrennes.istic.l2gen.utilis.UIManagerConfigurateur;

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
    private static PanelDescription panelDescription;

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

    private PanelRechercheCriteres barreRecherche;

    /**
     * Constructeur de l'interface utilisateur de l'application.
     * <p>
     * Crée les panneaux, spécifie leurs positions et tailles, définit leurs
     * couleurs de fond,
     * les ajoute à la fenêtre principale, et configure et affiche cette fenêtre.
     * </p>
     */
    public InterfaceUtilisateur() {
        UIManagerConfigurateur.configurerUI();
    }

    public void initialisation() {

        List<String> temp = new ArrayList<>();

        temp.addAll(donnees.getDomaineThematique());
        temp.addAll(donnees.getRegions());
        temp.addAll(donnees.getDepartements());

        barreRecherche = new PanelRechercheCriteres(temp);

        // Configurer l'interface utilisateur
        lancerPanels();
        lancerFrame();
        panelDroit.setJFrame(frame);
        panelDescription.setJFrame(frame);
    }

    // ###########################################################################################################//
    // Getters pour les tests //
    // ###########################################################################################################//

    /**
     * Récupère le panneau de gauche.
     * <p>
     * renvoie le panneau de gauche qui contient les panneaux de recherche
     * et de type graphique.
     * </p>
     *
     * @return {@code JPanel} le panneau de gauche
     */
    public JPanel getPanelGauche() {
        return panelGauche;
    }

    /**
     * Récupère le panneau de droite.
     * <p>
     * renvoie le panneau de droite qui contient le panneau de résultat.
     * (donc les diagrammes)
     * </p>
     *
     * @return {@code PanelResultat} le panneau de droite
     */
    public PanelResultat getPanelDroit() {
        return panelDroit;
    }

    /**
     * Récupère le panneau de recherche.
     * <p>
     * renvoie le panneau de recherche qui contient les critères de recherche.
     * </p>
     *
     * @return {@code PanelRecherche} le panneau de recherche
     */
    public PanelRecherche getPanelRecherche() {
        return panelRecherche;
    }

    /**
     * Récupère le panneau de type graphique.
     * <p>
     * renvoie le panneau de type graphique qui contient les options de
     * représentation graphique.
     * </p>
     *
     * @return {@code PanelTypeGraphique} le panneau de type graphique
     */
    public static PanelTypeGraphique getPanelTypeGraphique() {
        return panelTypeGraphique;
    }

    /**
     * Récupère le panneau de type description.
     * <p>
     * renvoie le panneau de type description qui rappelle les
     * critères de recherche et les options de recherche.
     * </p>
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
        panelDroit = new PanelResultat(UIManagerConfigurateur.getCouleurBackground1());

        JLabel titre = new JLabel("Critères : ", JLabel.CENTER); // JLabel titre au centre
        titre.setFont(UIManagerConfigurateur.getTitreFont()); // Définir la police du titre

        // Composants du panneau de recherche
        panelRecherche = new PanelRecherche(donnees);
        // Composants du panneau de type graphique
        panelTypeGraphique = new PanelTypeGraphique();
        // Composants du panneau de description
        panelDescription = new PanelDescription();
        // Composants du panneau de rafraîchissement
        panelRapport = new PanelFinition(panelDroit);

        // Spécifier la position et la taille du JPanel
        panelGauche.setBounds(0, 0, 360, 720);
        panelDroit.setBounds(360, 0, 820, 720);

        // Définir la couleur de fond du JPanel
        panelDroit.setBackground(UIManagerConfigurateur.getCouleurBackground1());
        panelGauche.setBackground(UIManagerConfigurateur.getCouleurBackground2());

        panelGauche.add(barreRecherche, JPanel.CENTER_ALIGNMENT);
        panelGauche.add(titre); // Ajout du titre à la ligne supérieure du panneau
        panelGauche.add(panelRecherche);
        panelGauche.add(panelTypeGraphique);
        panelGauche.add(panelDescription);
        panelGauche.add(panelRapport);

        // Ajouter les données dans les autres objets
        panelRapport.setDonnees(donnees);
        panelDescription.setTraitement(donnees);
        barreRecherche.setDonnees(donnees);

        // Ajouter l'objet description dans les autres objets pour récupérer les choix
        // utilisateurs
        panelTypeGraphique.getPanelDesc(panelDescription);
        panelRecherche.getPanelDesc(panelDescription);
        barreRecherche.setPanelDesc(panelDescription);
    }

    /**
     * Lance la fenêtre principale de l'application.
     * <p>
     * Configure et affiche la fenêtre principale avec les panneaux.
     * </p>
     */
    public void lancerFrame() {
        frame = new JFrame(UIManagerConfigurateur.getApplicationNom());
        frame.setLayout(null);

        // Ajouter les panneaux à la fenêtre
        frame.add(panelGauche, BorderLayout.WEST);
        frame.add(panelDroit, BorderLayout.CENTER);

        // Configurer et afficher la fenêtre
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setSize(UIManagerConfigurateur.getApplicationWidth(), UIManagerConfigurateur.getApplicationHeight());
        frame.setLocationRelativeTo(null); // Centrer la fenêtre sur l'écran

        // Chargement de l’icône
        Image icone = Toolkit.getDefaultToolkit().getImage(UIManagerConfigurateur.getCheminIcone());
        frame.setIconImage(icone); // Définir l'icône de la fenêtre

        frame.setVisible(true);
        frame.setResizable(false); // Bloquer le plein écran
    }

    /**
     * Setter pour l'objet {@code Traitements}.
     * </p>
     * Cette méthode permet d'associer un objet {@code Traitements} à cette
     * instance de l'interface utilisateur.
     * </p>
     *
     * @param traitement l'objet {@code Traitements} à associer à cette instance.
     */
    public void setTraitement(Traitements traitement) {
        this.donnees = traitement;
    }

    public static void quitterFenetreDroit() {
        if (panelDescription.panelDroitActif()) {
            panelDescription.quitter();
        }
        if (PanelResultat.panelDroitActif()) {
            PanelResultat.quitter();
        }
    }
}
