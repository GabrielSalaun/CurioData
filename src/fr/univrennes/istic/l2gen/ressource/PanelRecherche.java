package src.fr.univrennes.istic.l2gen.ressource;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

/**
 * Classe {@code PanelRecherche}.
 * Cette classe permet de créer un panneau de recherche personnalisé qui hérite
 * de
 * {@code JPanel}.
 */
public class PanelRecherche extends JPanel {
    private List<String> listTheme;
    private List<String> listDepartements;
    private List<String> listRegions;
    private JComboBox<String> comboDomaineThematique;
    private JComboBox<String> comboDepartements;
    private JComboBox<String> comboRegions;
    private JButton basculerGraphiqueButton;
    private JButton inspecterButton;
    private JToggleButton protectionMusee;
    private PanelDescription panelDescription;

    /**
     * Constructeur du panneau de recherche.
     * Initialise un nouveau panneau de recherche avec des listes vides pour les
     * thématiques, les départements et les régions.
     */
    public PanelRecherche() {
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
     * Initialisation du panneau de recherche.
     * Configure le layout, la taille préférée et la couleur de fond du panneau.
     * Ajoute également les composants graphiques au panneau.
     */
    public void initialisationPanel() {
        // Initialisation des Bouttons
        basculerGraphiqueButton = new JButton("Basculer");
        inspecterButton = new JButton("Inspecter");

        JLabel activerProtectionMusee = new JLabel("Selection Musée historique", JLabel.CENTER);
        activerProtectionMusee.setForeground(Color.WHITE);

        // Initialisation des boutons de protection du musée
        protectionMusee = new JToggleButton("DÉSACTIVÉ");
        protectionMusee.setFont(new Font("Arial", Font.BOLD, 16));
        protectionMusee.setForeground(Color.WHITE);
        protectionMusee.setBackground(Color.RED);
        protectionMusee.setBorderPainted(false); // Supprime la bordure par défaut
        protectionMusee.setFocusPainted(false); // Supprime l'effet de sélection

        // Paramètres d'affichage du Panel
        setLayout(new GridLayout(5, 3, 0, 0));
        setPreferredSize(new Dimension(360, 150));
        setBackground(new Color(71, 78, 104));

        // Initialisation Panel rechercheMusee
        JLabel rechercheMusee = new JLabel("Domaine Thématique", JLabel.CENTER);
        rechercheMusee.setForeground(Color.WHITE);
        add(rechercheMusee);
        add(comboDomaineThematique);

        // Initialisation Panel departement
        JLabel rechercheDepartement = new JLabel("Département", JLabel.CENTER);
        rechercheDepartement.setForeground(Color.WHITE);
        add(rechercheDepartement);
        add(comboDepartements);

        // Initialisation Panel region
        JLabel rechercheRegion = new JLabel("Région", JLabel.CENTER);
        rechercheRegion.setForeground(Color.WHITE);

        // Ajout des composants graphiques au panneau
        add(rechercheRegion);
        add(comboRegions);
        add(basculerGraphiqueButton);
        add(inspecterButton);
        add(activerProtectionMusee);
        add(protectionMusee);

    }

    /**
     * Actualisation des éléments de la JComboBox de domaine thématique.
     * Ajoute les éléments de la liste des thématiques à la JComboBox
     * correspondante.
     */
    public void initialiseJcomboxThematiques() {
        for (int i = 0; i < listTheme.size(); i++) {
            comboDomaineThematique.addItem(listTheme.get(i));
        }
    }

    /**
     * Actualisation des éléments de la JComboBox des départements.
     * Ajoute les éléments de la liste des départements à la JComboBox
     * correspondante.
     */
    public void initialiseJcomboxDepartements() {
        for (int i = 0; i < listDepartements.size(); i++) {
            comboDepartements.addItem(listDepartements.get(i));
        }
    }

    /**
     * Actualisation des éléments de la JComboBox des régions.
     * Ajoute les éléments de la liste des régions à la JComboBox correspondante.
     */
    public void initialiseJcomboxRegions() {
        for (int i = 0; i < listRegions.size(); i++) {
            comboRegions.addItem(listRegions.get(i));
        }
    }

    /**
     * Actualisation de toutes les JComboBox.
     * Appelle les méthodes d'initialisation pour les JComboBox des thématiques,
     * des départements et des régions.
     */
    public void actualiseJcombobox() {
        initialiseJcomboxThematiques();
        initialiseJcomboxDepartements();
        initialiseJcomboxRegions();
    }

    /**
     * Mise en place des actions listener pour recuperer les selections de
     * l'utilisateur
     */
    public void setActionListener() {
        comboDomaineThematique.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                String s = (String) comboDomaineThematique.getSelectedItem();
                panelDescription.ajoutDomaineThematique(s);
                PanelRapport.ajouteCritere(s);
            }

        });

        comboDepartements.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                String s = (String) comboDepartements.getSelectedItem();
                panelDescription.ajoutDepartement(s);
                PanelRapport.ajouteGranulite(s);
            }

        });

        comboRegions.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                String s = (String) comboRegions.getSelectedItem();
                panelDescription.ajoutRegion(s);
                PanelRapport.ajouteGranulite(s);
            }

        });

        basculerGraphiqueButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("bouton basculer graphique");
            }

        });

        inspecterButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("bouton inspecter");
            }

        });

        protectionMusee.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (protectionMusee.isSelected()) {
                    protectionMusee.setText("ACTIVÉ");
                } else {
                    protectionMusee.setText("DESACTIVÉ");
                    protectionMusee.setBackground(Color.red); // Colorie en rouge moderne
                }
            }
        });
    }

    /**
     * Définit la liste des thématiques.
     * Met à jour la liste des thématiques avec une nouvelle liste fournie.
     * 
     * @param theme {@code List<String>} correspondant à la nouvelle liste des
     *              thématiques
     */
    public void setThemes(List<String> theme) {
        listTheme = theme;
    }

    /**
     * Définit la liste des départements.
     * Met à jour la liste des départements avec une nouvelle liste fournie.
     *
     * @param departement {@code List<String>} correspondant à la nouvelle liste des
     *                    départements
     */
    public void setDepartements(List<String> departement) {
        listDepartements = departement;
    }

    /**
     * Définit la liste des régions.
     * Met à jour la liste des régions avec une nouvelle liste fournie.
     *
     * @param region {@code List<String>} correspondant à la nouvelle liste des
     *               régions
     */
    public void setRegions(List<String> region) {
        listRegions = region;
    }

    public void getPanelDesc(PanelDescription p) {
        panelDescription = p;
    }
}
