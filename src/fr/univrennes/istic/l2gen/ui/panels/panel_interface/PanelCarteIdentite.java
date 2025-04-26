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
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.ScrollPaneConstants;
import javax.swing.SwingConstants;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurCritique;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurFatale;
import src.fr.univrennes.istic.l2gen.service.gestion.Traitements;
import src.fr.univrennes.istic.l2gen.ui.components.Boutons;
import src.fr.univrennes.istic.l2gen.ui.components.Scrollpane;
import src.fr.univrennes.istic.l2gen.utilis.UIManagerConfigurateur;

public class PanelCarteIdentite {

    // Fenêtre de l'application
    private JFrame frame;

    // Données du musée selectionné
    private String nom;
    private String region;
    private String departement;
    private String domainethematique;
    private String ville;
    private String adresse;
    private String dateCreation;
    private String categorie;
    private String histoire;
    private String theme;
    private String protectionBatiment;
    private String siteWeb;
    private String coordonnees;

    // Organisation des Jpanels
    private JPanel elementsCI; // Conteneur de tous les elements constituants la carte d'identité

    private JPanel panelinfosDeBase; // conteneur du nom, region, departement, domaine thematique, ville, adresse
    private JPanel panelAutreinfos; // conteneur de l'année de création, catégorie
    private JPanel panelADecouvrir; // conteneur de l'histoire, theme, Protection du batiment
    private JPanel panelVisite; // Conteneur boutons siteweb, voir sur la carte

    // JScrollPane
    private Scrollpane scrollBarDomaineThem; // Conteneur éléments du domaine thématique
    private Scrollpane scrollBarHistoire; // Conteneur éléments Histoire du musée
    private Scrollpane scrollBarThem; // Conteneurs des thématiques du musée

    // Quitter la fenetre
    private JButton quit;

    private Boutons siteWebBoutons; // Bouton d'acces au site Web
    private Boutons carteBouton; // Bouton acces localisation du musée

    private boolean siteAccessible; // Booléen Vrai si le site Web est accessible sinon Faux

    GridBagConstraints gbc = new GridBagConstraints(); // Règles de présentation du GridBagLayout

    /**
     * Constructeur de l'objet PanelCarteIdentite
     * 
     * @param f {@code JFrame} qui représente la fenêtre globale de l'applciation
     * @param l {@code List<String>} Liste des informations du musée
     */
    public PanelCarteIdentite(JFrame f, List<String> l) {
        // initialisation des attributs de la classe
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

        frame.setSize(1580, UIManagerConfigurateur.getHeight()); // Redimensionner l'application
        initialisation(); // intialiser les composants du panelCarteIdentité
    }

    /**
     * Méthode de mise en place des éléments du Jpanel
     */
    public void initialisation() {
        try {
            // Création du Jpanel elementsCI qui rassemble tous les elements de la carte
            // d'identité
            elementsCI = new JPanel();
            elementsCI.setBounds(1180, 0, 400, 720); // Position + dimensions du Jpanel
            elementsCI.setLayout(new GridBagLayout()); // Création d'un GridBagLayout (Une grille personnalisable)

            gbc.fill = GridBagConstraints.HORIZONTAL; // Les éléments prennent le plus d'espace horizontal
            gbc.weightx = 1.0; // s'agrandir sur x
            gbc.weighty = 1.0; // s'agrandir sur y

            // JLabel qui représente le titre du Jpanel avec le nom du musée en majuscule
            JLabel titre = new JLabel(nom.toUpperCase(), SwingConstants.CENTER);
            titre.setFont(UIManagerConfigurateur.getTitreFont()); // Ajout options de formatage du texte

            // JLabel qui représente le sous-titre 1 (Informations de base :)
            JLabel informationDeBaseJLabel = new JLabel("Information de base :", SwingConstants.CENTER);
            // Ajout options de formatage du texte
            informationDeBaseJLabel.setFont(UIManagerConfigurateur.getTitreFont());
            initPanelInfosDeBase(); // initialisation des éléments du sous-titre 1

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

            // Création du Bouton Quitter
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

            // Ajout du Jpanel à l'application
            frame.add(elementsCI, BorderLayout.EAST);
            frame.revalidate();
            frame.repaint();
            addActionListenerCI(); // Mise en place des actions listeners
        } catch (Exception e) {
            throw new ErreurFatale(
                    "Veuillez vérifier la présence du fichier de configuration.",
                    PanelCarteIdentite.class,
                    new Exception("Erreur lors de l'initialisation du panel carte d'identité"));
        }
    }

    /**
     * Initialisation du JCrollPane de l'histoire du musée
     */
    public void initHistoire() {
        try {
            // JLabel qui contient l'histoire du musée, ajout d'un retour a la ligne lorsque
            // la ligne fait plus de 300px
            JLabel historieJLabel = new JLabel(
                    "<html><div style ='width:300px'> &nbsp; <strong>Histoire </strong>: " + histoire
                            + "</div></html>");
            // historieJLabel.setBackground(InterfaceUtilisateur.couleurBackground1);

            // Ajout d'une scroll bar pour l'affichage de l'histoire
            scrollBarHistoire = new Scrollpane(historieJLabel,
                    // Afficher la barre verticale seulement si nécessaire
                    ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED,
                    ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER); // Ne pas afficher de bar horizontal

            // Changer la couleur de fond
            scrollBarHistoire.getViewport().setBackground(UIManagerConfigurateur.getCouleurBackground2());

            // Définir une taille minimale et maximale pour le JScrollPane
            scrollBarHistoire.setMinimumSize(new Dimension(400, 50)); // Taille minimale
            scrollBarHistoire.setPreferredSize(new Dimension(400, 100)); // Taille préférée
            scrollBarHistoire.setMaximumSize(new Dimension(400, 300)); // Taille maximale
        } catch (Exception e) {
            throw new ErreurFatale(
                    "Veuillez vérifier la présence du fichier de configuration.",
                    PanelCarteIdentite.class,
                    new Exception("Erreur lors de l'initialisation du JScrollPane de l'histoire"));
        }
    }

    /**
     * Méthode de création du Bouton siteWeb
     */
    public void jTextLabelSiteWeb() {
        try {
            // Verifier si l'url est bien construit, sinon le modifier
            if (!Traitements.valideURL(siteWeb)) {
                siteWeb = "https://" + siteWeb;
            }

            siteAccessible = Traitements.checkWebSite(siteWeb); // Regarder si le site web est accessible

            // Si l'url est accessible, alors créer son bouton d'acces, sinon créer un
            // bouton qui montre que le musée n'a pas de site
            if (siteAccessible) {
                siteWebBoutons = new Boutons("SiteWeb");
            } else {
                siteWebBoutons = new Boutons("SiteWeb non disponible");
            }
        } catch (Exception e) {
            throw new ErreurCritique(
                    "Veuillez vérifier l'URL fournie.",
                    PanelCarteIdentite.class,
                    new Exception("Échec lors de la création du bouton site web"));
        }
    }

    /**
     * Méthode de création du Jpanel panelinfosDeBase ainsi que l'appel de la
     * méthode pour remplir elementspanelInfosDeBase
     */
    public void initPanelInfosDeBase() {
        try {
            panelinfosDeBase = new JPanel(); // Création du Jpanel
            panelinfosDeBase.setLayout(new GridLayout(3, 2)); // Création d'une grille de 3 lignes et 2 colonnes

            // Définir tailles du JPanel
            panelinfosDeBase.setMinimumSize(new Dimension(400, 200)); // Taille minimal du Jpanel
            panelinfosDeBase.setPreferredSize(new Dimension(400, 200)); // Taille préféré
            panelinfosDeBase.setMaximumSize(new Dimension(400, 300)); // Taille Maximal

            elementspanelInfosDeBase(); // Appeler méthode pour remplir le Jpanel
        } catch (Exception e) {
            throw new ErreurFatale(
                    "Veuillez vérifier l'initialisation du panel d'informations de base.",
                    PanelCarteIdentite.class,
                    new Exception("Erreur lors de l'initialisation du panel d'informations de base"));
        }
    }

    /**
     * Méthode de création du JPanel panelAutreinfos ainsi que l'appel de la méthode
     * pour le remplir elementspanelAutresInfos
     */
    public void initPanelAutreinfos() {
        try {
            panelAutreinfos = new JPanel(); // création du JPanel
            panelAutreinfos.setLayout(new GridLayout(1, 2)); // créer une grille de 1 ligne et 2 colonnes
            elementspanelAutresInfos(); // Appeler la méthode pour remplir le Jpanel
        } catch (Exception e) {
            throw new ErreurFatale(
                    "Veuillez vérifier l'initialisation du panel d'autres informations.",
                    PanelCarteIdentite.class,
                    new Exception("Erreur lors de l'initialisation du panel d'autres informations"));
        }
    }

    /**
     * Méthode de création du Jpanel panelADecouvrir ainsi que l'appel de la méthode
     * pour le remplir elementsPanelADecouvir
     */
    public void initPanelADecouvrir() {
        try {
            panelADecouvrir = new JPanel(); // Création du Jpanel
            panelADecouvrir.setLayout(new GridLayout(1, 2)); // Créer une grille de 1 ligne et 2 colonnes
            elementsPanelADecouvrir(); // Appeler la méthode pour remplir le Jpanel
        } catch (Exception e) {
            throw new ErreurFatale(
                    "Veuillez vérifier l'initialisation du panel à découvrir.",
                    PanelCarteIdentite.class,
                    new Exception("Erreur lors de l'initialisation du panel à découvrir"));
        }
    }

    /**
     * Méthode de création du Jpanel panelVisite ainsi que l'appel de la méthode
     * pour le remplir elementsPanelAVisister
     */
    public void initPanelVisite() {
        try {
            panelVisite = new JPanel(); // Créer Le Jpanel
            panelVisite.setLayout(new GridLayout(2, 1)); // Créer une grille de 2 lignes et 1 colonne
            elementsPanelAvisiter(); // Lancer la méthode pour remplir le Jpanel
        } catch (Exception e) {
            throw new ErreurFatale(
                    "Veuillez vérifier l'initialisation du panel à visiter.",
                    PanelCarteIdentite.class,
                    new Exception("Erreur lors de l'initialisation du panel à visiter"));
        }
    }

    /**
     * Méthode d'ajout des éléments (Nom + région + departement + domainethématique
     * + ville + adresse) dans le JPanel panelInfosDeBase
     */
    public void elementspanelInfosDeBase() {
        // Mise en forme du nom du musée dans un Jlabel : titre + nom
        // Retour a la ligne si la longueur d'une ligne est supérieur a 150px
        JLabel nomJLabel = new JLabel(
                "<html><div style='width:150px'> &nbsp; <strong>Nom Officiel </strong>: " + nom + "</div></html>");

        // Mise en forme de la région du musée dans un JLabel : titre + région
        JLabel regionJLabel = new JLabel("<html>  &nbsp;<strong> Région </strong>: " + region + "</html>");

        // Mise en forme du département du musée dans un Jlabel : titre + département
        JLabel departementJLabel = new JLabel(
                "<html> &nbsp; <strong>Département </strong>: " + departement + "</html>");

        // Mise en forme du domaine thématique du musée dans un JLabel : titre +
        // domaines thématiques
        // Retour a la ligne si longueur d'une ligne > 150px
        JLabel domaineThematiqueJLabel = new JLabel(
                "<html><div style = 'width:150px'> &nbsp; <strong> Domaine Thématique </strong>: " + domainethematique
                        + "</div></html>");

        // Ajouter le Jlabel avec les élements du domaine thématique
        scrollBarDomaineThem = new Scrollpane(domaineThematiqueJLabel,
                ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED, // Afficher la barre verticale seulement si nécessaire
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER); // Ne pas afficher de bar horizontal

        // Couleur Background ScrollBarDomaineThem
        scrollBarDomaineThem.getViewport().setBackground(UIManagerConfigurateur.getCouleurBackground2());

        // Mise en forme ville du musée dans un Jlabel : titre + ville
        JLabel villeJLabel = new JLabel("<html>  &nbsp;<strong>Ville </strong>: " + ville + "</html>");

        // Mise en forme de l'adresse du musée dans un Jlabel : titre : adresse
        JLabel adressJLabel = new JLabel("<html>  &nbsp;<strong>Adresse</strong> : " + adresse + "</html>");

        // Ajout des éléments crées dans le Jpanel panelinfosDeBase
        panelinfosDeBase.add(nomJLabel);
        panelinfosDeBase.add(regionJLabel);
        panelinfosDeBase.add(departementJLabel);
        panelinfosDeBase.add(scrollBarDomaineThem);
        panelinfosDeBase.add(villeJLabel);
        panelinfosDeBase.add(adressJLabel);
    }

    /**
     * Méthode d'ajout des éléments (Année de création + Catégorie) dans le Jpanel
     * panelAutresinfos
     */
    public void elementspanelAutresInfos() {
        // Mise en place de l'année de création dans un Jlabel : titre + date
        JLabel anneesDeCreationJLabel = new JLabel(
                "<html> &nbsp; <strong>Année de Création</strong> : " + dateCreation + "</html>");

        // Mise en place de la catégorie du musée dans un Jlabel : titre + catégorie
        JLabel categorieJLabel = new JLabel("<html>  &nbsp; <strong>Catégorie</strong> : " + categorie + "</html>");

        // Ajout des éléments au Jpanel panelAutreinfos
        panelAutreinfos.add(anneesDeCreationJLabel);
        panelAutreinfos.add(categorieJLabel);
    }

    /**
     * Méthode d'ajout des éléments (Thématiques + Protection du musée) dans le
     * Jpanel panelADecouvrir
     */
    public void elementsPanelADecouvrir() {
        // Mise place des thématiques dans un Jlabel avec titre + élément, ainsi qu'un
        // retour a la ligne lorsque celle-ci fait plus de 150px
        JLabel themJLabel = new JLabel(
                "<html><div style = 'width:150px'> &nbsp; <strong> Thème </strong>: " + theme + "</div></html>");
        // Options de formatage du texte

        // Ajout d'une scroll bar pour l'affichage des themes
        scrollBarThem = new Scrollpane(themJLabel,
                ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED, // Afficher la barre verticale seulement si nécessaire
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER); // Ne pas afficher de bar horizontal

        // Changer la couleur de fond
        scrollBarThem.getViewport().setBackground(UIManagerConfigurateur.getCouleurBackground2());

        // Définir une taille minimale et maximale pour le JScrollPane
        scrollBarThem.setMinimumSize(new Dimension(150, 50)); // Taille minimale
        scrollBarThem.setPreferredSize(new Dimension(150, 100)); // Taille préférée
        scrollBarThem.setMaximumSize(new Dimension(150, 150)); // Taille maximale

        // Mise en place de la protection du batiment, titre + booléen
        JLabel protectionJLabel = new JLabel(
                "<html> &nbsp; <strong> Protection Batiment</strong> : " + protectionBatiment + "</html>");

        // Ajouter les éléments au JPanel panelADecouvrir
        panelADecouvrir.add(scrollBarThem);
        panelADecouvrir.add(protectionJLabel);
    }

    /**
     * Méthode d'ajout des éléments dans le JPanel panelVisite
     */
    public void elementsPanelAvisiter() {
        carteBouton = new Boutons("Voir sur la carte"); // Mise en place du bouton
        // Ajout des options de formatage du texte
        panelVisite.add(carteBouton); // Ajout du JLabel dans le Jpanel panelVisite
    }

    /**
     * Méthode de mise en place des actions Listener
     */
    public void addActionListenerCI() {
        addQuitButtonListener();
        addSiteWebButtonListener();
        addCarteButtonListener();
    }

    private void addQuitButtonListener() {
        quit.addActionListener(e -> quitter());
    }

    private void addSiteWebButtonListener() {
        siteWebBoutons.addActionListener(e -> {
            if (siteWeb == null || siteWeb.isEmpty()) {
                throw new IllegalArgumentException("Le site web est null ou vide");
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

    private void addCarteButtonListener() {
        carteBouton.addActionListener(e -> {
            if (coordonnees == null || coordonnees.isEmpty()) {
                throw new IllegalArgumentException("Les coordonnées sont nulles ou vides");
            }
            Desktop desktop = Desktop.isDesktopSupported() ? Desktop.getDesktop() : null;
            if (desktop != null && desktop.isSupported(Desktop.Action.BROWSE)) {
                try {
                    desktop.browse(new URI("https://www.google.com/maps/place/" + coordonnees));
                } catch (Exception ex) {
                    // L'exception est lancée si l'URI est mal formée ou si l'action BROWSE n'est
                    // pas
                    throw new ErreurCritique(
                            "Veuillez vérifier les coordonnées fournies.",
                            PanelCarteIdentite.class,
                            new Exception("Erreur lors de l'ouverture de la carte", ex));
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
     * Quitter l'affichage de la carte d'identité
     */
    public void quitter() {
        frame.remove(elementsCI); // Enlever la carte d'identité de l'affichage global
        frame.setSize(1180, UIManagerConfigurateur.getHeight()); // Redimensionner la fenêtre
    }

    /**
     * Getter Nom du musée selectionné
     * 
     * @return Nom du musée selectionné en {@code String}
     */
    public String getNom() {
        return nom;
    }
}
