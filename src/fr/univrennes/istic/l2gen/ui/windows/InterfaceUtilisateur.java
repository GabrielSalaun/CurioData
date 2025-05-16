package src.fr.univrennes.istic.l2gen.ui.windows;

import java.awt.BorderLayout;
import java.awt.Desktop;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.WindowConstants;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import src.fr.univrennes.istic.l2gen.constants.Propriete;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurCritique;
import src.fr.univrennes.istic.l2gen.service.gestion.Traitements;
import src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelDescription;
import src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelFinition;
import src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelRecherche;
import src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelBarreRecherche;
import src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelResultat;
import src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelTypeGraphique;
import src.fr.univrennes.istic.l2gen.utilis.UIManagerConfigurateur;

/**
 * La classe {@code InterfaceUtilisateur} est responsable de la création et de
 * la gestion de l'interface utilisateur de l'application. Elle regroupe
 * plusieurs panneaux (ou composants) nécessaires à l'affichage de l'interface
 * et gère leur positionnement, leur configuration ainsi que l'initialisation de
 * la fenêtre principale de l'application.
 * <p>
 * Cette classe hérite de {@code JPanel} et sert de conteneur pour les autres
 * panneaux qui constituent l'interface de l'application. Elle prend en charge
 * la mise en place des composants de l'interface tels que les boutons, les
 * champs de saisie, les zones de texte, et la gestion des événements
 * utilisateurs. Elle définit également la disposition et l'agencement des
 * éléments au sein de la fenêtre principale.
 * </p>
 * <p>
 * Les principales responsabilités de cette classe incluent :
 * </p>
 * <ul>
 * <li><strong>Création des panneaux</strong> : Génère et configure les
 * différents panneaux d'interface.</li>
 * <li><strong>Positionnement des composants</strong> : Organise les composants
 * de l'interface selon une disposition
 * spécifique (par exemple, grille, bordure, etc.).</li>
 * <li><strong>Configuration de la fenêtre principale</strong> : Configure la
 * fenêtre principale (frame), y compris sa taille,
 * son titre et son comportement de fermeture.</li>
 * <li><strong>Gestion des événements utilisateurs</strong> : Associe les
 * actions aux événements utilisateur (comme les clics de
 * boutons) afin de permettre une interaction dynamique avec l'interface.</li>
 * </ul>
 * <p>
 * 
 * @author CurioData
 * @see javax.swing.JPanel
 * @version 1.0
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
    private JFrame mainFrame;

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
     * Panneau de recherche pour la sélection des critères de recherche.
     * <p>
     * Ce panneau est utilisé pour filtrer les résultats en fonction des critères
     * sélectionnés par l'utilisateur.
     * </p>
     */
    private PanelBarreRecherche barreRecherche;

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

    /**
     * Méthode d'initialisation de l'interface utilisateur.
     * <p>
     * Cette méthode est responsable de la création et de la configuration des
     * panneaux, ainsi que de l'initialisation de la fenêtre principale.
     * </p>
     */
    public void initialisation() {
        // Créer le panneau de recherche avec les critères de recherche
        List<String> listeBarreRecherche = new ArrayList<>();

        // Ajouter les critères de recherche à la liste
        listeBarreRecherche.addAll(donnees.getDomaineThematique());
        listeBarreRecherche.addAll(donnees.getRegions());
        listeBarreRecherche.addAll(donnees.getDepartements());
        listeBarreRecherche.addAll(donnees.getVilles());
        listeBarreRecherche.addAll(donnees.getNoms());

        // Créer un élément de recherche avec la liste des critères
        barreRecherche = new PanelBarreRecherche(listeBarreRecherche);

        // Configurer l'interface utilisateur
        lancerPanels();
        lancerFrame();
        panelDroit.setJFrame(mainFrame);
        panelDescription.setJFrame(mainFrame);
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

        JButton helpButton = new JButton();
        BufferedImage img = null;
        try {
            img = ImageIO.read(new File(Propriete.getCheminFichierHelp()));
        } catch (IOException e) {
            e.printStackTrace();
        }
        if (img != null) {
            helpButton.setIcon(new ImageIcon(img.getScaledInstance(40, 40, 0)));
        } else {
            throw new ErreurCritique(
                    "Veuillez vérifier le chemin d'accès à l'icône d'aide.",
                    InterfaceUtilisateur.class,
                    new IOException("Erreur lors du chargement de l'icône d'aide"));
        }

        helpButton.setBorder(BorderFactory.createEmptyBorder());
        helpButton.setBackground(UIManagerConfigurateur.getCouleurBackground2());

        helpButton.addActionListener(_ -> {
            // Vérifie si le desktop est supporté et si l'action BROWSE est supportée
            // par le système d'exploitation
            Desktop desktop = Desktop.isDesktopSupported() ? Desktop.getDesktop() : null;
            if (desktop != null && desktop.isSupported(Desktop.Action.BROWSE)) {
                try {
                    desktop.browse(new File("readme.html").toURI());
                } catch (Exception e1) {
                    // L'exception est lancée si l'URI est mal formée ou si l'action BROWSE n'est
                    // pas supportée
                    throw new ErreurCritique(
                            "Veuillez vérifier les coordonnées fournies.",
                            InterfaceUtilisateur.class,
                            new Exception("Erreur lors de l'ouverture du README"));
                }
            } else {
                // L'exception est lancée si l'action BROWSE n'est pas supportée
                throw new ErreurCritique(
                        "L'action BROWSE n'est pas supportée sur ce système",
                        InterfaceUtilisateur.class,
                        new IllegalArgumentException("Erreur lors de l'ouverture du README"));
            }
        });

        // Spécifier la position et la taille du JPanel
        panelGauche.setBounds(0, 0, 360, 720);
        panelDroit.setBounds(360, 0, 820, 720);

        // Définir la couleur de fond du JPanel
        panelDroit.setBackground(UIManagerConfigurateur.getCouleurBackground1());
        panelGauche.setBackground(UIManagerConfigurateur.getCouleurBackground2());

        panelGauche.add(barreRecherche, java.awt.Component.CENTER_ALIGNMENT);
        panelGauche.add(titre); // Ajout du titre à la ligne supérieure du panneau
        panelGauche.add(panelRecherche);
        panelGauche.add(panelTypeGraphique);
        panelGauche.add(panelDescription);
        panelGauche.add(panelRapport);
        panelGauche.add(helpButton);

        // Ajouter les données dans les autres objets
        panelRapport.setDonnees(donnees);
        panelDescription.setTraitement(donnees);
        barreRecherche.setDonnees(donnees);

        // Ajouter l'objet description dans les autres objets pour récupérer les choix
        // utilisateurs
        panelTypeGraphique.getPanelDescription(panelDescription);
        panelRecherche.setPanelDescription(panelDescription);
        barreRecherche.setPanelDesc(panelDescription);
    }

    /**
     * Lance la fenêtre principale de l'application.
     * <p>
     * Configure et affiche la fenêtre principale avec les panneaux.
     * </p>
     */
    public void lancerFrame() {
        mainFrame = new JFrame(UIManagerConfigurateur.getApplicationNom());
        mainFrame.setLayout(null);

        // Ajouter les panneaux à la fenêtre
        mainFrame.add(panelGauche, BorderLayout.WEST);
        mainFrame.add(panelDroit, BorderLayout.CENTER);

        // Configurer et afficher la fenêtre
        mainFrame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        mainFrame.setSize(UIManagerConfigurateur.getApplicationWidth(), UIManagerConfigurateur.getApplicationHeight());
        mainFrame.setLocationRelativeTo(null); // Centrer la fenêtre sur l'écran

        // Chargement de l’icône
        Image icone = Toolkit.getDefaultToolkit().getImage(UIManagerConfigurateur.getCheminIcone());
        mainFrame.setIconImage(icone); // Définir l'icône de la fenêtre

        mainFrame.setVisible(true);
        mainFrame.setResizable(false); // Bloquer le plein écran
    }

    /**
     * Quitte la fenêtre de droite.
     * <p>
     * Cette méthode ferme la fenêtre de droite si elle est active.
     * </p>
     */
    public static void quitterFenetreDroit() {
        if (panelDescription.panelDroitActif()) {
            panelDescription.quitter();
        }
        if (PanelResultat.panelDroitActif()) {
            PanelResultat.quitter();
        }
    }
}
