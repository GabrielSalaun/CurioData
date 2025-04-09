package src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URI;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.elements.Boutons;
import src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.elements.Scrollpane;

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
    private JPanel elementsCI;

    private JPanel panelinfosDeBase;
    private JPanel panelAutreinfos;
    private JPanel panelADecouvrir;
    private JPanel panelVisite;

    // Histoire du musée
    private Scrollpane scrollBarHistoire;
    private Scrollpane scrollBarthem;

    // Quitter la fenetre
    private JButton quit;
    private Boutons siteWebBoutons;
    private Boutons carteBouton;
    //private JLabel carteLabel;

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

        frame.setSize(1480, 720); // Redimensionner l'application
        initialisation(); // intialiser les composants du panelCarteIdentité
    }


    /**
     * Méthode de mise en place des éléments du Jpanel
     */
    public void initialisation() {

        elementsCI = new JPanel(); // Création du Jpanel elementsCI qui rassemble tous les elements de la carte d'identité
        elementsCI.setBounds(1080, 0, 400, 720); // Position + dimensions du Jpanel
        elementsCI.setBackground(InterfaceUtilisateur.couleurBackground2); // Couleur de fond
        elementsCI.setLayout(new GridBagLayout()); // Création d'un GridBagLayout (Une grille personnalisable)

        gbc.fill = GridBagConstraints.HORIZONTAL; // Les éléments prenent le plus d'espace horizontal
        gbc.weightx = 1.0; // s'agrandir sur x
        gbc.weighty = 1.0; // s'agrandir sur y

        JLabel titre = new JLabel(nom.toUpperCase(), JLabel.CENTER); // JLabel qui représente le titre du Jpanel avec le nom du musée en majuscule
        titre.setFont(InterfaceUtilisateur.titresFonts); // Ajout options de formatage du texte

        JLabel informationDeBaseJLabel = new JLabel("Information de base :", JLabel.CENTER); // JLabel qui représente le sous-titre 1 (Informations de base :)
        informationDeBaseJLabel.setFont(InterfaceUtilisateur.titresFonts); // Ajout options de formatage du texte
        initPanelInfosDeBase(); // initialisation des éléments du sous-titre 1 

        JLabel autreInfosJLabel = new JLabel("Autres informations :", JLabel.CENTER); // JLabel qui représente le sous-titre 2 (Autres Informations :)
        autreInfosJLabel.setFont(InterfaceUtilisateur.titresFonts); // Ajout options de formatage du texte
        initPanelAutreinfos(); // Initialisation des éléments du sous-titre 2

        JLabel aDecouvrirJLabel = new JLabel("A Découvrir : ", JLabel.CENTER); // JLabel qui représente le sous-titre 3 (A decouvrir : )
        aDecouvrirJLabel.setFont(InterfaceUtilisateur.titresFonts); // Ajout options de formatage du texte

        // Initialisation des éléments du sous-titre 3
        initHistoire();
        initPanelADecouvrir();
        jTextLabelSiteWeb();

        JLabel aVisiterJLabel = new JLabel("Visiter : ", JLabel.CENTER); // JLabel qui représente le sous-titre 4 (A visiter :)
        aVisiterJLabel.setFont(InterfaceUtilisateur.titresFonts); // Ajout options de formatage du texte
        initPanelVisite(); // Initialisation des éléments du sous-titre 4

        quit = new Boutons("Quitter", InterfaceUtilisateur.couleurRouge, Color.white); // Création du Bouton Quitter

        // Ajout elements au JPanel en précisant leur position dans la grille ainsi que l'espace qu'ils prenent 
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
        //gbc.gridwidth = 2;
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
        gbc.gridy = 13;
        elementsCI.add(quit, gbc);

        // Ajout du Jpanel a l'application
        frame.add(elementsCI, BorderLayout.EAST);

        frame.revalidate();
        frame.repaint();
        addActionListenerCI(); // Mise en place des actions listeners
    }

    /**
     * Initialisation du JCrollPane de l'histoire du musée
     */
    public void initHistoire(){
        // JLabel qui contient l'histoire du musée, ajout d'un retour a la ligne lorsque la ligne fait plus de 300px
        JLabel historieJLabel = new JLabel("<html><div style ='width:300px'> &nbsp; Histoire : " + histoire + "</div></html>");
        //historieJLabel.setBackground(InterfaceUtilisateur.couleurBackground1);
        historieJLabel.setFont(InterfaceUtilisateur.corpsFonts);

        // Ajout d'une scroll bar pour l'affichage de l'histoire
        scrollBarHistoire = new Scrollpane(historieJLabel,
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,  // Afficher la barre verticale seulement si nécessaire
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER); // Ne pas afficher de bar horizontal

        scrollBarHistoire.getViewport().setBackground(InterfaceUtilisateur.couleurBackground2); // Changer la couleur de fond

        // Définir une taille minimale et maximale pour le JScrollPane
        scrollBarHistoire.setMinimumSize(new Dimension(400, 50)); // Taille minimale
        scrollBarHistoire.setPreferredSize(new Dimension(400, 100)); // Taille préférée
        scrollBarHistoire.setMaximumSize(new Dimension(400, 300)); // Taille maximale
    }

    /** 
     * Méthode de création du Bouton siteWeb 
     */
    public void jTextLabelSiteWeb() {
        siteWebBoutons = new Boutons("SiteWeb");
        
    }

    /**
     * Méthode de création du Jpanel panelinfosDeBase ainsi que l'appel de la méthode pour remplir elementspanelInfosDeBase
     */
    public void initPanelInfosDeBase() {
        panelinfosDeBase = new JPanel(); // Création du Jpanel
        panelinfosDeBase.setBackground(InterfaceUtilisateur.couleurBackground2); // Couleur de fond
        panelinfosDeBase.setLayout(new GridLayout(3, 2)); // Création d'une grille de 3 lignes et 2 colonnes

        // Définir tailles du JPanel
        panelinfosDeBase.setMinimumSize(new Dimension(400, 200)); // Taille minimal du Jpanel
        panelinfosDeBase.setPreferredSize(new Dimension(400, 200)); // Taille préféré
        panelinfosDeBase.setMaximumSize(new Dimension(400, 300)); // Taille Maximal

        elementspanelInfosDeBase(); //Appeler méthode pour remplir le Jpanel

    }

    /**
     * Méthode de création du JPanel panelAutreinfos ainsi que l'appel de la méthode pour le remplir elementspanelAutresInfos
     */
    public void initPanelAutreinfos() {
        panelAutreinfos = new JPanel(); // création du JPanel
        panelAutreinfos.setBackground(InterfaceUtilisateur.couleurBackground2); // couleur de fond
        panelAutreinfos.setLayout(new GridLayout(1, 2)); // créer une grille de 1 ligne et 2 colonnes
        elementspanelAutresInfos(); // Appeler la méthode pour remplir le Jpanel
    }

    /**
     * Méthode de création du Jpanel panelADecouvrir ainsi que l'appel de la méthode pour le remplir elementsPanelADecouvir
     */
    public void initPanelADecouvrir() {
        panelADecouvrir = new JPanel(); // Création du Jpanel
        panelADecouvrir.setBackground(InterfaceUtilisateur.couleurBackground2); // Couleur de fond
        panelADecouvrir.setLayout(new GridLayout(1, 2)); // Créer une grille de 1 ligne et 2 colonnes
        elementsPanelADecouvrir(); // Appeler la méthode pour remplir le Jpanel

    }

    /**
     * Méthode de création du Jpanel panelVisite ainsi que l'appel de la méthode pour le remplir elementsPanelAVisister
     */
    public void initPanelVisite() {
        panelVisite = new JPanel(); // Créer Le Jpanel
        panelVisite.setBackground(InterfaceUtilisateur.couleurBackground2); // Couleur de fond
        panelVisite.setLayout(new GridLayout(2, 1)); // Créer une grille de 2 lignes et 1 colonne
        elementsPanelAvisiter(); // Lancer la méthode pour remplir le Jpanel
    }

    /**
     * Méthode d'ajout des éléments (Nom + région + departement + domainethématique + ville + adresse) dans le JPanel panelInfosDeBase
     */
    public void elementspanelInfosDeBase() {
        // Mise en forme du nom du musée dans un Jlabel : titre + nom
        //Retour a la ligne si la longueur d'une ligne est supérieur a 150px
        JLabel nomJLabel = new JLabel("<html><div style='width:150px'> &nbsp;&nbsp; Nom Officiel : " + nom + "</div></html>");

        // Mise en forme de la région du musée dans un JLabel : titre + région
        JLabel regionJLabel = new JLabel("  Région : " + region);
        
        //Mise en forme du département du musée dans un Jlabel : titre + département
        JLabel departementJLabel = new JLabel("  Département : " + departement);

        // Mise en forme du domaine thématique du musée dans un JLabel : titre + domaines thématiques
        // Retour a la ligne si longueur d'une ligne > 150px
        JLabel domaineThematiqueJLabel = new JLabel("<html><div style = 'width:150px'> &nbsp;&nbsp; Domaine Thématique : " + domainethematique + "</div></html>");

        // Mise en forme ville du musée dans un Jlabel : titre + ville
        JLabel villeJLabel = new JLabel("  Ville : " + ville);

        // Mise en forme de l'adresse du musée dans un Jlabel : titre : adresse
        JLabel adressJLabel = new JLabel("  Adresse : " + adresse);

        // Mise en place des options de formatage du texte des elements 
        nomJLabel.setFont(InterfaceUtilisateur.corpsFonts);
        regionJLabel.setFont(InterfaceUtilisateur.corpsFonts);
        departementJLabel.setFont(InterfaceUtilisateur.corpsFonts);
        domaineThematiqueJLabel.setFont(InterfaceUtilisateur.corpsFonts);
        villeJLabel.setFont(InterfaceUtilisateur.corpsFonts);
        adressJLabel.setFont(InterfaceUtilisateur.corpsFonts);

        // Ajout des éléments crées dans le Jpanel panelinfosDeBase
        panelinfosDeBase.add(nomJLabel);
        panelinfosDeBase.add(regionJLabel);
        panelinfosDeBase.add(departementJLabel);
        panelinfosDeBase.add(domaineThematiqueJLabel);
        panelinfosDeBase.add(villeJLabel);
        panelinfosDeBase.add(adressJLabel);
    }

    /**
     * Méthode d'ajout des éléments (Année de création + Catégorie) dans le Jpanel panelAutresinfos
     */
    public void elementspanelAutresInfos() {
        // Mise en place de l'année de création dans un Jlabel : titre + date
        JLabel anneesDeCreationJLabel = new JLabel("  Année de Création : " + dateCreation);

        // Mise en place de la catégorie du musée dans un Jlabel : titre + catégorie
        JLabel categorieJLabel = new JLabel("  Catégorie : " + categorie);

        // Mise en place des options de formatage du texte
        anneesDeCreationJLabel.setFont(InterfaceUtilisateur.corpsFonts);
        categorieJLabel.setFont(InterfaceUtilisateur.corpsFonts);

        // Ajout des éléments au Jpanel panelAutreinfos
        panelAutreinfos.add(anneesDeCreationJLabel);
        panelAutreinfos.add(categorieJLabel);
    }

    /**
     * Méthode d'ajout des éléments (Thématiques + Protection du musée) dans le Jpanel panelADecouvrir
     */
    public void elementsPanelADecouvrir() {
        // Mise place des thématiques dans un Jlabel avec titre + élément, ainsi qu'un retour a la ligne lorsque celle-ci fait plus de 150px
        JLabel themJLabel = new JLabel("<html><div style = 'width:150px'> &nbsp; Thème : " + theme + "</div></html>"); 
        // Options de formatage du texte
        themJLabel.setFont(InterfaceUtilisateur.corpsFonts);

        // Ajout d'une scroll bar pour l'affichage des themes
        scrollBarthem = new Scrollpane(themJLabel,
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,  // Afficher la barre verticale seulement si nécessaire
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER); // Ne pas afficher de bar horizontal

        scrollBarthem.getViewport().setBackground(InterfaceUtilisateur.couleurBackground2); // Changer la couleur de fond

        // Définir une taille minimale et maximale pour le JScrollPane
        scrollBarthem.setMinimumSize(new Dimension(150, 50)); // Taille minimale
        scrollBarthem.setPreferredSize(new Dimension(150, 100)); // Taille préférée
        scrollBarthem.setMaximumSize(new Dimension(150, 150)); // Taille maximale

        // Mise en place de la protection du batiment, titre + booléen
        JLabel protectionJLabel = new JLabel("  Protection Batiment : " + protectionBatiment);

        // Mise en place des options de formatage du texte 
        protectionJLabel.setFont(InterfaceUtilisateur.corpsFonts);

        // Ajouter les éléments au JPanel panelADecouvrir
        panelADecouvrir.add(scrollBarthem);
        panelADecouvrir.add(protectionJLabel);
    }

    /**
     * Méthode d'ajout des éléments dans le JPanel panelVisite
     */
    public void elementsPanelAvisiter() {
        carteBouton = new Boutons("Voir sur la carte"); // Mise en place du bouton

        //carteLabel.setFont(InterfaceUtilisateur.corpsFonts); // Ajout des options de formatage du texte

        panelVisite.add(carteBouton); // Ajout du JLabel dans le Jpanel panelVisite
    }

    /**
     * Méthode de mise en place des actions Listener
     */
    public void addActionListenerCI() {
        // Action Listener du Bouton quitter
        quit.addActionListener(new ActionListener() {

            /**
             * Si clique, alors lancer la méthode quitter
             */
            @Override
            public void actionPerformed(ActionEvent e) {
                quitter();
            }

        });

        // Action Listener du Bouton siteWeb
        siteWebBoutons.addActionListener(new ActionListener() {
        
            /**
             * Action Listener du bouton siteWeb, si clique, alors ouverture du site web du musée
             * 
             * @param e
             */
            @Override
            public void actionPerformed(ActionEvent e) {
                Desktop desktop = Desktop.isDesktopSupported() ? Desktop.getDesktop() : null;
                if (desktop != null && desktop.isSupported(Desktop.Action.BROWSE)) {
                    try {
                        desktop.browse(
                                new URI("https://" + siteWeb));
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }
            }
        });

        //Mouse Listener du JLabel carteLabel
        carteBouton.addActionListener(new ActionListener() {

            /**
             * Detection de clique sur le Jlabel, puis ouverture de la position GPs du musée sur google map 
             * 
             * @param e
             */
            @Override
            public void actionPerformed(ActionEvent e) {
                Desktop desktop = Desktop.isDesktopSupported() ? Desktop.getDesktop() : null;
                if (desktop != null && desktop.isSupported(Desktop.Action.BROWSE)) {
                    try {
                        desktop.browse(
                                new URI("https://www.google.com/maps/place/" + coordonnees));
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }
            }
        });
    }

    /**
     * Quitter l'affichage de la carte d'identité
     */
    public void quitter() {
        frame.remove(elementsCI); // Enlever la carte d'identité de l'affichage global
        frame.setSize(1080, 720); // Redimensionner la fenêtre 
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
