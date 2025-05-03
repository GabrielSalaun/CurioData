package src.fr.univrennes.istic.l2gen.ui.panels.panel_interface;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.net.URI;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.ScrollPaneConstants;
import javax.swing.SwingConstants;
import javax.swing.border.Border;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurCritique;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurFatale;
import src.fr.univrennes.istic.l2gen.service.gestion.Traitements;
import src.fr.univrennes.istic.l2gen.ui.components.Boutons;
import src.fr.univrennes.istic.l2gen.ui.components.Scrollpane;
import src.fr.univrennes.istic.l2gen.utilis.UIManagerConfigurateur;

/**
 * Classe représentant le panneau de la carte d'identité d'un musée dans
 * l'application.
 */
public class PanelCarteIdentite {

    /**
     * Fenêtre principale de l'application.
     */
    private JFrame frame;

    /**
     * Nom du musée sélectionné.
     */
    private String nom;

    /**
     * Région du musée.
     */
    private String region;

    /**
     * Département du musée.
     */
    private String departement;

    /**
     * Domaine thématique du musée.
     */
    private String domainethematique;

    /**
     * Ville où se trouve le musée.
     */
    private String ville;

    /**
     * Adresse du musée.
     */
    private String adresse;

    /**
     * Date de création du musée.
     */
    private String dateCreation;

    /**
     * Catégorie du musée.
     */
    private String categorie;

    /**
     * Histoire du musée.
     */
    private String histoire;

    /**
     * Thème du musée.
     */
    private String theme;

    /**
     * Protection du bâtiment du musée.
     */
    private String protectionBatiment;

    /**
     * Site web du musée.
     */
    private String siteWeb;

    /**
     * Coordonnées du musée.
     */
    private String coordonnees;

    /**
     * Conteneur de tous les éléments constituants la carte d'identité.
     */
    private JPanel elementsCI;

    /**
     * Conteneur du nom, région, département, domaine thématique, ville, adresse.
     */
    private JPanel panelinfosDeBase;

    /**
     * Conteneur de l'année de création, catégorie.
     */
    private JPanel panelAutreinfos;

    /**
     * Conteneur de l'histoire, thème, protection du bâtiment.
     */
    private JPanel panelADecouvrir;

    /**
     * Conteneur des boutons site web, voir sur la carte.
     */
    private JPanel panelVisite;

    /**
     * Conteneur des éléments du domaine thématique.
     */
    private Scrollpane scrollBarDomaineThem;

    /**
     * Conteneur des éléments de l'histoire du musée.
     */
    private Scrollpane scrollBarHistoire;

    /**
     * Conteneur des thématiques du musée.
     */
    private Scrollpane scrollBarThem;

    /**
     * Bouton pour quitter la fenêtre.
     */
    private JButton quit;

    /**
     * Bouton d'accès au site web.
     */
    private Boutons siteWebBoutons;

    /**
     * Bouton d'accès à la localisation du musée.
     */
    private Boutons carteBouton;

    /**
     * Indique si le site web est accessible.
     */
    private boolean siteAccessible;

    /**
     * Règles de présentation du GridBagLayout.
     */
    GridBagConstraints gbc = new GridBagConstraints();

    /**
     * Constructeur de l'objet PanelCarteIdentite.
     *
     * @param f {@code JFrame} qui représente la fenêtre globale de l'application.
     * @param l {@code List<String>} Liste des informations du musée.
     */
    public PanelCarteIdentite(JFrame f, List<String> l) {
        // Initialisation des attributs de la classe
        frame = f;
        nom = l.get(0);
        region = l.get(1);
        departement = l.get(2);
        domainethematique = l.get(3);
        ville = l.get(4);
        adresse = l.get(5);
        dateCreation = l.get(6);
        categorie = l.get(7);
        histoire = l.get(8);
        theme = l.get(9);
        protectionBatiment = l.get(10);
        siteWeb = l.get(11);
        coordonnees = l.get(12);
        frame.setSize(UIManagerConfigurateur.getCarteIdWidth(), UIManagerConfigurateur.getApplicationHeight()); // Redimensionner
                                                                                                                // l'application

        initialisation(); // Initialiser les composants du panelCarteIdentité
    }

    /**
     * Méthode de mise en place des éléments du JPanel.
     */
    public void initialisation() {
        // Création du JPanel elementsCI qui rassemble tous les éléments de la carte
        // d'identité
        elementsCI = new JPanel();
        elementsCI.setBounds(1180, 0, 400, 720); // Position + dimensions du JPanel
        elementsCI.setLayout(new GridBagLayout()); // Création d'un GridBagLayout (Une grille personnalisable)

        gbc.fill = GridBagConstraints.HORIZONTAL; // Les éléments prennent le plus d'espace horizontal
        gbc.weightx = 1.0; // S'agrandir sur x
        gbc.weighty = 1.0; // S'agrandir sur y

        // JLabel qui représente le titre du JPanel avec le nom du musée en majuscule
        JLabel titre = new JLabel(
                "<html><div style ='width:300px'; text-align: center>" + nom.toUpperCase() + "</div></html>");
        titre.setFont(UIManagerConfigurateur.getTitreFont()); // Ajout options de formatage du texte

        // JLabel qui représente le sous-titre 1 (Informations de base :)
        JLabel informationDeBaseJLabel = new JLabel("Information de base :", SwingConstants.CENTER);
        // Ajout options de formatage du texte
        informationDeBaseJLabel.setFont(UIManagerConfigurateur.getTitreFont());
        initPanelInfosDeBase(); // Initialisation des éléments du sous-titre 1

        // JLabel qui représente le sous-titre 2 (Autres Informations :)
        JLabel autreInfosJLabel = new JLabel("Autres informations :", SwingConstants.CENTER);
        autreInfosJLabel.setFont(UIManagerConfigurateur.getTitreFont()); // Ajout options de formatage du texte
        initPanelAutreinfos(); // Initialisation des éléments du sous-titre 2

        // JLabel qui représente le sous-titre 3 (A découvrir : )
        JLabel aDecouvrirJLabel = new JLabel("A Découvrir : ", SwingConstants.CENTER);
        aDecouvrirJLabel.setFont(UIManagerConfigurateur.getTitreFont()); // Ajout options de formatage du texte

        // Initialisation des éléments du sous-titre 3
        initHistoire();
        initPanelADecouvrir();
        jTextLabelSiteWeb();

        // JLabel qui représente le sous-titre 4 (A visiter :)
        JLabel aVisiterJLabel = new JLabel("Visiter : ", SwingConstants.CENTER);
        aVisiterJLabel.setFont(UIManagerConfigurateur.getTitreFont()); // Ajout options de formatage du texte
        initPanelVisite(); // Initialisation des éléments du sous-titre 4

        // Création du bouton Quitter
        quit = new Boutons("Quitter", UIManagerConfigurateur.getCouleurRouge(), Color.WHITE);

        // Ajout éléments au JPanel en précisant leur position dans la grille ainsi que
        // l'espace qu'ils prennent
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        elementsCI.add(titre, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        elementsCI.add(informationDeBaseJLabel, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        elementsCI.add(panelinfosDeBase, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        elementsCI.add(autreInfosJLabel, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        elementsCI.add(panelAutreinfos, gbc);

        gbc.gridx = 0;
        gbc.gridy = 5;
        elementsCI.add(aDecouvrirJLabel, gbc);

        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.fill = GridBagConstraints.BOTH;
        elementsCI.add(scrollBarHistoire, gbc);

        gbc.gridx = 0;
        gbc.gridy = 7;
        elementsCI.add(panelADecouvrir, gbc);

        gbc.gridx = 0;
        gbc.gridy = 8;
        elementsCI.add(aVisiterJLabel, gbc);

        gbc.gridx = 0;
        gbc.gridy = 9;
        elementsCI.add(siteWebBoutons, gbc);

        gbc.gridx = 0;
        gbc.gridy = 10;
        elementsCI.add(panelVisite, gbc);

        gbc.gridx = 0;
        gbc.gridy = 11;
        elementsCI.add(quit, gbc);

        // Ajout du JPanel à l'application
        frame.add(elementsCI, BorderLayout.EAST);
        frame.revalidate();
        frame.repaint();
        addActionListenerCI(); // Mise en place des actions listeners
    }

    /**
     * Initialisation du JScrollPane de l'histoire du musée.
     */
    public void initHistoire() {
        // JLabel qui contient l'histoire du musée, ajout d'un retour à la ligne lorsque
        // la ligne fait plus de 300px
        JLabel historieJLabel = new JLabel(
                "<html><div style ='width:300px'> &nbsp; <strong>Histoire </strong>: " + histoire
                        + "</div></html>");

        // Ajout d'une scroll bar pour l'affichage de l'histoire
        scrollBarHistoire = new Scrollpane(historieJLabel,
                // Afficher la barre verticale seulement si nécessaire
                ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED,
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER); // Ne pas afficher de barre horizontale

        // Changer la couleur de fond
        scrollBarHistoire.getViewport().setBackground(UIManagerConfigurateur.getCouleurBackground2());

        // Définir une taille minimale et maximale pour le JScrollPane
        scrollBarHistoire.setMinimumSize(new Dimension(400, 50)); // Taille minimale
        scrollBarHistoire.setPreferredSize(new Dimension(400, 100)); // Taille préférée
        scrollBarHistoire.setMaximumSize(new Dimension(400, 300)); // Taille maximale
    }

    /**
     * Méthode de création du bouton siteWeb.
     */
    public void jTextLabelSiteWeb() {
        // Vérifier si l'URL est bien construite, sinon la modifier
        if (!Traitements.valideURL(siteWeb)) {
            siteWeb = "https://" + siteWeb;
        }

        siteAccessible = Traitements.checkWebSite(siteWeb); // Vérifier si le site web est accessible

        // Si l'URL est accessible, alors créer son bouton d'accès, sinon créer un
        // bouton qui montre que le musée n'a pas de site
        if (siteAccessible) {
            siteWebBoutons = new Boutons("SiteWeb");
        } else {
            siteWebBoutons = new Boutons("SiteWeb non disponible");
        }
    }

    /**
     * Méthode de création du JPanel panelinfosDeBase ainsi que l'appel de la
     * méthode pour remplir elementsPanelInfosDeBase.
     */
    public void initPanelInfosDeBase() {
        try {
            panelinfosDeBase = new JPanel(); // Création du JPanel
            panelinfosDeBase.setLayout(new GridLayout(3, 2)); // Création d'une grille de 3 lignes et 2 colonnes

            // Définir tailles du JPanel
            panelinfosDeBase.setMinimumSize(new Dimension(400, 200)); // Taille minimale du JPanel
            panelinfosDeBase.setPreferredSize(new Dimension(400, 200)); // Taille préférée
            panelinfosDeBase.setMaximumSize(new Dimension(400, 300)); // Taille maximale

            elementspanelInfosDeBase(); // Appeler méthode pour remplir le JPanel
        } catch (Exception e) {
            throw new ErreurFatale(
                    "Veuillez vérifier l'initialisation du panel d'informations de base.",
                    PanelCarteIdentite.class,
                    new Exception("Erreur lors de l'initialisation du panel d'informations de base"));
        }
    }

    /**
     * Méthode de création du JPanel panelAutreinfos ainsi que l'appel de la méthode
     * pour le remplir elementsPanelAutresInfos.
     */
    public void initPanelAutreinfos() {
        try {
            panelAutreinfos = new JPanel(); // Création du JPanel
            panelAutreinfos.setLayout(new GridLayout(1, 2)); // Créer une grille de 1 ligne et 2 colonnes
            elementspanelAutresInfos(); // Appeler la méthode pour remplir le JPanel
        } catch (Exception e) {
            throw new ErreurFatale(
                    "Veuillez vérifier l'initialisation du panel d'autres informations.",
                    PanelCarteIdentite.class,
                    new Exception("Erreur lors de l'initialisation du panel d'autres informations"));
        }
    }

    /**
     * Méthode de création du JPanel panelADecouvrir ainsi que l'appel de la méthode
     * pour le remplir elementsPanelADecouvrir.
     */
    public void initPanelADecouvrir() {
        try {
            panelADecouvrir = new JPanel(); // Création du JPanel
            panelADecouvrir.setLayout(new GridLayout(1, 2)); // Créer une grille de 1 ligne et 2 colonnes
            elementsPanelADecouvrir(); // Appeler la méthode pour remplir le JPanel
        } catch (Exception e) {
            throw new ErreurFatale(
                    "Veuillez vérifier l'initialisation du panel à découvrir.",
                    PanelCarteIdentite.class,
                    new Exception("Erreur lors de l'initialisation du panel à découvrir"));
        }
    }

    /**
     * Méthode de création du JPanel panelVisite ainsi que l'appel de la méthode
     * pour le remplir elementsPanelAVisiter.
     */
    public void initPanelVisite() {
        try {
            panelVisite = new JPanel(); // Créer le JPanel
            panelVisite.setLayout(new GridLayout(2, 1)); // Créer une grille de 2 lignes et 1 colonne
            elementsPanelAvisiter(); // Lancer la méthode pour remplir le JPanel
        } catch (Exception e) {
            throw new ErreurFatale(
                    "Veuillez vérifier l'initialisation du panel à visiter.",
                    PanelCarteIdentite.class,
                    new Exception("Erreur lors de l'initialisation du panel à visiter"));
        }
    }

    /**
     * Méthode d'ajout des éléments (Nom + région + département + domaine thématique
     * + ville + adresse) dans le JPanel panelInfosDeBase.
     */
    public void elementspanelInfosDeBase() {
        // Mise en forme du nom du musée dans un JLabel : titre + nom
        // Retour à la ligne si la longueur d'une ligne est supérieure à 150px
        JLabel nomJLabel = new JLabel(
                "<html><div style='width:150px'> &nbsp; <strong>Nom Officiel </strong>: " + nom + "</div></html>");

        // Mise en forme de la région du musée dans un JLabel : titre + région
        JLabel regionJLabel = new JLabel("<html>  &nbsp;<strong> Région </strong>: " + region + "</html>");

        // Mise en forme du département du musée dans un JLabel : titre + département
        JLabel departementJLabel = new JLabel(
                "<html> &nbsp; <strong>Département </strong>: " + departement + "</html>");

        // Mise en forme du domaine thématique du musée dans un JLabel : titre +
        // domaines thématiques
        // Retour à la ligne si longueur d'une ligne > 150px
        JLabel domaineThematiqueJLabel = new JLabel(
                "<html><div style = 'width:150px'> &nbsp; <strong> Domaine Thématique </strong>: " + domainethematique
                        + "</div></html>");

        // Ajouter le JLabel avec les éléments du domaine thématique
        scrollBarDomaineThem = new Scrollpane(domaineThematiqueJLabel,
                ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED, // Afficher la barre verticale seulement si nécessaire
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER); // Ne pas afficher de barre horizontale

        // Couleur de fond de ScrollBarDomaineThem
        scrollBarDomaineThem.getViewport().setBackground(UIManagerConfigurateur.getCouleurBackground2());

        // Mise en forme de la ville du musée dans un JLabel : titre + ville
        JLabel villeJLabel = new JLabel("<html>  &nbsp;<strong> Ville </strong>: " + ville + "</html>");

        // Mise en forme de l'adresse du musée dans un JLabel : titre + adresse
        JLabel adressJLabel = new JLabel("<html>  &nbsp;<strong> Adresse</strong> : " + adresse + "</html>");

        // Ajout des éléments créés dans le JPanel panelinfosDeBase
        panelinfosDeBase.add(nomJLabel);
        panelinfosDeBase.add(regionJLabel);
        panelinfosDeBase.add(departementJLabel);
        panelinfosDeBase.add(scrollBarDomaineThem);
        panelinfosDeBase.add(villeJLabel);
        panelinfosDeBase.add(adressJLabel);
    }

    /**
     * Méthode d'ajout des éléments (Année de création + Catégorie) dans le JPanel
     * panelAutresInfos.
     */
    public void elementspanelAutresInfos() {
        // Mise en place de l'année de création dans un JLabel : titre + date
        JLabel anneesDeCreationJLabel = new JLabel(
                "<html> &nbsp; <strong>Année de Création</strong> : " + dateCreation + "</html>");

        // Mise en place de la catégorie du musée dans un JLabel : titre + catégorie
        JLabel categorieJLabel = new JLabel("<html>  &nbsp; <strong>Catégorie</strong> : " + categorie + "</html>");

        // Ajout des éléments au JPanel panelAutreinfos
        panelAutreinfos.add(anneesDeCreationJLabel);
        panelAutreinfos.add(categorieJLabel);
    }

    /**
     * Méthode d'ajout des éléments (Thématiques + Protection du musée) dans le
     * JPanel panelADecouvrir.
     */
    public void elementsPanelADecouvrir() {
        // Mise en place des thématiques dans un JLabel avec titre + élément, ainsi
        // qu'un retour à la ligne lorsque celle-ci fait plus de 150px
        JLabel themJLabel = new JLabel(
                "<html><div style = 'width:150px'> &nbsp; <strong> Thème </strong>: " + theme + "</div></html>");

        // Ajout d'une scroll bar pour l'affichage des thèmes
        scrollBarThem = new Scrollpane(themJLabel,
                ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED, // Afficher la barre verticale seulement si nécessaire
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER); // Ne pas afficher de barre horizontale

        // Changer la couleur de fond
        scrollBarThem.getViewport().setBackground(UIManagerConfigurateur.getCouleurBackground2());

        // Définir une taille minimale et maximale pour le JScrollPane
        scrollBarThem.setMinimumSize(new Dimension(150, 50)); // Taille minimale
        scrollBarThem.setPreferredSize(new Dimension(150, 100)); // Taille préférée
        scrollBarThem.setMaximumSize(new Dimension(150, 150)); // Taille maximale

        // Mise en place de la protection du bâtiment, titre + booléen
        JLabel protectionJLabel = new JLabel(
                "<html> &nbsp; <strong> Protection Batiment</strong> : " + protectionBatiment + "</html>");

        Border optionsBordure = BorderFactory.createLineBorder(UIManagerConfigurateur.getCouleurBackground2(), 2);
        Border positionBordures = BorderFactory.createEmptyBorder(2, 0, 0, 0);
        Border bordure = BorderFactory.createCompoundBorder(optionsBordure, positionBordures);

        panelADecouvrir.setBorder(bordure);

        // Ajouter les éléments au JPanel panelADecouvrir
        panelADecouvrir.add(scrollBarThem);
        panelADecouvrir.add(protectionJLabel);
    }

    /**
     * Méthode d'ajout des éléments dans le JPanel panelVisite.
     */
    public void elementsPanelAvisiter() {
        carteBouton = new Boutons("Voir sur la carte"); // Mise en place du bouton
        // Ajout des options de formatage du texte
        panelVisite.add(carteBouton); // Ajout du JLabel dans le JPanel panelVisite
    }

    /**
     * Méthode de mise en place des actions Listener.
     */
    public void addActionListenerCI() {
        addQuitButtonListener();
        addSiteWebButtonListener();
        addCarteButtonListener();
    }

    /**
     * Ajoute un contrôleur d'action au bouton Quitter.
     */
    private void addQuitButtonListener() {
        quit.addActionListener(e -> quitter());
    }

    /**
     * Ajoute un contrôleur d'action au bouton Site Web.
     */
    private void addSiteWebButtonListener() {
        siteWebBoutons.addActionListener(e -> {
            if (siteWeb == null || siteWeb.isEmpty()) {
                throw new ErreurCritique(
                        "Veuillez vérifier l'URL fournie.",
                        PanelCarteIdentite.class,
                        new IllegalArgumentException("L'URL est nulle ou vide"));
            }
            Desktop desktop = Desktop.isDesktopSupported() ? Desktop.getDesktop() : null;
            if (desktop != null && desktop.isSupported(Desktop.Action.BROWSE)) {
                try {
                    desktop.browse(new URI(siteWeb));
                } catch (Exception ex) {
                    // L'exception est lancée si l'URI est mal formée ou si l'action BROWSE n'est
                    // pas supportée
                    throw new ErreurCritique(
                            "Veuillez vérifier l'URL fournie.",
                            PanelCarteIdentite.class,
                            new Exception("Erreur lors de l'ouverture du site web", ex));
                }
            } else {
                // L'exception est lancée si le site web n'est pas accessible ou si l'action
                // BROWSE n'est pas supportée
                throw new ErreurCritique(
                        "L'action BROWSE n'est pas supportée sur ce système",
                        PanelCarteIdentite.class,
                        new IllegalArgumentException("Erreur lors de l'ouverture du site web"));
            }
        });
    }

    /**
     * Ajoute un écouteur d'action au bouton Carte.
     */
    private void addCarteButtonListener() {
        carteBouton.addActionListener(e -> {
            if (coordonnees == null || coordonnees.isEmpty()) {
                throw new ErreurCritique(
                        "Veuillez vérifier les coordonnées fournies.",
                        PanelCarteIdentite.class,
                        new IllegalArgumentException("Les coordonnées sont nulles ou vides"));
            }
            Desktop desktop = Desktop.isDesktopSupported() ? Desktop.getDesktop() : null;
            if (desktop != null && desktop.isSupported(Desktop.Action.BROWSE)) {
                try {
                    desktop.browse(new URI("https://www.google.com/maps/place/" + coordonnees));
                } catch (Exception ex) {
                    // L'exception est lancée si l'URI est mal formée ou si l'action BROWSE n'est
                    // pas supportée
                    throw new ErreurCritique(
                            "Veuillez vérifier les coordonnées fournies.",
                            PanelCarteIdentite.class,
                            new Exception("Erreur lors de l'ouverture de la carte"));
                }
            } else {
                // L'exception est lancée si l'action BROWSE n'est pas supportée
                throw new ErreurCritique(
                        "L'action BROWSE n'est pas supportée sur ce système",
                        PanelCarteIdentite.class,
                        new IllegalArgumentException("Erreur lors de l'ouverture de la carte"));
            }
        });
    }

    /**
     * Quitter l'affichage de la carte d'identité.
     */
    public void quitter() {
        frame.remove(elementsCI); // Enlever la carte d'identité de l'affichage global
        frame.setSize(1180, UIManagerConfigurateur.getApplicationHeight()); // Redimensionner la fenêtre
    }

    /**
     * Getter pour le nom du musée sélectionné.
     *
     * @return Nom du musée sélectionné en {@code String}.
     */
    public String getNom() {
        return nom;
    }
}
