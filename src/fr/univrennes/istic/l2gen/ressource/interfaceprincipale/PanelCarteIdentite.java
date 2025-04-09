package src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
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
import javax.swing.JTextPane;
import javax.swing.plaf.DimensionUIResource;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;

import src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.elements.Boutons;

public class PanelCarteIdentite {

    // Fenêtre de l'application
    private JFrame frame;

    // Données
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

    private JScrollPane scrollBarHistoire;

    // Quitter la fenetre
    private JButton quit;
    private JTextPane siteWebJLabel;
    private JLabel carteLabel;

    GridBagConstraints gbc = new GridBagConstraints(); 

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

        frame.setSize(1480, 720);
        initialisation();
    }

    public String getNom() {
        return nom;
    }

    public void initialisation() {

        elementsCI = new JPanel();
        elementsCI.setBounds(1080, 0, 400, 720);
        elementsCI.setBackground(InterfaceUtilisateur.couleurBackground2);
        elementsCI.setLayout(new GridBagLayout());

        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;

        JLabel titre = new JLabel(nom.toUpperCase(), JLabel.CENTER);
        titre.setFont(InterfaceUtilisateur.titresFonts);

        JLabel informationDeBaseJLabel = new JLabel("Information de base :", JLabel.CENTER);
        informationDeBaseJLabel.setFont(InterfaceUtilisateur.titresFonts);
        initPanelInfosDeBase();

        JLabel autreInfosJLabel = new JLabel("Autres informations :", JLabel.CENTER);
        autreInfosJLabel.setFont(InterfaceUtilisateur.titresFonts);
        initPanelAutreinfos();

        JLabel aDecouvrirJLabel = new JLabel("A Découvrir : ", JLabel.CENTER);
        aDecouvrirJLabel.setFont(InterfaceUtilisateur.titresFonts);

        initHistoire();

        initPanelADecouvrir();

        jTextLabelSiteWeb();

        JLabel aVisiterJLabel = new JLabel("A Visiter : ", JLabel.CENTER);
        aVisiterJLabel.setFont(InterfaceUtilisateur.titresFonts);
        initPanelVisite();

        quit = new Boutons("Quitter");

        // Ajout des tours les elements au JPanel
        // Ajout du titre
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
        elementsCI.add(siteWebJLabel, gbc);

        gbc.gridx = 0;
        gbc.gridy = 9;
        elementsCI.add(aVisiterJLabel, gbc);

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
        addActionListenerCI();
    }

    /**
     * INitialisation du JCrollPane de l'histoire du musée
     */
    public void initHistoire(){
        // JLabel qui contient l'histoire du musée, ajout d'un retour a la ligne lorsque la ligne fait plus de 300px
        JLabel historieJLabel = new JLabel("<html><div style ='width:300px'> &nbsp;&nbsp; Histoire : " + histoire + "</div></html>");
        //historieJLabel.setBackground(InterfaceUtilisateur.couleurBackground1);
        historieJLabel.setFont(InterfaceUtilisateur.corpsFonts);

        // Ajout d'une scroll bar pour l'affichage de l'histoire
        scrollBarHistoire = new JScrollPane(historieJLabel,
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,  // Afficher la barre verticale seulement si nécessaire
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER); // Ne pas afficher de bar horizontal

        scrollBarHistoire.getViewport().setBackground(InterfaceUtilisateur.couleurBackground2);

        // Définir une taille minimale et maximale pour le JScrollPane
        scrollBarHistoire.setMinimumSize(new Dimension(400, 50)); // Taille minimale
        scrollBarHistoire.setPreferredSize(new Dimension(400, 100)); // Taille préférée
        scrollBarHistoire.setMaximumSize(new Dimension(400, 300)); // Taille maximale
    }

    public void jTextLabelSiteWeb() {
        siteWebJLabel = new JTextPane();
        siteWebJLabel.setContentType("text/html");
        siteWebJLabel.setText("<html> <a href=" + siteWeb + ">" + "Site Web" + "</a></html>");
        siteWebJLabel.setBackground(InterfaceUtilisateur.couleurBackground2);
        siteWebJLabel.setForeground(Color.BLACK);
        siteWebJLabel.setFont(InterfaceUtilisateur.corpsFonts);
        siteWebJLabel.setEditable(false);

        StyledDocument d = siteWebJLabel.getStyledDocument();
        SimpleAttributeSet center = new SimpleAttributeSet();
        StyleConstants.setAlignment(center, StyleConstants.ALIGN_CENTER);
        d.setParagraphAttributes(0, d.getLength(), center, false);
    }

    public void initPanelInfosDeBase() {
        panelinfosDeBase = new JPanel();
        panelinfosDeBase.setBackground(InterfaceUtilisateur.couleurBackground2);
        panelinfosDeBase.setLayout(new GridLayout(3, 2));

        // Définir tailles min, pref et max
        panelinfosDeBase.setMinimumSize(new Dimension(400, 200));
        panelinfosDeBase.setPreferredSize(new Dimension(400, 200));
        panelinfosDeBase.setMaximumSize(new Dimension(400, 300));

        elementspanelInfosDeBase();

    }

    public void initPanelAutreinfos() {
        panelAutreinfos = new JPanel();
        panelAutreinfos.setBackground(InterfaceUtilisateur.couleurBackground2);
        panelAutreinfos.setLayout(new GridLayout(1, 2));
        elementspanelAutresInfos();
    }

    public void initPanelADecouvrir() {
        panelADecouvrir = new JPanel();
        panelADecouvrir.setBackground(InterfaceUtilisateur.couleurBackground2);
        panelADecouvrir.setLayout(new GridLayout(1, 2));
        elementsPanelADecouvrir();

    }

    public void initPanelVisite() {
        panelVisite = new JPanel();
        panelVisite.setBackground(InterfaceUtilisateur.couleurBackground2);
        panelVisite.setLayout(new GridLayout(2, 1));
        elementsPanelAvisiter();
    }

    public void elementspanelInfosDeBase() {
        JLabel nomJLabel = new JLabel("<html><div style='width:150px'> &nbsp;&nbsp; Nom Officiel : " + nom + "</div></html>");
        JLabel regionJLabel = new JLabel("  Région : " + region);
        JLabel departementJLabel = new JLabel("  Département : " + departement);
        JLabel domaineThematiqueJLabel = new JLabel("<html><div style = 'width:150px'> &nbsp;&nbsp; Domaine Thématique : " + domainethematique + "</div></html>");
        JLabel villeJLabel = new JLabel("  Ville : " + ville);
        JLabel adressJLabel = new JLabel("  Adresse : " + adresse);

        // Changement des fonts
        nomJLabel.setFont(InterfaceUtilisateur.corpsFonts);
        regionJLabel.setFont(InterfaceUtilisateur.corpsFonts);
        departementJLabel.setFont(InterfaceUtilisateur.corpsFonts);
        domaineThematiqueJLabel.setFont(InterfaceUtilisateur.corpsFonts);
        villeJLabel.setFont(InterfaceUtilisateur.corpsFonts);
        adressJLabel.setFont(InterfaceUtilisateur.corpsFonts);

        panelinfosDeBase.add(nomJLabel);
        panelinfosDeBase.add(regionJLabel);
        panelinfosDeBase.add(departementJLabel);
        panelinfosDeBase.add(domaineThematiqueJLabel);
        panelinfosDeBase.add(villeJLabel);
        panelinfosDeBase.add(adressJLabel);
    }

    public void elementspanelAutresInfos() {
        JLabel anneesDeCreationJLabel = new JLabel("  Années de Création : " + dateCreation);
        JLabel categorieJLabel = new JLabel("  Catégorie : " + categorie);

        anneesDeCreationJLabel.setFont(InterfaceUtilisateur.corpsFonts);
        categorieJLabel.setFont(InterfaceUtilisateur.corpsFonts);

        panelAutreinfos.add(anneesDeCreationJLabel);
        panelAutreinfos.add(categorieJLabel);
    }

    public void elementsPanelADecouvrir() {
        JLabel themJLabel = new JLabel("  Thème : " + theme);
        JLabel protectionJLabel = new JLabel("  Protection Batiment : " + protectionBatiment);

        themJLabel.setFont(InterfaceUtilisateur.corpsFonts);
        protectionJLabel.setFont(InterfaceUtilisateur.corpsFonts);

        panelADecouvrir.add(themJLabel);
        panelADecouvrir.add(protectionJLabel);
    }

    public void elementsPanelAvisiter() {
        carteLabel = new JLabel("  Voir sur la carte : " + adresse);

        carteLabel.setFont(InterfaceUtilisateur.corpsFonts);

        panelVisite.add(carteLabel);
    }

    public void addActionListenerCI() {
        quit.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                quitter();
            }

        });

        siteWebJLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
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

        carteLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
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

    public void quitter() {
        frame.remove(elementsCI);
        frame.setSize(1080, 720);
    }

}
