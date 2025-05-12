package src.fr.univrennes.istic.l2gen.ui.panels.panel_interface;

import java.awt.Dimension;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import src.fr.univrennes.istic.l2gen.service.gestion.Traitements;
import src.fr.univrennes.istic.l2gen.service.gestion.Musee;
import src.fr.univrennes.istic.l2gen.ui.components.Boutons;
import src.fr.univrennes.istic.l2gen.ui.components.ComboBox;
import src.fr.univrennes.istic.l2gen.ui.custom.CustomToggleButton;

/**
 * La classe {@code PanelRecherche} représente un panneau de recherche
 * personnalisé permettant aux utilisateurs de rechercher des musées en fonction
 * de plusieurs critères.
 * <p>
 * Ce panneau hérite de {@code JPanel} et offre une interface graphique pour
 * filtrer et rechercher des musées selon des thématiques, des départements, et
 * des régions. Il permet également de gérer les interactions utilisateur, comme
 * la sélection de critères dans des listes déroulantes et l'activation des
 * filtres de recherche.
 * </p>
 * <p>
 * Les utilisateurs peuvent :
 * </p>
 * <ul>
 * <li>Choisir une thématique parmi une liste de thématiques disponibles,</li>
 * <li>Sélectionner un département ou une région spécifique pour affiner leur
 * recherche,</li>
 * <li>Afficher les résultats filtrés en fonction des critères
 * sélectionnés.</li>
 * </ul>
 * <p>
 * La classe gère l'affichage dynamique des résultats de recherche, en mettant à
 * jour les options disponibles en fonction des choix effectués par
 * l'utilisateur.
 * </p>
 * <p>
 * Ce panneau est utilisé comme une partie intégrante de l'interface utilisateur
 * pour permettre une recherche efficace et intuitive dans l'application.
 * </p>
 *
 * @author CurioData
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
     * Liste des villes.
     */
    private List<String> listVilles;

    /**
     * Liste des noms des musées.
     */
    private List<String> listNoms;

    /**
     * Liste des domaines thématiques à afficher dans le JComboBox.
     */
    private ComboBox<String> comboDomaineThematique;

    /**
     * Liste des départements à afficher dans le JComboBox.
     */
    private ComboBox<String> comboDepartements;

    /**
     * Liste des régions à afficher dans le JComboBox.
     */
    private ComboBox<String> comboRegions;

    /**
     * Liste des villes à afficher dans le JComboBox.
     */
    private ComboBox<String> comboVilles;

    /**
     * Liste des noms à afficher dans le JComboBox.
     */
    private ComboBox<String> comboNoms;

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

    /**
     * Booléen du reset.
     */
    private boolean resetting;

    /**
     * Instance de {@code Traitements} pour gérer les données.
     */
    private Traitements donnees;

    /**
     * Récupère le panneau de description.
     * <p>
     * Met à jour le panneau de description avec une nouvelle instance fournie.
     * </p>
     *
     * @param thePanelDescription {@code PanelDescription} correspondant au nouveau
     *                            panneau de description
     */
    public void setPanelDescription(PanelDescription thePanelDescription) {
        panelDescription = thePanelDescription;
    }

    /**
     * Récupère le bouton du musée historique.
     */
    public static CustomToggleButton getProtectionMusee() {
        return protectionMusee;
    }

    /**
     * Définit la liste des thématiques.
     * <p>
     * Met à jour la liste des thématiques avec une nouvelle liste fournie.
     * </p>
     *
     * @param listeTheme {@code List<String>} correspondant à la nouvelle liste des
     *                   thématiques
     */
    public void setThemes(List<String> listeTheme) {
        listTheme = listeTheme;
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
     * Définit la liste des villes
     * 
     * @param musees Une liste de {List<Musee>} contenant tous les musées de la base
     *               de données
     */
    public void setVilles(List<Musee> musees) {
        for (int i = 0; i < musees.size(); i++) {
            listVilles.add(musees.get(i).getVille());
        }

        // Suppression des doublons + trie
        listVilles = listVilles.stream().distinct().sorted().collect(Collectors.toList());
    }

    /**
     * Définit la liste des noms des musées
     * 
     * @param musees Une liste de {List<Musee>} contenant tous les musées de la base
     *               de données
     */
    public void setNoms(List<Musee> musees) {
        for (int i = 0; i < musees.size(); i++) {
            listNoms.add(musees.get(i).getNomOfficiel());
        }
        // Suppression des doublons + trie
        listNoms = listNoms.stream().distinct().sorted().collect(Collectors.toList());
    }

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
        this.donnees = donnees;

        // Paramètres d'affichage du panneau avec une grille de 6 lignes et 2 colonnes
        // avec un espacement de 0 pixels entre les cellules
        // et un espacement de 0 pixels entre les lignes
        setLayout(new GridLayout(7, 2, 0, 5));
        setPreferredSize(new Dimension(360, 250));

        initialisationPanel();
        contenuPanel();

        // Initialisation des JComboBox avec les listes de thématiques, départements et
        // régions
        actualiseJcomboBox();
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
        listVilles = new ArrayList<>();
        listNoms = new ArrayList<>();

        // Initialisation des listes déroulantes
        comboDomaineThematique = new ComboBox<>(6);
        comboDepartements = new ComboBox<>(6);
        comboRegions = new ComboBox<>(6);
        comboVilles = new ComboBox<>(6);
        comboNoms = new ComboBox<>(6);

        // Initialisation des listes de thématiques, départements et régions, villes et
        // noms des musées
        setThemes(donnees.getDomaineThematique());
        setDepartements(donnees.getDepartements());
        setRegions(donnees.getRegions());
        setVilles(donnees.getMusees());
        setNoms(donnees.getMusees());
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

        // Initialisation du panneau de ville
        JLabel rechercheVille = new JLabel("  Ville");
        add(rechercheVille); // Ajout du label de recherche de ville
        add(comboVilles); // Ajout de la JComboBox de ville

        // Initialisation du panneau de nom
        JLabel rechercheNom = new JLabel("  Nom Officiel");
        add(rechercheNom); // Ajout du label de recherche de nom
        add(comboNoms); // Ajout de la JComboBox de nom

        // Initialisation du bouton de protection du musée
        JLabel activerProtectionMusee = new JLabel("  Selection Musée historique");
        protectionMusee = new CustomToggleButton();
        add(activerProtectionMusee);
        add(protectionMusee);

        // Initialisation des boutons
        resetButton = new Boutons("Reset");
        aleatoireButton = new Boutons("Aléatoire");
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
     * Actualise les éléments de la JComboBox des villes.
     * <p>
     * Ajoute les éléments de la liste des villes à la JComboBox correspondante.
     * </p>
     */
    public void initialiseJcomboxVilles() {
        comboVilles.removeAllItems();
        for (int i = 0; i < listVilles.size(); i++) {
            comboVilles.addItem(listVilles.get(i));
        }
    }

    /**
     * Actualise les éléments de la JComboBox des Noms de musées.
     * <p>
     * Ajoute les éléments de la liste des noms à la JComboBox correspondante.
     * </p>
     */
    public void initialiseJcomboxNoms() {
        comboNoms.removeAllItems();
        for (int i = 0; i < listNoms.size(); i++) {
            comboNoms.addItem(listNoms.get(i));
        }
    }

    /**
     * Actualise toutes les JComboBox.
     * <p>
     * Appelle les méthodes d'initialisation pour les JComboBox des thématiques,
     * des départements et des régions.
     * </p>
     */
    public void actualiseJcomboBox() {
        initialiseJcomboxThematiques();
        initialiseJcomboxDepartements();
        initialiseJcomboxRegions();
        initialiseJcomboxVilles();
        initialiseJcomboxNoms();
    }

    /**
     * Met en place les actions listeners pour récupérer les sélections de
     * l'utilisateur.
     * <p>
     * Ajoute des actions listeners aux JComboBox et aux boutons pour mettre à
     * jour
     * les informations en fonction des sélections de l'utilisateur.
     * </p>
     */
    public void setActionListener() {
        // Ajout d'actions listeners pour le JComboBox de thématiques
        comboDomaineThematique.addActionListener(e -> {
            String s = (String) comboDomaineThematique.getSelectedItem();
            if (!resetting) {
                panelDescription.ajoutDomaineThematique(s);
                comboDomaineThematique.removeItem(s);
            }
        });
        // Ajout d'actions listeners pour le JComboBox de départements
        comboDepartements.addActionListener(e -> {
            String s = (String) comboDepartements.getSelectedItem();
            if (!resetting) {
                panelDescription.ajoutDepartement(s);
                comboDepartements.removeItem(s);
            }
        });
        // Ajout d'actions listeners pour le JComboBox de régions
        comboRegions.addActionListener(e -> {
            String s = (String) comboRegions.getSelectedItem();
            if (!resetting) {
                panelDescription.ajoutRegion(s);
                comboRegions.removeItem(s);
            }
        });
        // Ajout d'actions listeners pour le JCombobox de villes
        comboVilles.addActionListener(e -> {
            String s = (String) comboVilles.getSelectedItem();
            if (!resetting) {
                panelDescription.ajoutVille(s);
                comboVilles.removeItem(s);
            }
        });
        // Ajout d'actions listeners pour le JCombobox des Noms
        comboNoms.addActionListener(e -> {
            String s = (String) comboNoms.getSelectedItem();
            if (!resetting) {
                panelDescription.ajoutNom(s);
                comboNoms.removeItem(s);
            }
        });
        // Ajout d'actions listeners pour le boutons aléatoires
        aleatoireButton.addActionListener(e -> {
            resetButton.doClick();

            Traitements donnees = new Traitements(); // Récupération des données
            donnees.recuperationDonnees(); // Récupération des données
            List<Musee> listeMusee = donnees.getMusees(); // Récupération de la liste des musées
            String theme, departement, region, ville, nom;
            // Boucle pour récupérer un thème, un département, une région et une ville
            do {
                theme = getRandomElement(listTheme); // Récupération d'un thème aléatoire
                departement = getRandomElement(listDepartements); // Récupération d'un département aléatoire
                region = getRandomElement(listRegions); // Récupération d'une région aléatoire
                ville = getRandomElement(listVilles); // Récupération d'une ville aléatoire
                nom = getRandomElement(listNoms); // Récupération d'un nom aléatoire
            } while (!museeExiste(
                    theme, departement, region, ville, listeMusee)); // Vérification de l'existence d'un musée avec les
                                                                     // critères donnés

            // Ajoute un domaine thématique aléatoire
            panelDescription.ajoutDomaineThematique(theme);
            comboDomaineThematique.removeItem(theme);
            // Ajoute un département aléatoire
            panelDescription.ajoutDepartement(departement);
            comboDepartements.removeItem(departement);
            // Ajoute une région aléatoire
            panelDescription.ajoutRegion(region);
            comboRegions.removeItem(region);
            // Ajoute une ville aléatoire
            panelDescription.ajoutVille(ville);
            comboVilles.removeItem(ville);
        });
        resetButton.addActionListener(e -> {
            panelDescription.reset(); // reset de la description

            // Reactualise le panel recherche pour update les comboBox
            removeAll();
            initialisationPanel();
            contenuPanel();
            actualiseJcomboBox();
            setActionListener();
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
    private boolean museeExiste(String theme, String departement, String region, String ville, List<Musee> listeMusee) {
        for (Musee musee : listeMusee) { // Parcourt la liste des musées
            // Vérifie si le musée a le domaine thématiqueet une ville ainsi qu'un
            // département ou une région correspondants
            if (musee.getDomainesThematiques().contains(theme)
                    && (musee.getDepartement().contains(departement) || musee.getRegion().contains(region)
                            || musee.getVille().contains(ville))) {
                return true; // Un musée a été trouvé avec les critères donnés
            }
        }
        return false; // Aucun musée trouvé avec les critères donnés
    }

    /**
     * récupère une liste de string et retourne un élément aléatoire de cette liste
     * <p>
     * retourne un élément aléatoire de la liste
     * </p>
     *
     * @param elementsListe la liste de string
     * @return un élément aléatoire de la liste
     */
    private String getRandomElement(List<String> elementsListe) {
        // Vérifie si la liste est vide ou nulle
        if (elementsListe == null || elementsListe.isEmpty()) {
            return null;
        }
        return elementsListe.get((int) (Math.random() * elementsListe.size())); // Renvoie un élément aléatoire de la
                                                                                // liste
    }
}
