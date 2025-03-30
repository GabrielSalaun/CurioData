package src.fr.univrennes.istic.l2gen.ressource;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

import src.fr.univrennes.istic.l2gen.musee.Traitements;

/**
 * La classe {@code PanelRecherche}.
 * <p>
 * Cette classe permet de créer un panneau de recherche personnalisé qui hérite
 * de {@code JPanel}.
 * Elle gère les listes de thématiques, départements et régions, ainsi que les
 * interactions utilisateur.
 * </p>
 *
 * @author Groupe A
 */
public class PanelRecherche extends JPanel {

    /**
     * Liste des thématiques.
     */
    private List<String> listTheme;

    /**
     * Liste des départements.
     */
    private List<String> listDepartements;

    /**
     * Liste des régions.
     */
    private List<String> listRegions;

    /**
     * Liste des domaines thématiques à afficher dans le JComboBox.
     */
    private JComboBox<String> comboDomaineThematique;

    /**
     * Liste des départements à afficher dans le JComboBox.
     */
    private JComboBox<String> comboDepartements;

    /**
     * Liste des régions à afficher dans le JComboBox.
     */
    private JComboBox<String> comboRegions;

    /**
     * Bouton de réinitialisation.
     */
    private JButton resetButton;

    /**
     * Bouton aléatoire.
     */
    private JButton aleatoireButton;

    /**
     * Bouton de protection du musée.
     */
    private ToggleButtonModerne protectionMusee;

    /**
     * Panneau de description associé.
     */
    private PanelDescription panelDescription;

    /**
     * Constructeur du panneau de recherche.
     * <p>
     * Initialise un nouveau panneau de recherche avec des listes vides pour les
     * thématiques,
     * les départements et les régions. Initialise également les listes déroulantes.
     * </p>
     * 
     * @param donnees {@code Traitements} contenant les données à afficher dans le
     *                panneau.
     */
    public PanelRecherche(Traitements donnees) {
        // Paramètres d'affichage du panneau avec une grille de 6 lignes et 2 colonnes
        // avec un espacement de 0 pixels entre les cellules
        // et un espacement de 0 pixels entre les lignes
        setLayout(new GridLayout(6, 2, 0, 0));
        setPreferredSize(new Dimension(360, 150));
        setBackground(new Color(71, 78, 104));

        JLabel titre = new JLabel("Critères : ", JLabel.CENTER); // JLabel titre au centre
        titre.setForeground(Color.WHITE);

        add(titre); // Ajout du titre à la ligne supérieure du panneau
        add(new JLabel(" ")); // Ajout d'un espace vide pour l'alignement

        initialisationPanel();
        contenuPanel();

        // Initialisation des listes de thématiques, départements et régions
        setThemes(donnees.getTheme());
        setDepartements(donnees.getDepartements());
        setRegions(donnees.getRegions());

        // Initialisation des JComboBox avec les listes de thématiques, départements et
        // régions
        actualiseJcombobox();
        // Mettre en place les écouteurs d'actions après l'initialisation complète du
        // panneau de recherche
        setActionListener();
    }

    /**
     * Initialise le panneau de recherche.
     * <p>
     * Configure le layout, la taille préférée et la couleur de fond du panneau.
     * Ajoute également les composants graphiques au panneau.
     * </p>
     */
    public void initialisationPanel() {
        // Initialisation des listes de thématiques, départements et régions
        listTheme = new ArrayList<>();
        listDepartements = new ArrayList<>();
        listRegions = new ArrayList<>();

        // Initialisation des listes déroulantes
        comboDomaineThematique = new JComboBox<>();
        comboDepartements = new JComboBox<>();
        comboRegions = new JComboBox<>();
    }

    /**
     * Crée le contenu du panneau de recherche.
     * <p>
     * Ajoute les composants graphiques au panneau, y compris les boutons de
     * réinitialisation et aléatoire,
     * ainsi que les JComboBox pour les thématiques, départements et régions.
     * </p>
     */
    public void contenuPanel() {
        // Initialisation des boutons
        resetButton = new JButton("Reset");
        // Ajout d'un écouteur d'action pour le bouton de réinitialisation
        resetButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panelDescription.reset();
            }
        });

        aleatoireButton = new JButton("Aléatoire");
        // Ajout d'un écouteur d'action pour le bouton aléatoire
        aleatoireButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panelDescription.reset();
                panelDescription.ajoutDomaineThematique(getRandomElement(listTheme));
                panelDescription.ajoutDepartement(getRandomElement(listDepartements));
                panelDescription.ajoutRegion(getRandomElement(listRegions));
            }
        });

        JLabel activerProtectionMusee = new JLabel("  Selection Musée historique");
        activerProtectionMusee.setForeground(Color.WHITE);

        // Initialisation du bouton de protection du musée
        protectionMusee = new ToggleButtonModerne();

        // Initialisation du panneau de recherche de musée
        JLabel rechercheMusee = new JLabel("  Domaine Thématique");
        rechercheMusee.setForeground(Color.WHITE);
        add(rechercheMusee);
        add(comboDomaineThematique);

        // Initialisation du panneau de département
        JLabel rechercheDepartement = new JLabel("  Département");
        rechercheDepartement.setForeground(Color.WHITE);
        add(rechercheDepartement);
        add(comboDepartements);

        // Initialisation du panneau de région
        JLabel rechercheRegion = new JLabel("  Région");
        rechercheRegion.setForeground(Color.WHITE);
        add(rechercheRegion);
        add(comboRegions);

        // Ajout des composants graphiques au panneau
        add(resetButton);
        add(aleatoireButton);
        add(activerProtectionMusee);
        add(protectionMusee);
    }

    /**
     * Actualise les éléments de la JComboBox de domaine thématique.
     * <p>
     * Ajoute les éléments de la liste des thématiques à la JComboBox
     * correspondante.
     * </p>
     */
    public void initialiseJcomboxThematiques() {
        for (int i = 0; i < listTheme.size(); i++) {
            comboDomaineThematique.addItem(listTheme.get(i));
        }
    }

    /**
     * Actualise les éléments de la JComboBox des départements.
     * <p>
     * Ajoute les éléments de la liste des départements à la JComboBox
     * correspondante.
     * </p>
     */
    public void initialiseJcomboxDepartements() {
        for (int i = 0; i < listDepartements.size(); i++) {
            comboDepartements.addItem(listDepartements.get(i));
        }
    }

    /**
     * Actualise les éléments de la JComboBox des régions.
     * <p>
     * Ajoute les éléments de la liste des régions à la JComboBox correspondante.
     * </p>
     */
    public void initialiseJcomboxRegions() {
        for (int i = 0; i < listRegions.size(); i++) {
            comboRegions.addItem(listRegions.get(i));
        }
    }

    /**
     * Actualise toutes les JComboBox.
     * <p>
     * Appelle les méthodes d'initialisation pour les JComboBox des thématiques,
     * des départements et des régions.
     * </p>
     */
    public void actualiseJcombobox() {
        initialiseJcomboxThematiques();
        initialiseJcomboxDepartements();
        initialiseJcomboxRegions();
    }

    /**
     * Met en place les écouteurs d'actions pour récupérer les sélections de
     * l'utilisateur.
     * <p>
     * Ajoute des écouteurs d'actions aux JComboBox et aux boutons pour mettre à
     * jour
     * les informations en fonction des sélections de l'utilisateur.
     * </p>
     */
    public void setActionListener() {
        comboDomaineThematique.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String s = (String) comboDomaineThematique.getSelectedItem();
                panelDescription.ajoutDomaineThematique(s);
            }
        });

        comboDepartements.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String s = (String) comboDepartements.getSelectedItem();
                panelDescription.ajoutDepartement(s);
            }
        });

        comboRegions.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String s = (String) comboRegions.getSelectedItem();
                panelDescription.ajoutRegion(s);
            }
        });

        resetButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // System.out.println("bouton reset");
            }
        });

        aleatoireButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // System.out.println("bouton aléatoire");
            }
        });
    }

    /**
     * recupere une liste de string et retourne un element aleatoire de cette liste
     * <p>
     * retourne un element aleatoire de la liste
     * </p>
     *
     * @param list la liste de string
     * @return un element aleatoire de la liste
     */
    private String getRandomElement(List<String> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list.get((int) (Math.random() * list.size()));
    }

    /**
     * Définit la liste des thématiques.
     * <p>
     * Met à jour la liste des thématiques avec une nouvelle liste fournie.
     * </p>
     *
     * @param theme {@code List<String>} correspondant à la nouvelle liste des
     *              thématiques
     */
    public void setThemes(List<String> theme) {
        listTheme = theme;
    }

    /**
     * Définit la liste des départements.
     * <p>
     * Met à jour la liste des départements avec une nouvelle liste fournie.
     * </p>
     *
     * @param departement {@code List<String>} correspondant à la nouvelle liste des
     *                    départements
     */
    public void setDepartements(List<String> departement) {
        listDepartements = departement;
    }

    /**
     * Définit la liste des régions.
     * <p>
     * Met à jour la liste des régions avec une nouvelle liste fournie.
     * </p>
     *
     * @param region {@code List<String>} correspondant à la nouvelle liste des
     *               régions
     */
    public void setRegions(List<String> region) {
        listRegions = region;
    }

    /**
     * Récupère le panneau de description.
     * <p>
     * Met à jour le panneau de description avec une nouvelle instance fournie.
     * </p>
     *
     * @param p {@code PanelDescription} correspondant au nouveau panneau de
     *          description
     */
    public void getPanelDesc(PanelDescription p) {
        panelDescription = p;
    }
}
