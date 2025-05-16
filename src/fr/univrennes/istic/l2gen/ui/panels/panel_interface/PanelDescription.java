package src.fr.univrennes.istic.l2gen.ui.panels.panel_interface;

import java.util.ArrayList;
import java.util.List;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import fr.univrennes.istic.l2gen.visustats.DiagType;
import src.fr.univrennes.istic.l2gen.service.gestion.Traitements;
import src.fr.univrennes.istic.l2gen.ui.components.Boutons;
import src.fr.univrennes.istic.l2gen.ui.windows.InterfaceUtilisateur;
import src.fr.univrennes.istic.l2gen.utilis.UIManagerConfigurateur;

/**
 * Représente un panneau de description dynamique utilisé dans l'application.
 * <p>
 * La classe {@code PanelDescription} est un composant graphique Swing
 * permettant d'afficher et de mettre à jour dynamiquement les informations
 * sélectionnées par l'utilisateur, telles que :
 * </p>
 * <ul>
 * <li>Les domaines thématiques associés à un musée ou à un ensemble de
 * données,</li>
 * <li>Les régions géographiques concernées,</li>
 * <li>Les départements sélectionnés,</li>
 * <li>Les types de graphiques choisis pour la visualisation des données.</li>
 * </ul>
 *
 * <p>
 * Ce panneau est conçu pour être intégré dans des interfaces utilisateur plus
 * larges et fournir une synthèse des filtres ou paramètres appliqués par
 * l'utilisateur. Il prend en charge la mise à jour des éléments affichés via
 * des méthodes publiques accessibles à d'autres composants de l'application.
 * </p>
 *
 * @author CurioData
 * @version 1.0
 * @see javax.swing.JPanel
 */
public class PanelDescription extends JPanel {

    /**
     * Liste contenant les domaines thématiques sélectionnés par l'utilisateur.
     */
    private static List<String> domaineThematiques;

    /**
     * Liste contenant les régions sélectionnées par l'utilisateur.
     */
    private static List<String> regions;

    /**
     * Liste contenant les départements sélectionnés par l'utilisateur.
     */
    private static List<String> departements;

    /**
     * Liste contenant les villes sélectionnées par l'utilisateur.
     */
    private static List<String> villes;

    /**
     * Liste contenant les noms de musées sélectionnés par l'utilisateur.
     */
    private static List<String> noms;

    /**
     * Le type de graphique sélectionné par l'utilisateur.
     */
    private static String typeGraphique;

    /**
     * JLabel affichant la liste des domaines thématiques.
     */
    private JLabel descriptionDT;

    /**
     * JLabel affichant la liste des départements.
     */
    private JLabel descriptionDepart;

    /**
     * JLabel affichant la liste des régions.
     */
    private JLabel descriptionReg;

    /**
     * JLabel affichant la liste des villes.
     */
    private JLabel descriptionVilles;

    /**
     * JLabel affichant la liste des noms de musées.
     */
    private JLabel descriptionNoms;

    /**
     * JLabel affichant le type de graphique sélectionné.
     */
    private JLabel descriptionTypeGraphique;

    /**
     * Instance de la classe {@code Traitements} pour gérer les données.
     */
    private static Traitements donnees;

    /**
     * Fenêtre principale de l'application.
     */
    private JFrame frame;

    /**
     * Bouton pour afficher la fenêtre de description.
     */
    private Boutons button;

    /**
     * Bouton pour quitter la fenêtre de description.
     */
    private Boutons boutonQuitter;

    /**
     * Panneau de description droit.
     * <p>
     * Panneau qui affiche les informations sélectionnées par l'utilisateur.
     * </p>
     */
    private PanelDescription descriptionPanelDroit;

    /**
     * JPanel contenant les informations sélectionnées par l'utilisateur.
     */
    private JPanel informationsJPanel;

    /**
     * Récupère la liste des domaines thématiques sélectionnés.
     * <p>
     * Renvoie la liste des domaines thématiques sélectionnés par l'utilisateur.
     * </p>
     *
     * @return {@code List<String>} Liste des domaines thématiques sélectionnés.
     */
    public static List<String> getDomainesSelectionnees() {
        return domaineThematiques;
    }

    /**
     * Récupère la liste des départements sélectionnés.
     * <p>
     * Renvoie la liste des départements sélectionnés par l'utilisateur.
     * </p>
     *
     * @return {@code List<String>} Liste des départements sélectionnés.
     */
    public static List<String> getDepartementsSelectionnees() {
        return departements;
    }

    /**
     * Récupère la liste des régions sélectionnées.
     * <p>
     * Renvoie la liste des régions sélectionnées par l'utilisateur.
     * </p>
     *
     * @return {@code List<String>} Liste des régions sélectionnées.
     */
    public static List<String> getRegionsSelectionnees() {
        return regions;
    }

    /**
     * Récupère la liste des villes sélectionnées.
     * <p>
     * Renvoie la liste des villes sélectionnées par l'utilisateur.
     * </p>
     *
     * @return {@code List<String>} Liste des villes sélectionnées.
     */
    public static List<String> getVillesSelectionnees() {
        return villes;
    }

    /**
     * Récupère la liste des noms sélectionnés.
     * <p>
     * Renvoie la liste des noms sélectionnés par l'utilisateur.
     * </p>
     *
     * @return {@code List<String>} Liste des noms sélectionnés.
     */
    public static List<String> getNomsSelectionnees() {
        return noms;
    }

    public static String getTypeGraphique() {
        return typeGraphique;
    }

    /**
     * Récupère l'instance de {@code Traitements} utilisée pour gérer les données.
     *
     * @return {@code Traitements} Instance de la classe {@code Traitements}.
     */
    public static Traitements getDonnees() {
        return donnees;
    }

    /**
     * Définit les données à utiliser pour le traitement.
     * <p>
     * Permet de définir une instance de la classe {@code Traitements} pour gérer
     * les données.
     * </p>
     *
     * @param traitement Une instance de la classe {@code Traitements}.
     */
    public void setTraitement(Traitements traitement) {
        donnees = traitement;
    }

    /**
     * Définit la fenetre global de l'application.
     * <p>
     * Permet d'ajouter l'objet de la fenetre global {@code JFrame} pour gérer
     * la fenetre
     * </p>
     * 
     * @param frame L'objet de la classe {@code JFrame}
     */
    public void setJFrame(JFrame frame) {
        this.frame = frame;
    }

    /**
     * Constructeur du panneau descritption exclusif au Panel Gauche
     * <p>
     * Initialise une grille de 2 lignes et 1 colonne contenant le titre et un
     * bouton pour accéder a
     * un affichage détailler des choix utilisateur
     * </p>
     * 
     * @param frame
     */
    public PanelDescription() {
        setLayout(new GridLayout(2, 1, 0, 0)); // Création d'une grille de 2 lignes avec 1 colonne
        setPreferredSize(new Dimension(360, 100)); // Dimensions du panneau

        JLabel titre = new JLabel("Description :", SwingConstants.CENTER); // Titre du panneau
        titre.setFont(UIManagerConfigurateur.getTitreFont()); // Fond du titre
        button = new Boutons("Afficher Critères sélectionnés"); // Création du boutton

        initialisationValeursDescription();
        actionListener();
        add(titre); // Ajout du titre l.1 / c.1
        add(button); // Ajout du bouton l.2 / c.1
    }

    /**
     * Constructeur du panneau de description droit.
     * <p>
     * Initialise le panneau avec une grille de 5 lignes et 1 colonne, définit sa
     * taille et sa couleur de fond,
     * et ajoute un titre. Appelle ensuite la méthode d'initialisation des listes de
     * données.
     * </p>
     */
    public PanelDescription(JFrame f) {

        // Initialisation des JLabels
        descriptionDT = new JLabel();
        // Ajout du titre pour le département
        descriptionDepart = new JLabel();
        // Ajout du titre pour la région
        descriptionReg = new JLabel();
        // Ajout du titre pour le type de graphique
        descriptionTypeGraphique = new JLabel();
        descriptionVilles = new JLabel();
        descriptionNoms = new JLabel();

        // Stocker la fenetre global f dans la variable d'objet frame
        frame = f;

        // Redimensionner la fenetre global
        frame.setSize(UIManagerConfigurateur.getCarteIdWidth(), UIManagerConfigurateur.getApplicationHeight()); // Redimensionner

        // Définir la taille du JPanel qui affiche la description
        setBounds(UIManagerConfigurateur.getApplicationWidth(), 0, 400,
                UIManagerConfigurateur.getApplicationHeight() - 40); // Position + dimensions du JPanel
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS)); // Mise en place d'un layout vertical

        JLabel titre = new JLabel("CRITERES SELECTIONNES : "); // JLabel titre au centre
        titre.setAlignmentX(Component.CENTER_ALIGNMENT); // Aligner le titre au centre
        titre.setHorizontalAlignment(SwingConstants.CENTER); // Aligner le texte a l'intérieur du JLabel

        titre.setFont(UIManagerConfigurateur.getTitreFont()); // Police d'écriture et taille pour le titre
        this.add(titre); // Ajout du titre à la ligne 1

        informationsJPanel = new JPanel(); // Panel qui contient les éléments selectionnés par l'utilisateur
        informationsJPanel.setLayout(new GridLayout(6, 1, 0, 0)); // Le panel est une grille de 6 lignes et 1 colonne

        contenuPanelDescription(); // Actualisation des éléments
        ajouterElementAuJPanel();

        // Bouton Pour quitter la fenetre description
        boutonQuitter = new Boutons("Quitter", UIManagerConfigurateur.getCouleurRouge(), Color.WHITE);
        boutonQuitter.setPreferredSize(new Dimension(300, 30));

        boutonQuitter.setAlignmentX(Component.CENTER_ALIGNMENT); // Aligner le bouton au centre
        boutonQuitter.setMaximumSize(new Dimension(Integer.MAX_VALUE, boutonQuitter.getPreferredSize().height)); // Choisir
                                                                                                                 // la
                                                                                                                 // taille
                                                                                                                 // du
                                                                                                                 // bouton

        add(boutonQuitter);

        // Ajout du JPanel à l'application
        frame.add(this);
        frame.revalidate();
        frame.repaint();

        // Mise en place des Actions Listener du Jpanel
        actionListenerPanelDroit();
    }

    /**
     * Initialisation des valeurs de l'objet pour le bon fonctionnement avec les
     * autres objets
     * <p>
     * Initialisation des listes, ainsi que l'actualisation des tableaux
     * </p>
     */
    public void initialisationValeursDescription() {
        // Initialisation des listes
        domaineThematiques = new ArrayList<>();
        departements = new ArrayList<>();
        regions = new ArrayList<>();
        villes = new ArrayList<>();
        noms = new ArrayList<>();

        typeGraphique = "Diagramme Vertical";

    }

    /**
     * Initialise les listes de données et les JLabels correspondants.
     * <p>
     * Crée et initialise les listes de domaines thématiques, départements, régions
     * et types de graphiques.
     * Ajoute également les JLabels pour afficher ces listes et les ajoute au
     * panneau.
     * </p>
     */
    public void contenuPanelDescription() {
        actualiseDomaineThematique();
        actualiseDepartement();
        actualiseRegion();
        actualiseVilles();
        actualiseNoms();
        actualiseTypeGraphique();

    }

    /**
     * Structurer les éléments et les ajouter au JPanel
     */
    public void ajouterElementAuJPanel() {
        // Ajout des JLabels au panneau
        informationsJPanel.add(descriptionDT); // Ligne 2
        informationsJPanel.add(descriptionDepart); // Ligne 3
        informationsJPanel.add(descriptionReg); // Ligne 4
        informationsJPanel.add(descriptionVilles); // Ligne 5
        informationsJPanel.add(descriptionNoms); // Ligne 6
        informationsJPanel.add(descriptionTypeGraphique); // Ligne 7

        add(informationsJPanel); // Ajouter le Jpanel au Jpanel de l'objet
    }

    /**
     * Actualiser les éléments du Jpanel Droit lors de la modification d'une
     * selection
     */
    public void actualisationPanelDroit() {
        if (descriptionPanelDroit != null) {
            descriptionPanelDroit.contenuPanelDescription();
        }
    }

    /**
     * Réinitialise les listes de données en conservant les titres.
     * <p>
     * Vide les listes de domaines thématiques, départements, régions et types de
     * graphiques,
     * puis met à jour les JLabels correspondants.
     * </p>
     */
    public void reset() {
        // Réinitialisation des listes
        domaineThematiques.clear(); // Vider la liste
        departements.clear(); // Vider la liste
        regions.clear(); // Vider la liste
        villes.clear();
        noms.clear();
        typeGraphique = "Diagramme Vertical";
        InterfaceUtilisateur.getPanelTypeGraphique().initialisation();

        actualisationPanelDroit();
    }

    /**
     * Change le type de graphique sélectionné.
     *
     * @param nouveauGraphique Une {@code String} correspondant au nouveau type de
     *                         graphique sélectionné.
     */
    public void changeTypeGraphique(String nouveauGraphique) {
        typeGraphique = nouveauGraphique; // Mise à jour du type de graphique
        actualisationPanelDroit(); // Actualiser le type de graphique
    }

    /**
     * Actualise l'affichage des domaines thématiques.
     * <p>
     * Met à jour le JLabel pour afficher tous les éléments de la liste des domaines
     * thématiques.
     * </p>
     */
    public void actualiseDomaineThematique() {
        // Création d'un StringBuilder pour stocker les éléments
        StringBuilder line = new StringBuilder(
                "<html><div style ='width:300px'> &nbsp; <strong> Domaine thématique </strong>: ");
        for (int i = 0; i < domaineThematiques.size(); i++) {
            line.append(domaineThematiques.get(i));
            if (i < domaineThematiques.size() - 1) {
                line.append(" , "); // Ajout d'une virgule entre les éléments
            }
        }
        line.append("</div></html>");
        descriptionDT.setText(line.toString()); // Mise à jour du JLabel
    }

    /**
     * Actualise l'affichage des départements.
     * <p>
     * Met à jour le JLabel pour afficher tous les éléments de la liste des
     * départements.
     * </p>
     */
    public void actualiseDepartement() {
        StringBuilder line = new StringBuilder(
                "<html><div style ='width:300px'> &nbsp; <strong> Département </strong>: ");
        for (int i = 0; i < departements.size(); i++) {
            line.append(departements.get(i));
            if (i < departements.size() - 1) {
                line.append(" , "); // Ajout d'une virgule entre les éléments
            }
        }
        line.append("</div></html>");
        descriptionDepart.setText(line.toString()); // Mise à jour du JLabel
    }

    /**
     * Actualise l'affichage des régions.
     * <p>
     * Met à jour le JLabel pour afficher tous les éléments de la liste des régions.
     * </p>
     */
    public void actualiseRegion() {
        StringBuilder line = new StringBuilder("<html><div style ='width:300px'> &nbsp; <strong> Région </strong>: ");
        for (int i = 0; i < regions.size(); i++) {
            line.append(regions.get(i));
            if (i < regions.size() - 1) {
                line.append(" , "); // Ajout d'une virgule entre les éléments
            }
        }
        line.append("</div></html>");
        descriptionReg.setText(line.toString()); // Mise à jour du JLabel
    }

    /**
     * Actualise l'affichage des régions.
     * <p>
     * Met à jour le JLabel pour afficher tous les éléments de la liste des régions.
     * </p>
     */
    public void actualiseVilles() {
        StringBuilder line = new StringBuilder("<html><div style ='width:300px'> &nbsp; <strong> Villes </strong>: ");
        for (int i = 0; i < villes.size(); i++) {
            line.append(villes.get(i));
            if (i < villes.size() - 1) {
                line.append(" , "); // Ajout d'une virgule entre les éléments
            }
        }
        line.append("</div></html>");
        descriptionVilles.setText(line.toString()); // Mise à jour du JLabel
    }

    /**
     * Actualise l'affichage des régions.
     * <p>
     * Met à jour le JLabel pour afficher tous les éléments de la liste des régions.
     * </p>
     */
    public void actualiseNoms() {
        StringBuilder line = new StringBuilder(
                "<html><div style ='width:300px'> &nbsp; <strong> Noms des Musées </strong>: ");
        for (int i = 0; i < noms.size(); i++) {
            line.append(noms.get(i));
            if (i < noms.size() - 1) {
                line.append(" , "); // Ajout d'une virgule entre les éléments
            }
        }
        line.append("</div></html>");
        descriptionNoms.setText(line.toString()); // Mise à jour du JLabel
    }

    /**
     * Actualise l'affichage du type de graphique.
     * <p>
     * Met à jour le JLabel pour afficher le type de graphique sélectionné.
     * </p>
     */
    public void actualiseTypeGraphique() {
        descriptionTypeGraphique
                .setText("<html> &nbsp; <strong>  Type de graphique</strong> : " + typeGraphique + "</html>");
    }

    /**
     * Vérifie qu'un élément à ajouter dans la description n'est pas déjà présent.
     *
     * @param listDonnee Une {@code List<String>} correspondant aux données.
     * @param variable   Une {@code String} à comparer avec la liste.
     * @return {@code boolean} true si l'élément n'est pas dans la liste, sinon
     *         false.
     */
    public boolean verificationDupli(List<String> listDonnee, String variable) {
        for (String element : listDonnee) {
            if (element.equals(variable)) {
                return false; // L'élément est déjà présent dans la liste
            }
        }
        return true; // L'élément n'est pas présent dans la liste
    }

    /**
     * Ajoute le type de graphique sélectionné à la description.
     * <p>
     * Récupère le type de graphique sélectionné et met à jour le JLabel
     * correspondant.
     * </p>
     */
    public void ajoutTypeGraphique() {
        DiagType tGraphique = PanelTypeGraphique.typeDiagramme; // Récupération de l'attribut statique

        // Utilisation d'un switch pour déterminer le type de graphique
        switch (tGraphique) {
            case DIAGCAMEMBERTS:
                changeTypeGraphique("Diagramme Camembert");
                break;
            case DIAGBARRES:
                changeTypeGraphique("Diagramme Horizontal");
                break;
            case DIAGCOLONNES:
                changeTypeGraphique("Diagramme Vertical");
                break;
            default:
                // Gérer les cas inattendus ou non définis si nécessaire
                break;
        }

        // Mise à jour des musées correspondants
        donnees.museesCorrespondants();
    }

    /**
     * Ajoute un domaine thématique sélectionné par l'utilisateur à la description.
     *
     * @param variableAjouter {@code String} élément à ajouter.
     */
    public void ajoutDomaineThematique(String variableAjouter) {
        if (verificationDupli(domaineThematiques, variableAjouter)) { // Vérification de la duplication
            domaineThematiques.add(variableAjouter); // Ajout de l'élément à la liste
            actualisationPanelDroit(); // Synchronisation de la liste avec le JLabel
            donnees.museesCorrespondants(); // Mise à jour des musées correspondants
        }
    }

    /**
     * Ajoute un département sélectionné par l'utilisateur à la description.
     *
     * @param variableAjouter {@code String} élément à ajouter.
     */
    public void ajoutDepartement(String variableAjouter) {
        if (verificationDupli(departements, variableAjouter)) { // Vérification de la duplication
            departements.add(variableAjouter); // Ajout de l'élément à la liste
            actualisationPanelDroit(); // Synchronisation de la liste avec le JLabel
            donnees.museesCorrespondants(); // Mise à jour des musées correspondants
        }
    }

    /**
     * Ajoute une région sélectionnée par l'utilisateur à la description.
     *
     * @param variableAjouter {@code String} élément à ajouter.
     */
    public void ajoutVille(String variableAjouter) {
        if (verificationDupli(villes, variableAjouter)) { // Vérification de la duplication
            villes.add(variableAjouter); // Ajout de l'élément à la liste
            actualisationPanelDroit(); // Synchronisation de la liste avec le JLabel
            donnees.museesCorrespondants(); // Mise à jour des musées correspondants
        }
    }

    /**
     * Ajoute une région sélectionnée par l'utilisateur à la description.
     *
     * @param variableAjouter {@code String} élément à ajouter.
     */
    public void ajoutNom(String variableAjouter) {
        if (verificationDupli(noms, variableAjouter)) { // Vérification de la duplication
            noms.add(variableAjouter); // Ajout de l'élément à la liste
            actualisationPanelDroit(); // Synchronisation de la liste avec le JLabel
            donnees.museesCorrespondants(); // Mise à jour des musées correspondants
        }
    }

    /**
     * Ajoute une région sélectionnée par l'utilisateur à la description.
     *
     * @param variableAjouter {@code String} élément à ajouter.
     */
    public void ajoutRegion(String variableAjouter) {
        if (verificationDupli(regions, variableAjouter)) { // Vérification de la duplication
            regions.add(variableAjouter); // Ajout de l'élément à la liste
            actualisationPanelDroit(); // Synchronisation de la liste avec le JLabel
            donnees.museesCorrespondants(); // Mise à jour des musées correspondants
        }
    }

    /**
     * Action Listener pour afficher le panelDescriptionDroit
     * 
     * <p>
     * Le bouton permet d'afficher le panelDescription, tout en
     * respectant une harmonie avec le panelCarteIdentité.
     * De plus, un clique sur le bouton d'affichage alors que le panelDroit est
     * affiché permet de le quitter
     * </p>
     */
    public void actionListener() {
        button.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                if (descriptionPanelDroit == null) {
                    InterfaceUtilisateur.quitterFenetreDroit();
                    descriptionPanelDroit = new PanelDescription(frame);
                } else {
                    quitter();
                }

            }

        });
    }

    /**
     * Action listener permettant de quitter le PanelDescriptionDroit
     * 
     * <p>
     * Un clique de l'utilisateur sur le bouton quitter,
     * permet de quitter l'affichage du panelDescriptionDroit
     * </p>
     */
    public void actionListenerPanelDroit() {
        boutonQuitter.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                quitter();
            }

        });
    }

    /**
     * Regarde si la fenetre description droite est active
     * <p>
     * Permet de savoir si la fenêtre de description droit est active,
     * renvoit le booléen vrai si c'est le cas, sinon faux
     * </p>
     * 
     * @return {@code boolean}
     */
    public boolean panelDroitActif() {
        return descriptionPanelDroit != null;
    }

    /**
     * Quitte la fenêtre description droite
     * <p>
     * Permet de quitter la fenêtre de description droite si elle
     * est active ainsi que redimensionner l'application
     * </p>
     */
    public void quitter() {
        if (descriptionPanelDroit != null) {
            frame.remove(descriptionPanelDroit);
            frame.setSize(UIManagerConfigurateur.getApplicationWidth(), UIManagerConfigurateur.getApplicationHeight()); // Redimensionner
                                                                                                                        // la
                                                                                                                        // fenêtre
            descriptionPanelDroit = null;
        } else if (button == null) {
            InterfaceUtilisateur.quitterFenetreDroit();
        }
    }
}
