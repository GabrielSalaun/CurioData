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
import javax.swing.JScrollPane;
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
 * Représente un panneau d'affichage de la carte d'identité d'un musée au sein
 * de l'application.
 * <p>
 * La classe {@code PanelCarteIdentite} centralise l'affichage des informations
 * détaillées relatives à un musée, telles que son nom officiel, sa
 * localisation, ses thématiques, sa catégorie, sa protection éventuelle, et
 * permet également l'accès à des actions interactives comme l'ouverture de sa
 * localisation sur une carte ou l'accès à son site web.
 * </p>
 *
 * <h3>Caractéristiques principales :</h3>
 * <ul>
 * <li>Affichage structuré des données via plusieurs {@code JPanel} organisés en
 * sections (informations de base, autres informations, à découvrir, à
 * visiter).</li>
 * <li>Intégration de composants interactifs personnalisés (boutons, zones
 * défilantes, labels enrichis).</li>
 * <li>Gestion des événements utilisateur (clics sur boutons) avec redirections
 * vers des ressources externes (Google Maps, site Web).</li>
 * <li>Utilisation de styles configurables via {@code UIManagerConfigurateur}
 * pour harmoniser l'apparence graphique.</li>
 * </ul>
 *
 * <h3>Utilisation :</h3>
 * Cette classe est conçue pour être utilisée comme composant central dans une
 * interface utilisateur Swing, représentant un musée sélectionné dans un
 * catalogue ou une liste.
 *
 * @author CurioData
 * @version 1.0
 * @see javax.swing.JPanel
 * @see java.awt.Desktop
 * @see java.net.URI
 * @see java.awt.event.ActionListener
 */
public class PanelCarteIdentite {

    /**
     * Fenêtre principale de l'application.
     */
    private JFrame mainFrame;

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
    private JPanel elementCarteIdentite;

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
    GridBagConstraints layoutPresentation;

    /**
     * Getter pour le nom du musée sélectionné.
     *
     * @return Nom du musée sélectionné en {@code String}.
     */
    public String getNom() {
        return nom;
    }

    /**
     * Initialise un nouveau panneau de carte d'identité d'un musée pour l'affichage
     * dans l'interface graphique de l'application.
     * <p>
     * Ce panneau regroupe les principales informations relatives à un musée
     * (nom, localisation, domaine thématique, historique, etc.), transmises sous
     * forme de liste de chaînes de caractères. Il est intégré à une fenêtre Swing
     * de type {@link JFrame}, dont la taille est ajustée selon les paramètres de
     * configuration.
     * </p>
     *
     * <p>
     * La liste {@code museeInfoListe} doit contenir exactement 13 éléments, dans
     * l’ordre suivant :
     * <ol>
     * <li>Nom officiel du musée</li>
     * <li>Région</li>
     * <li>Département</li>
     * <li>Domaine thématique</li>
     * <li>Ville</li>
     * <li>Adresse</li>
     * <li>Date de création</li>
     * <li>Catégorie</li>
     * <li>Histoire</li>
     * <li>Thèmes</li>
     * <li>Protection bâtiment (oui/non)</li>
     * <li>Site web</li>
     * <li>Coordonnées géographiques</li>
     * </ol>
     * </p>
     *
     * @param frame          {@code JFrame} La fenêtre principale de l'application
     *                       dans laquelle s'affiche ce panneau.
     * @param museeInfoListe {@code List<String>} Liste des informations du musée à
     *                       afficher. Elle doit contenir 13 éléments.
     *
     */
    public PanelCarteIdentite(JFrame frame, List<String> museeInfoListe) {
        // Initialisation des attributs de la classe
        mainFrame = frame;
        nom = museeInfoListe.get(0);
        region = museeInfoListe.get(1);
        departement = museeInfoListe.get(2);
        domainethematique = museeInfoListe.get(3);
        ville = museeInfoListe.get(4);
        adresse = museeInfoListe.get(5);
        dateCreation = museeInfoListe.get(6);
        categorie = museeInfoListe.get(7);
        histoire = museeInfoListe.get(8);
        theme = museeInfoListe.get(9);
        protectionBatiment = museeInfoListe.get(10);
        siteWeb = museeInfoListe.get(11);
        coordonnees = museeInfoListe.get(12);
        // Définir la taille de la fenêtre
        mainFrame.setSize(UIManagerConfigurateur.getCarteIdWidth(), UIManagerConfigurateur.getApplicationHeight());
        layoutPresentation = new GridBagConstraints();

        initialisation(); // Initialiser les composants du panelCarteIdentité
    }

    /**
     * Initialise et configure l'ensemble des composants graphiques du panneau
     * d'identité du musée.
     * <p>
     * Cette méthode prépare l'affichage structuré des informations relatives à un
     * musée
     * (informations de base, informations complémentaires, contenu historique, lien
     * vers le site, etc.)
     * en les disposant dans un panneau latéral droit ({@code BorderLayout.EAST}) de
     * la fenêtre principale.
     * </p>
     *
     * <p>
     * Elle organise les composants à l'aide d'un {@link GridBagLayout} flexible et
     * ajoute :
     * <ul>
     * <li>Le titre principal (nom du musée en majuscules)</li>
     * <li>Des sous-sections avec titres : "Information de base", "Autres
     * informations", "À découvrir", "Visiter"</li>
     * <li>Les panels correspondants à chaque sous-section</li>
     * <li>Un bouton "Quitter" en bas du panneau</li>
     * </ul>
     * </p>
     *
     * <p>
     * La méthode effectue également :
     * <ul>
     * <li>La configuration des polices et couleurs via
     * {@code UIManagerConfigurateur}</li>
     * <li>L’ajout du panneau à la {@code JFrame} principale</li>
     * <li>Le rafraîchissement de l’affichage avec {@code revalidate()} et
     * {@code repaint()}</li>
     * <li>L’activation des gestionnaires d’événements utilisateur</li>
     * </ul>
     * </p>
     *
     * @see UIManagerConfigurateur Pour la configuration de l’apparence graphique.
     * @see JFrame Pour le conteneur principal d’affichage.
     * @see GridBagLayout Pour la mise en page flexible des éléments.
     */
    public void initialisation() {
        // Création du JPanel elementsCI qui rassemble tous les éléments de la carte
        // d'identité
        elementCarteIdentite = new JPanel();
        elementCarteIdentite.setBounds(UIManagerConfigurateur.getApplicationWidth(), 0, 400, 720); // Position + dimensions du JPanel
        elementCarteIdentite.setLayout(new GridBagLayout()); // Création d'un GridBagLayout (Une grille personnalisable)

        layoutPresentation.fill = GridBagConstraints.HORIZONTAL; // Les éléments prennent le plus d'espace horizontal
        layoutPresentation.weightx = 1.0; // S'agrandir sur x
        layoutPresentation.weighty = 1.0; // S'agrandir sur y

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
        initialisationAffichageButtonWeb();

        // JLabel qui représente le sous-titre 4 (A visiter :)
        JLabel aVisiterJLabel = new JLabel("Visiter : ", SwingConstants.CENTER);
        aVisiterJLabel.setFont(UIManagerConfigurateur.getTitreFont()); // Ajout options de formatage du texte
        initPanelVisite(); // Initialisation des éléments du sous-titre 4

        // Création du bouton Quitter
        quit = new Boutons("Quitter", UIManagerConfigurateur.getCouleurRouge(), Color.WHITE);

        // Ajout éléments au JPanel en précisant leur position dans la grille ainsi que
        // l'espace qu'ils prennent
        layoutPresentation.gridx = 0;
        layoutPresentation.gridy = 0;
        layoutPresentation.gridwidth = 2;
        elementCarteIdentite.add(titre, layoutPresentation);

        layoutPresentation.gridx = 0;
        layoutPresentation.gridy = 1;
        elementCarteIdentite.add(informationDeBaseJLabel, layoutPresentation);

        layoutPresentation.gridx = 0;
        layoutPresentation.gridy = 2;
        elementCarteIdentite.add(panelinfosDeBase, layoutPresentation);

        layoutPresentation.gridx = 0;
        layoutPresentation.gridy = 3;
        elementCarteIdentite.add(autreInfosJLabel, layoutPresentation);

        layoutPresentation.gridx = 0;
        layoutPresentation.gridy = 4;
        elementCarteIdentite.add(panelAutreinfos, layoutPresentation);

        layoutPresentation.gridx = 0;
        layoutPresentation.gridy = 5;
        elementCarteIdentite.add(aDecouvrirJLabel, layoutPresentation);

        layoutPresentation.gridx = 0;
        layoutPresentation.gridy = 6;
        layoutPresentation.fill = GridBagConstraints.BOTH;
        elementCarteIdentite.add(scrollBarHistoire, layoutPresentation);

        layoutPresentation.gridx = 0;
        layoutPresentation.gridy = 7;
        elementCarteIdentite.add(panelADecouvrir, layoutPresentation);

        layoutPresentation.gridx = 0;
        layoutPresentation.gridy = 8;
        elementCarteIdentite.add(aVisiterJLabel, layoutPresentation);

        layoutPresentation.gridx = 0;
        layoutPresentation.gridy = 9;
        elementCarteIdentite.add(siteWebBoutons, layoutPresentation);

        layoutPresentation.gridx = 0;
        layoutPresentation.gridy = 10;
        elementCarteIdentite.add(panelVisite, layoutPresentation);

        layoutPresentation.gridx = 0;
        layoutPresentation.gridy = 11;
        elementCarteIdentite.add(quit, layoutPresentation);

        // Ajout du JPanel à l'application
        mainFrame.add(elementCarteIdentite, BorderLayout.EAST);
        mainFrame.revalidate();
        mainFrame.repaint();
        initialisationAddActionListeners(); // Mise en place des actions listeners
    }

    /**
     * Initialise le composant d'affichage de l'histoire du musée avec un défilement
     * vertical.
     * <p>
     * Cette méthode crée un {@link JScrollPane} personnalisé contenant un
     * {@link JLabel} affichant l'histoire du musée, formatée pour s'adapter à une
     * largeur fixe. Le texte est encapsulé dans un bloc HTML afin d'assurer une
     * mise en forme correcte avec retour à la ligne automatique à 300 pixels.
     * </p>
     *
     * <p>
     * Le panneau de défilement est configuré comme suit :
     * <ul>
     * <li>Défilement vertical activé uniquement si nécessaire</li>
     * <li>Pas de défilement horizontal</li>
     * <li>Fond personnalisé via {@code UIManagerConfigurateur}</li>
     * <li>Contraintes de taille (minimale, préférée, maximale) pour assurer une
     * présentation lisible</li>
     * </ul>
     * </p>
     *
     * @see JScrollPane Pour l'affichage avec défilement.
     * @see JLabel Pour l'affichage du contenu textuel.
     * @see UIManagerConfigurateur Pour les paramètres d’apparence graphique.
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
     * Initialise le bouton d'accès au site web du musée.
     * <p>
     * Cette méthode vérifie la validité de l'URL fournie pour le site web du musée.
     * Si l'URL ne commence pas par un protocole valide (ex. {@code "https://"}),
     * elle est corrigée automatiquement. Ensuite, elle teste l’accessibilité du
     * site :
     * </p>
     * <ul>
     * <li>Si le site est accessible, un bouton standard intitulé {@code "SiteWeb"}
     * est affiché.</li>
     * <li>Si le site est inaccessible ou invalide, un bouton alternatif intitulé
     * {@code "SiteWeb non disponible"} est affiché.</li>
     * </ul>
     *
     * @see Traitements#valideURL(String) pour la validation de l’URL
     * @see Traitements#checkWebSite(String) pour la vérification de l’accessibilité
     *      du site
     * @see Boutons pour le composant personnalisé représentant un bouton dans
     *      l'interface graphique
     */
    public void initialisationAffichageButtonWeb() {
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
     * Initialise le panneau contenant les informations de base du musée.
     * <p>
     * Cette méthode crée un {@link JPanel} structuré en grille (3 lignes x 2
     * colonnes) destiné à afficher les informations essentielles du musée telles
     * que : nom, région, département, ville, adresse et date de création.
     * </p>
     * <p>
     * Le panneau est configuré avec des dimensions minimales, préférées et
     * maximales, et les composants sont ajoutés via un appel à la méthode
     * {@code elementspanelInfosDeBase()}. En cas d'erreur d'initialisation, une
     * exception de type {@code ErreurFatale} est levée.
     * </p>
     *
     * @throws ErreurFatale si une erreur survient lors de l'initialisation du
     *                      panneau.
     *
     * @see #elementspanelInfosDeBase() pour l’ajout des éléments dans le panneau
     * @see JPanel pour la gestion de l’interface graphique
     * @see GridLayout pour le positionnement des composants dans une grille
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
     * Initialise le panneau affichant des informations complémentaires sur le
     * musée.
     * <p>
     * Cette méthode crée un {@link JPanel} structuré en une grille de 1 ligne et 2
     * colonnes, destiné à afficher des données additionnelles comme la catégorie du
     * musée ou la protection du bâtiment.
     * </p>
     * <p>
     * Les composants sont ajoutés via la méthode
     * {@code elementsPanelAutresInfos()}. En cas d'échec lors de la création ou du
     * remplissage du panneau, une {@code ErreurFatale} est levée.
     * </p>
     *
     * @throws ErreurFatale si une erreur survient durant l'initialisation du
     *                      panneau.
     *
     * @see #elementsPanelAutresInfos() pour l’ajout des composants dans le panneau
     * @see JPanel pour la structure de l’interface
     * @see GridLayout pour l'organisation en grille
     */
    public void initPanelAutreinfos() {
        try {
            panelAutreinfos = new JPanel(); // Création du JPanel
            panelAutreinfos.setLayout(new GridLayout(1, 2)); // Créer une grille de 1 ligne et 2 colonnes
            elementsPanelAutresInfos(); // Appeler la méthode pour remplir le JPanel
        } catch (Exception e) {
            throw new ErreurFatale(
                    "Veuillez vérifier l'initialisation du panel d'autres informations.",
                    PanelCarteIdentite.class,
                    new Exception("Erreur lors de l'initialisation du panel d'autres informations"));
        }
    }

    /**
     * Initialise le panneau affichant les éléments à découvrir dans le musée.
     * <p>
     * Cette méthode instancie un {@link JPanel} organisé sous forme de grille (1
     * ligne, 2 colonnes), destiné à contenir des informations complémentaires
     * telles que les collections ou objets d'intérêt du musée.
     * </p>
     * <p>
     * Le panneau est ensuite rempli via la méthode
     * {@code elementsPanelADecouvrir()}. En cas d’erreur pendant l’instanciation ou
     * le remplissage, une {@code ErreurFatale} est levée.
     * </p>
     *
     * @throws ErreurFatale si une erreur survient lors de l'initialisation du
     *                      panneau.
     *
     * @see #elementsPanelADecouvrir() pour l’ajout du contenu à découvrir
     * @see JPanel pour la structure de l’interface
     * @see GridLayout pour la disposition des composants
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
     * Initialise le panneau affichant les informations liées à la visite du musée.
     * <p>
     * Cette méthode crée un {@link JPanel} avec une grille de 2 lignes et 1
     * colonne. Ce panneau est destiné à contenir des informations pratiques sur la
     * visite, comme les horaires ou les tarifs d'entrée.
     * </p>
     * <p>
     * Une fois le panneau créé, il est rempli avec des éléments via la méthode
     * {@code elementsPanelVisiter()}. En cas d'erreur lors de l'initialisation ou
     * du remplissage du panneau, une {@code ErreurFatale} est levée.
     * </p>
     *
     * @throws ErreurFatale si une erreur survient pendant l'initialisation du
     *                      panneau.
     *
     * @see #elementsPanelVisiter() pour l'ajout des informations liées à la visite
     * @see JPanel pour la structure du panneau
     * @see GridLayout pour la disposition des éléments
     */
    public void initPanelVisite() {
        try {
            panelVisite = new JPanel(); // Créer le JPanel
            panelVisite.setLayout(new GridLayout(2, 1)); // Créer une grille de 2 lignes et 1 colonne
            elementsPanelVisiter(); // Lancer la méthode pour remplir le JPanel
        } catch (Exception e) {
            throw new ErreurFatale(
                    "Veuillez vérifier l'initialisation du panel à visiter.",
                    PanelCarteIdentite.class,
                    new Exception("Erreur lors de l'initialisation du panel à visiter"));
        }
    }

    /**
     * Ajoute les éléments d'information de base du musée (Nom, Région, Département,
     * Domaine Thématique, Ville, Adresse) dans le panneau {@link JPanel}
     * {@code panelinfosDeBase}.
     * <p>
     * Cette méthode crée des {@link JLabel} pour chaque élément d'information du
     * musée et les ajoute dans un {@code JPanel} à l'aide de la méthode
     * {@code add()}. Les informations sont présentées sous forme de texte formaté,
     * avec des sauts de ligne si nécessaire. Le domaine thématique est affiché dans
     * un {@link JScrollPane} avec une barre de défilement verticale.
     * </p>
     * <p>
     * En cas de longueur excessive de certains textes, des retours à la ligne sont
     * effectués, par exemple pour le nom, le domaine thématique et l'adresse.
     * </p>
     *
     * @see #panelinfosDeBase pour le {@link JPanel} qui contient les informations
     *      de base
     * @see JLabel pour la création des étiquettes d'information
     * @see JScrollPane pour l'affichage du domaine thématique avec une barre de
     *      défilement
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
     * Ajoute les éléments d'autres informations du musée (Année de création,
     * Catégorie) dans le panneau {@link JPanel} {@code panelAutreinfos}.
     * <p>
     * Cette méthode crée des {@link JLabel} pour afficher l'année de création et la
     * catégorie du musée, puis les ajoute au {@code JPanel}
     * {@code panelAutreinfos}. Chaque élément est formaté en HTML pour être affiché
     * sous forme de texte avec un intitulé en gras suivi de la valeur
     * correspondante.
     * </p>
     *
     * @see #panelAutreinfos pour le {@link JPanel} qui contient les informations
     *      supplémentaires du musée
     * @see JLabel pour la création des étiquettes d'information
     */
    public void elementsPanelAutresInfos() {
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
     * Ajoute les éléments relatifs aux thématiques et à la protection du musée
     * dans le panneau {@link JPanel} {@code panelADecouvrir}.
     * <p>
     * Cette méthode crée deux {@link JLabel} pour afficher la thématique du musée
     * et les informations sur la protection du bâtiment. La thématique est affichée
     * avec une barre de défilement verticale si nécessaire, tandis que la
     * protection du bâtiment est simplement affichée sous forme de texte.
     * </p>
     * <p>
     * Un bordure personnalisée est également appliquée au {@code panelADecouvrir}
     * pour mieux délimiter son contenu.
     * </p>
     *
     * @see #panelADecouvrir pour le {@link JPanel} contenant les informations à
     *      découvrir du musée
     * @see JLabel pour la création des étiquettes d'information
     * @see Scrollpane pour l'intégration d'un panneau défilant pour l'affichage de
     *      la thématique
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
     * Ajoute un bouton permettant de voir le musée sur une carte dans le panneau
     * {@link JPanel} {@code panelVisite}.
     * <p>
     * Cette méthode crée un bouton intitulé "Voir sur la carte" et l'ajoute au
     * panneau {@code panelVisite}. Ce bouton permet à l'utilisateur d'afficher la
     * localisation du musée sur une carte.
     * </p>
     *
     * @see #panelVisite pour le {@link JPanel} contenant le bouton de visite
     * @see Boutons pour la classe personnalisée utilisée pour créer le bouton
     */
    public void elementsPanelVisiter() {
        carteBouton = new Boutons("Voir sur la carte"); // Mise en place du bouton
        // Ajout des options de formatage du texte
        panelVisite.add(carteBouton); // Ajout du JLabel dans le JPanel panelVisite
    }

    /**
     * Méthode d'initialisation et d'ajout des écouteurs d'événements (action
     * listeners) aux boutons du panneau.
     * <p>
     * Cette méthode associe des actions aux boutons présents dans le panneau,
     * notamment les boutons pour quitter l'application, accéder au site web du
     * musée et voir le musée sur la carte. Chaque bouton est lié à une méthode
     * spécifique qui définit l'action à effectuer lorsqu'un bouton est cliqué.
     * </p>
     *
     * @see #actionListenerButtonQuit() pour l'action liée au bouton "Quitter"
     * @see #actionListenerButtonWeb() pour l'action liée au bouton "Site Web"
     * @see #actionListenerButtonCarte() pour l'action liée au bouton
     *      "Voir sur la carte"
     */
    public void initialisationAddActionListeners() {
        // Ajout des actions listeners aux boutons
        // Quitter, Site Web et Carte
        actionListenerButtonQuit();
        actionListenerButtonWeb();
        actionListenerButtonCarte();
    }

    /**
     * Ajoute un écouteur d'action au bouton "Quitter" afin de gérer l'événement de
     * fermeture de l'application.
     * <p>
     * Lorsqu'un utilisateur clique sur le bouton "Quitter", cette méthode appelle
     * la méthode {@link #quitter()}, qui effectue les actions nécessaires pour
     * quitter l'application, comme fermer la fenêtre ou libérer des ressources.
     * </p>
     */
    private void actionListenerButtonQuit() {
        quit.addActionListener(e -> quitter());
    }

    /**
     * Ferme et retire l'affichage du panneau de la carte d'identité de l'interface
     * utilisateur.
     * <p>
     * Cette méthode supprime le panneau {@link #elementCarteIdentite} de la fenêtre
     * principale {@link #mainFrame}. Elle redimensionne également la fenêtre
     * principale en ajustant sa taille, permettant ainsi de revenir à l'affichage
     * précédent.
     * </p>
     */
    public void quitter() {
        mainFrame.remove(elementCarteIdentite); // Enlever la carte d'identité de l'affichage global
        mainFrame.setSize(UIManagerConfigurateur.getApplicationWidth(), UIManagerConfigurateur.getApplicationHeight()); // Redimensionner
                                                                                                                        // la
                                                                                                                        // fenêtre
    }

    /**
     * Ajoute un écouteur d'événements (ActionListener) au bouton "Site Web"
     * permettant d'ouvrir l'URL spécifiée dans un navigateur.
     * <p>
     * Cette méthode vérifie d'abord si l'URL fournie est valide et non vide.
     * Ensuite, elle tente d'ouvrir l'URL dans le navigateur par défaut en utilisant
     * l'action "BROWSE" de la classe {@link Desktop}, si cette action est supportée
     * par le système d'exploitation.
     * <p>
     * Si l'URL est invalide, vide ou si une erreur survient lors de l'ouverture du
     * site web, une exception {@link ErreurCritique} est lancée avec des détails
     * appropriés.
     * </p>
     *
     * @throws ErreurCritique Si l'URL fournie est invalide, si le système
     *                        d'exploitation ne supporte pas l'action BROWSE,
     *                        ou si une erreur se produit lors de l'ouverture de
     *                        l'URL dans le navigateur.
     */
    private void actionListenerButtonWeb() {
        siteWebBoutons.addActionListener(e -> {
            // Vérifier si le site web est accessible
            if (siteWeb == null || siteWeb.isEmpty()) {
                throw new ErreurCritique(
                        "Veuillez vérifier l'URL fournie.",
                        PanelCarteIdentite.class,
                        new IllegalArgumentException("L'URL est nulle ou vide"));
            }

            // Vérifie si le desktop est supporté et si l'action BROWSE est supportée
            // par le système d'exploitation
            Desktop desktop = Desktop.isDesktopSupported() ? Desktop.getDesktop() : null;

            if (desktop != null && desktop.isSupported(Desktop.Action.BROWSE)) {
                try { // Vérifier si l'URL est valide
                    desktop.browse(new URI(siteWeb));
                } catch (Exception ex) {
                    // L'exception est lancée si l'URI est mal formée ou si l'action BROWSE n'est
                    // pas supportée
                    // throw new ErreurCritique(
                    // "Veuillez vérifier l'URL fournie.",
                    // PanelCarteIdentite.class,
                    // new Exception("Erreur lors de l'ouverture du site web", ex));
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
     * Ajoute un écouteur d'événements (ActionListener) au bouton "Carte" permettant
     * d'ouvrir la carte de localisation dans un navigateur en utilisant les
     * coordonnées géographiques spécifiées.
     * <p>
     * Cette méthode vérifie d'abord que les coordonnées géographiques sont valides
     * et non vides. Si elles sont valides, elle tente d'ouvrir Google Maps dans le
     * navigateur par défaut en utilisant l'action "BROWSE" de la classe
     * {@link Desktop}, en passant les coordonnées dans l'URL de Google Maps.
     * </p>
     * <p>
     * Si les coordonnées sont invalides, vides ou si une erreur survient lors de
     * l'ouverture de la carte, une exception {@link ErreurCritique} est lancée avec
     * des informations détaillées.
     * </p>
     *
     * @throws ErreurCritique Si les coordonnées sont nulles, vides, ou si le
     *                        système d'exploitation ne supporte pas l'action
     *                        BROWSE, ou encore si une erreur se produit lors de
     *                        l'ouverture de l'URL de la carte dans le navigateur.
     */
    private void actionListenerButtonCarte() {
        carteBouton.addActionListener(e -> {
            // Vérifier si les coordonnées sont valides
            if (coordonnees == null || coordonnees.isEmpty()) {
                throw new ErreurCritique(
                        "Veuillez vérifier les coordonnées fournies.",
                        PanelCarteIdentite.class,
                        new IllegalArgumentException("Les coordonnées sont nulles ou vides"));
            }

            // Vérifie si le desktop est supporté et si l'action BROWSE est supportée
            // par le système d'exploitation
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
}
