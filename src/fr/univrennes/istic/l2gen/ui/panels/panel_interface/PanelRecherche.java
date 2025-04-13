package src.fr.univrennes.istic.l2gen.ui.panels.panel_interface;

import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import src.fr.univrennes.istic.l2gen.service.gestion.Traitements;
import src.fr.univrennes.istic.l2gen.service.gestion.Musee;
import src.fr.univrennes.istic.l2gen.ui.components.Boutons;
import src.fr.univrennes.istic.l2gen.ui.components.Combobox;
import src.fr.univrennes.istic.l2gen.ui.custom.CustomToggleButton;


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
    private Combobox<String> comboDomaineThematique;

    /**
     * Liste des départements à afficher dans le JComboBox.
     */
    private Combobox<String> comboDepartements;

    /**
     * Liste des régions à afficher dans le JComboBox.
     */
    private Combobox<String> comboRegions;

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
    private static CustomToggleButton protectionMusee;

    /**
     * Panneau de description associé.
     */
    private PanelDescription panelDescription;

    private boolean resetting;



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
        setLayout(new GridLayout(5, 2, 0, 5));
        setPreferredSize(new Dimension(360, 180));

        // JLabel titre = new JLabel("Critères : ", JLabel.CENTER); // JLabel titre au
        // centre
        // titre.setForeground(Color.WHITE);

        // add(titre); // Ajout du titre à la ligne supérieure du panneau
        // add(new JLabel(" ")); // Ajout d'un espace vide pour l'alignement

        initialisationPanel();
        contenuPanel();

        // Initialisation des listes de thématiques, départements et régions
        setThemes(donnees.getDomaineThematique());
        setDepartements(donnees.getDepartements());
        setRegions(donnees.getRegions());

        // Initialisation des JComboBox avec les listes de thématiques, départements et
        // régions
        actualiseJcombobox();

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
        comboDomaineThematique = new Combobox<>(6);
        comboDepartements = new Combobox<>(6);
        comboRegions = new Combobox<>(6);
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
        resetButton = new Boutons("Reset");

        // Initialisation du bouton aléatoire
        aleatoireButton = new Boutons("Aléatoire");

        JLabel activerProtectionMusee = new JLabel("  Selection Musée historique");

        // Initialisation du bouton de protection du musée
        protectionMusee = new CustomToggleButton();

        // Initialisation du panneau de recherche de musée
        JLabel rechercheMusee = new JLabel("  Domaine Thématique");
        add(rechercheMusee); // Ajout du label de recherche de musée
        add(comboDomaineThematique); // Ajout de la JComboBox de domaine thématique

        // Initialisation du panneau de département
        JLabel rechercheDepartement = new JLabel("  Département");
        add(rechercheDepartement); // Ajout du label de recherche de département
        add(comboDepartements); // Ajout de la JComboBox de département

        // Initialisation du panneau de région
        JLabel rechercheRegion = new JLabel("  Région");
        add(rechercheRegion); // Ajout du label de recherche de région
        add(comboRegions); // Ajout de la JComboBox de région

        // Ajout des composants graphiques au panneau
        add(activerProtectionMusee);
        add(protectionMusee);
        add(resetButton);
        add(aleatoireButton);
    }

    /**
     * Actualise les éléments de la JComboBox de domaine thématique.
     * <p>
     * Ajoute les éléments de la liste des thématiques à la JComboBox
     * correspondante.
     * </p>
     */
    public void initialiseJcomboxThematiques() {
        comboDomaineThematique.removeAllItems();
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
        comboDepartements.removeAllItems();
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
        comboRegions.removeAllItems();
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
        // Ajout d'écouteurs d'actions pour le JComboBox de thématiques
        comboDomaineThematique.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String s = (String) comboDomaineThematique.getSelectedItem();
                if (!resetting) {
                    panelDescription.ajoutDomaineThematique(s);
                    comboDomaineThematique.removeItem(s);
                }
            }
        });
        // Ajout d'écouteurs d'actions pour le JComboBox de départements
        comboDepartements.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String s = (String) comboDepartements.getSelectedItem();
                if (!resetting) {
                    panelDescription.ajoutDepartement(s);
                    comboDepartements.removeItem(s);
                }
            }
        });
        // Ajout d'écouteurs d'actions pour le JComboBox de régions
        comboRegions.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String s = (String) comboRegions.getSelectedItem();
                if (!resetting) {
                    panelDescription.ajoutRegion(s);
                    comboRegions.removeItem(s);
                }
            }
        });
        // Ajout d'écouteurs d'actions pour le boutons de réinitialisation
        resetButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                resetting = true;
                actualiseJcombobox();
                panelDescription.reset();
                resetting = false;
            }
        });

        // Ajout d'écouteurs d'actions pour le boutons aléatoires
        aleatoireButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                resetButton.doClick();
                
                Traitements donnees = new Traitements();
                donnees.recuperationDonnees();
                List<Musee> listeMusee = donnees.getMusees();
                String theme, departement, region;
                do {
                    theme = getRandomElement(listTheme);
                    departement = getRandomElement(listDepartements);
                    region = getRandomElement(listRegions);
                } while (!museeExiste(theme, departement, region, listeMusee));

                panelDescription.ajoutDomaineThematique(theme); // Ajoute un domaine thématique
                                                                // aléatoire
                panelDescription.ajoutDepartement(departement); // Ajoute un département
                                                                // aléatoire
                panelDescription.ajoutRegion(region); // Ajoute une région aléatoire

                comboDomaineThematique.removeItem(theme);
                comboDepartements.removeItem(departement);
                comboRegions.removeItem(region);
            }
        });
    }

    /**
     * Vérifie si un musée existe avec les critères donnés.
     * <p>
     * Vérifie si un musée existe avec le domaine thématique, le département et la
     * région spécifiés.
     * </p>
     *
     * @param theme       le domaine thématique
     * @param departement le département
     * @param region      la région
     * @return {@code true} si un musée existe avec les critères donnés,
     *         {@code false} sinon
     */
    private boolean museeExiste(String theme, String departement, String region, List<Musee> listeMusee) {
      
        System.out.println("Recherche de musée avec les critères : " + theme + ", " + departement + ", " + region);
        System.out.println("Liste des musées : " + listeMusee.size());
        for(Musee musee : listeMusee) {
            System.out.println("Recherche de musée avec les critères : " + theme + ", " + departement + ", " + region);
            if (musee.getDomainesThematiques().contains(theme) && (musee.getDepartement().contains(departement) || musee.getRegion().contains(region))) {
                System.out.println("Un musée a été trouvé avec les critères donnés : ");
                return true; // Un musée a été trouvé avec les critères donnés
            }
        }
        System.out.println("Aucun musée trouvé avec les critères donnés : ");
        return false; // Aucun musée trouvé avec les critères donnés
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
        return list.get((int) (Math.random() * list.size())); // Renvoie un élément aléatoire de la liste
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

    public static CustomToggleButton getProtectionMusee() {
        return protectionMusee;
    }
}
