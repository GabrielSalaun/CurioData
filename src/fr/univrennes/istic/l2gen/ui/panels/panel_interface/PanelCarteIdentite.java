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

/**
 * La classe {@code PanelCarteIdentite}.
 * <p>
 * Cette classe représente un panneau de carte d'identité qui affiche les informations détaillées
 * d'un musée sélectionné. Elle permet de visualiser diverses informations telles que le nom,
 * la région, le département, les domaines thématiques, l'adresse, l'année de création, la catégorie,
 * l'histoire, les thèmes, la protection du bâtiment, le site web et les coordonnées du musée.
 * </p>
 *
 * @author Groupe A
 */
public class PanelCarteIdentite {

    /**
     * Fenêtre de l'application.
     */
    private JFrame frame;

    /**
     * Données du musée sélectionné.
     */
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

    /**
     * Panneaux pour organiser les éléments de la carte d'identité.
     */
    private JPanel elementsCI;
    private JPanel panelinfosDeBase;
    private JPanel panelAutreinfos;
    private JPanel panelADecouvrir;
    private JPanel panelVisite;

    /**
     * JScrollPanes pour les éléments défilants.
     */
    private Scrollpane scrollBarDomaineThem;
    private Scrollpane scrollBarHistoire;
    private Scrollpane scrollBarThem;

    /**
     * Boutons pour les actions.
     */
    private JButton quit;
    private Boutons siteWebBoutons;
    private Boutons carteBouton;

    /**
     * Indique si le site web est accessible.
     */
    private boolean siteAccessible;

    /**
     * Contraintes pour le GridBagLayout.
     */
    private GridBagConstraints gbc = new GridBagConstraints();

    /**
     * Constructeur de l'objet PanelCarteIdentite.
     *
     * @param f {@code JFrame} qui représente la fenêtre globale de l'application.
     * @param l {@code List<String>} Liste des informations du musée.
     */
    public PanelCarteIdentite(JFrame f, List<String> l) {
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
        frame.setSize(UIManagerConfigurateur.getCarteIdWidth(), UIManagerConfigurateur.getApplicationHeight());

        initialisation();
    }

    /**
     * Méthode de mise en place des éléments du JPanel.
     */
    public void initialisation() {
        elementsCI = new JPanel();
        elementsCI.setBounds(1180, 0, 400, 720);
        elementsCI.setLayout(new GridBagLayout());

        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;

        JLabel titre = new JLabel(nom.toUpperCase(), SwingConstants.CENTER);
        titre.setFont(UIManagerConfigurateur.getTitreFont());

        JLabel informationDeBaseJLabel = new JLabel("Information de base :", SwingConstants.CENTER);
        informationDeBaseJLabel.setFont(UIManagerConfigurateur.getTitreFont());
        initPanelInfosDeBase();

        JLabel autreInfosJLabel = new JLabel("Autres informations :", SwingConstants.CENTER);
        autreInfosJLabel.setFont(UIManagerConfigurateur.getTitreFont());
        initPanelAutreinfos();

        JLabel aDecouvrirJLabel = new JLabel("A Découvrir : ", SwingConstants.CENTER);
        aDecouvrirJLabel.setFont(UIManagerConfigurateur.getTitreFont());

        initHistoire();
        initPanelADecouvrir();
        jTextLabelSiteWeb();

        JLabel aVisiterJLabel = new JLabel("Visiter : ", SwingConstants.CENTER);
        aVisiterJLabel.setFont(UIManagerConfigurateur.getTitreFont());
        initPanelVisite();

        quit = new Boutons("Quitter", UIManagerConfigurateur.getCouleurRouge(), Color.WHITE);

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

        frame.add(elementsCI, BorderLayout.EAST);
        frame.revalidate();
        frame.repaint();
        addActionListenerCI();
    }

    /**
     * Initialisation du JScrollPane de l'histoire du musée.
     */
    public void initHistoire() {
        JLabel historieJLabel = new JLabel(
                "<html><div style ='width:300px'> &nbsp; <strong>Histoire </strong>: " + histoire
                        + "</div></html>");

        scrollBarHistoire = new Scrollpane(historieJLabel,
                ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED,
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        scrollBarHistoire.getViewport().setBackground(UIManagerConfigurateur.getCouleurBackground2());

        scrollBarHistoire.setMinimumSize(new Dimension(400, 50));
        scrollBarHistoire.setPreferredSize(new Dimension(400, 100));
        scrollBarHistoire.setMaximumSize(new Dimension(400, 300));
    }

    /**
     * Méthode de création du bouton siteWeb.
     */
    public void jTextLabelSiteWeb() {
        try {
            if (!Traitements.valideURL(siteWeb)) {
                siteWeb = "https://" + siteWeb;
            }

            siteAccessible = Traitements.checkWebSite(siteWeb);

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
     * Méthode de création du JPanel panelinfosDeBase ainsi que l'appel de la
     * méthode pour remplir elementsPanelInfosDeBase.
     */
    public void initPanelInfosDeBase() {
        try {
            panelinfosDeBase = new JPanel();
            panelinfosDeBase.setLayout(new GridLayout(3, 2));

            panelinfosDeBase.setMinimumSize(new Dimension(400, 200));
            panelinfosDeBase.setPreferredSize(new Dimension(400, 200));
            panelinfosDeBase.setMaximumSize(new Dimension(400, 300));

            elementspanelInfosDeBase();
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
            panelAutreinfos = new JPanel();
            panelAutreinfos.setLayout(new GridLayout(1, 2));
            elementspanelAutresInfos();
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
            panelADecouvrir = new JPanel();
            panelADecouvrir.setLayout(new GridLayout(1, 2));
            elementsPanelADecouvrir();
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
            panelVisite = new JPanel();
            panelVisite.setLayout(new GridLayout(2, 1));
            elementsPanelAvisiter();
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
        JLabel nomJLabel = new JLabel(
                "<html><div style='width:150px'> &nbsp; <strong>Nom Officiel </strong>: " + nom + "</div></html>");

        JLabel regionJLabel = new JLabel("<html>  &nbsp;<strong> Région </strong>: " + region + "</html>");

        JLabel departementJLabel = new JLabel(
                "<html> &nbsp; <strong>Département </strong>: " + departement + "</html>");

        JLabel domaineThematiqueJLabel = new JLabel(
                "<html><div style = 'width:150px'> &nbsp; <strong> Domaine Thématique </strong>: " + domainethematique
                        + "</div></html>");

        scrollBarDomaineThem = new Scrollpane(domaineThematiqueJLabel,
                ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED,
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        scrollBarDomaineThem.getViewport().setBackground(UIManagerConfigurateur.getCouleurBackground2());

        JLabel villeJLabel = new JLabel("<html>  &nbsp;<strong>Ville </strong>: " + ville + "</html>");

        JLabel adressJLabel = new JLabel("<html>  &nbsp;<strong>Adresse</strong> : " + adresse + "</html>");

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
        JLabel anneesDeCreationJLabel = new JLabel(
                "<html> &nbsp; <strong>Année de Création</strong> : " + dateCreation + "</html>");

        JLabel categorieJLabel = new JLabel("<html>  &nbsp; <strong>Catégorie</strong> : " + categorie + "</html>");

        panelAutreinfos.add(anneesDeCreationJLabel);
        panelAutreinfos.add(categorieJLabel);
    }

    /**
     * Méthode d'ajout des éléments (Thématiques + Protection du musée) dans le
     * JPanel panelADecouvrir.
     */
    public void elementsPanelADecouvrir() {
        JLabel themJLabel = new JLabel(
                "<html><div style = 'width:150px'> &nbsp; <strong> Thème </strong>: " + theme + "</div></html>");

        scrollBarThem = new Scrollpane(themJLabel,
                ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED,
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        scrollBarThem.getViewport().setBackground(UIManagerConfigurateur.getCouleurBackground2());

        scrollBarThem.setMinimumSize(new Dimension(150, 50));
        scrollBarThem.setPreferredSize(new Dimension(150, 100));
        scrollBarThem.setMaximumSize(new Dimension(150, 150));

        JLabel protectionJLabel = new JLabel(
                "<html> &nbsp; <strong> Protection Batiment</strong> : " + protectionBatiment + "</html>");

        panelADecouvrir.add(scrollBarThem);
        panelADecouvrir.add(protectionJLabel);
    }

    /**
     * Méthode d'ajout des éléments dans le JPanel panelVisite.
     */
    public void elementsPanelAvisiter() {
        carteBouton = new Boutons("Voir sur la carte");
        panelVisite.add(carteBouton);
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
     * Ajoute un écouteur d'action au bouton Quitter.
     */
    private void addQuitButtonListener() {
        quit.addActionListener(e -> quitter());
    }

    /**
     * Ajoute un écouteur d'action au bouton Site Web.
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
                    throw new ErreurCritique(
                            "Veuillez vérifier l'URL fournie.",
                            PanelCarteIdentite.class,
                            new Exception("Erreur lors de l'ouverture du site web", ex));
                }
            } else {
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
                    throw new ErreurCritique(
                            "Veuillez vérifier les coordonnées fournies.",
                            PanelCarteIdentite.class,
                            new Exception("Erreur lors de l'ouverture de la carte"));
                }
            } else {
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
        frame.remove(elementsCI);
        frame.setSize(1180, UIManagerConfigurateur.getApplicationHeight());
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
