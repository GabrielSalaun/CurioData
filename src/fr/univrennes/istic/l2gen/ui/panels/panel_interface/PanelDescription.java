package src.fr.univrennes.istic.l2gen.ui.panels.panel_interface;

import java.util.ArrayList;
import java.util.List;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import javax.swing.*;
import fr.univrennes.istic.l2gen.visustats.DiagType;
import src.fr.univrennes.istic.l2gen.service.gestion.Traitements;
import src.fr.univrennes.istic.l2gen.ui.windows.InterfaceUtilisateur;

/**
 * La classe {@code PanelDescription}.
 * <p>
 * Cette classe représente un panneau de description qui affiche les domaines
 * thématiques, régions, départements et types de graphiques sélectionnés par
 * l'utilisateur. Elle permet également de mettre à jour ces informations
 * dynamiquement.
 * </p>
 *
 * @author Groupe A
 */
public class PanelDescription extends JPanel {

    /**
     * Liste contenant les domaines thématiques sélectionnés par l'utilisateur.
     */
    private static List<String> domaineThematiques;

    /**
     * Liste contenant les régions sélectionnés par l'utilisateur.
     */
    private static List<String> regions;

    /**
     * Liste contenant les départements sélectionnés par l'utilisateur.
     */
    private static List<String> departements;

    /**
     * Liste contenant le type de graphique sélectionné par l'utilisateur.
     */
    private List<String> typeGraphique;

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
     * JLabel affichant le type de graphique sélectionné.
     */
    private JLabel descriptionTypeGraphique;

    /**
     * Instance de la classe {@code Traitements} pour gérer les données.
     */
    private static Traitements donnees;

    /**
     * Constructeur du panneau de description.
     * <p>
     * Initialise le panneau avec une grille de 5 lignes et 1 colonne, définit sa
     * taille et sa couleur de fond,
     * et ajoute un titre. Appelle ensuite la méthode d'initialisation des listes de
     * données.
     * </p>
     */
    public PanelDescription() {
        setLayout(new GridLayout(5, 1, 0, 0)); // Création d'une grille de 5 lignes avec 1 colonne
        setPreferredSize(new Dimension(360, 250)); // Dimensions du panneau
        setBackground(InterfaceUtilisateur.couleurBackground2); // Couleur de fond

        JLabel titre = new JLabel("Description : ", JLabel.CENTER); // JLabel titre au centre
        titre.setForeground(Color.BLACK);
        titre.setFont(InterfaceUtilisateur.titresFonts);
        add(titre); // Ajout du titre à la ligne 1

        contenuPanelDescription(); // Initialisation des listes de données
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
        // Initialisation des listes
        domaineThematiques = new ArrayList<>();
        departements = new ArrayList<>();
        regions = new ArrayList<>();
        typeGraphique = new ArrayList<>();

        // Initialisation des JLabels
        descriptionDT = new JLabel();
        descriptionDT.setForeground(Color.BLACK); // Couleur du texte
        descriptionDT.setFont(InterfaceUtilisateur.corpsFonts);
        actualiseDomaineThematique();

        // Ajout du titre pour le département
        descriptionDepart = new JLabel();
        descriptionDepart.setForeground(Color.BLACK); // Couleur du texte
        descriptionDepart.setFont(InterfaceUtilisateur.corpsFonts);
        actualiseDepartement();

        // Ajout du titre pour la région
        descriptionReg = new JLabel();
        descriptionReg.setForeground(Color.BLACK); // Couleur du texte
        descriptionReg.setFont(InterfaceUtilisateur.corpsFonts);
        actualiseRegion();

        // Ajout du titre pour le type de graphique
        descriptionTypeGraphique = new JLabel();
        descriptionTypeGraphique.setForeground(Color.BLACK); // Couleur du texte
        descriptionTypeGraphique.setFont(InterfaceUtilisateur.corpsFonts);
        actualiseTypeGraphique();

        // Ajout des JLabels au panneau
        add(descriptionDT); // Ligne 2
        add(descriptionDepart); // Ligne 3
        add(descriptionReg); // Ligne 4
        add(descriptionTypeGraphique); // Ligne 5
    }

    /**
     * Réinitialise les listes de données en conservant les titres.
     * <p>
     * Vide les listes de domaines thématiques, départements, régions et types de
     * graphiques,
     * puis prend le premier element de chaque liste pour en faire un titre .
     * </p>
     */
    public void reset() {
        // Réinitialisation des listes
        domaineThematiques.clear(); // Vider la liste
        departements.clear(); // Vider la liste
        regions.clear(); // Vider la liste
        typeGraphique.clear(); // Vider la liste
        typeGraphique.add("Diagramme Vertical");
        InterfaceUtilisateur.getPanelTypeGraphique().initialisationPanelGraphique();

        // Ajout des titres
        actualiseDomaineThematique();
        actualiseDepartement();
        actualiseRegion();
        actualiseTypeGraphique();
    }

    /**
     * Change le type de graphique sélectionné.
     *
     * @param nouveauGraphique Une {@code String} correspondant au nouveau type de
     *                         graphique sélectionné.
     */
    public void changeTypeGraphique(String nouveauGraphique) {
        typeGraphique.clear(); // Vider la liste
        typeGraphique.add(nouveauGraphique); // Ajout du nouveau choix utilisateur
        actualiseTypeGraphique(); // Actualiser le type de graphique
    }

    /**
     * Actualise l'affichage des domaines thématiques.
     * <p>
     * Met à jour le JLabel pour afficher tous les éléments de la liste des domaines
     * thématiques.
     * </p>
     */
    public void actualiseDomaineThematique() {
        StringBuilder line = new StringBuilder(""); // Création d'un StringBuilder pour stocker les éléments
        line.append("  Domaine thématique : "); // Ajout du titre
        for (int i = 0; i < domaineThematiques.size(); i++) {
            if (i == domaineThematiques.size() - 1) {
                line.append(domaineThematiques.get(i)); // Ajout du dernier élément sans virgule
            } else {
                line.append(domaineThematiques.get(i) + " , "); // Ajout des autres éléments avec une virgule
            }
        }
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
        StringBuilder line = new StringBuilder();
        line.append("  Département : ");
        // parcours de la liste des départements et le rajoute à la liste line
        for (int i = 0; i < departements.size(); i++) {
            if (i == departements.size() - 1) {
                line.append(departements.get(i));
            } else {
                line.append(departements.get(i) + " , ");
            }
        }
        // Ajout du dernier élément sans virgule
        descriptionDepart.setText(line.toString());
    }

    /**
     * Actualise l'affichage des régions.
     * <p>
     * Met à jour le JLabel pour afficher tous les éléments de la liste des régions.
     * </p>
     */
    public void actualiseRegion() {
        StringBuilder line = new StringBuilder();
        line.append("  Région : ");
        // parcours de la liste des régions et le rajoute à la liste line
        for (int i = 0; i < regions.size(); i++) {
            if (i == regions.size() - 1) {
                line.append(regions.get(i));
            } else {
                line.append(regions.get(i) + " , ");
            }
        }
        descriptionReg.setText(line.toString());
    }

    /**
     * Actualise l'affichage du type de graphique.
     * <p>
     * Met à jour le JLabel pour afficher le type de graphique sélectionné.
     * </p>
     */
    public void actualiseTypeGraphique() {
        StringBuilder line = new StringBuilder();
        line.append("  Type graphique : ");
        // parcours de la liste des types de graphiques et le rajoute à la liste line
        for (int i = 0; i < typeGraphique.size(); i++) {
            line.append(typeGraphique.get(i));
        }
        descriptionTypeGraphique.setText(line.toString());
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
        for (int i = 0; i < listDonnee.size(); i++) {
            if (listDonnee.get(i).equals(variable)) {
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
        if (tGraphique.equals(DiagType.DIAGCAMEMBERTS)) {
            changeTypeGraphique("Diagramme Camembert");
        } else if (tGraphique.equals(DiagType.DIAGBARRES)) {
            changeTypeGraphique("Diagramme Horizontal");
        } else if (tGraphique.equals(DiagType.DIAGCOLONNES)) {
            changeTypeGraphique("Diagramme Vertical");
        }
        // Ajout du type de graphique sélectionné a la description
        donnees.museesCorrespondants();
    }

    /**
     * Ajoute un domaine thématique sélectionné par l'utilisateur à la description.
     *
     * @param variableAjouter {@code String} élément à ajouter.
     */
    public void ajoutDomaineThematique(String variableAjouter) {
        boolean estPresent = verificationDupli(domaineThematiques, variableAjouter); // Vérification de la duplication
        if (estPresent) {
            domaineThematiques.add(variableAjouter); // Ajout de l'élément à la liste
            actualiseDomaineThematique(); // Synchronisation de la liste avec le JLabel
            donnees.museesCorrespondants();
        }
    }

    /**
     * Ajoute un département sélectionné par l'utilisateur à la description.
     *
     * @param variableAjouter {@code String} élément à ajouter.
     */
    public void ajoutDepartement(String variableAjouter) {
        boolean estPresent = verificationDupli(departements, variableAjouter); // Vérification de la duplication
        if (estPresent) {
            departements.add(variableAjouter); // Ajout de l'élément à la liste
            actualiseDepartement(); // Synchronisation de la liste avec le JLabel
            donnees.museesCorrespondants();
        }
    }

    /**
     * Ajoute une région sélectionnée par l'utilisateur à la description.
     *
     * @param variableAjouter {@code String} élément à ajouter.
     */
    public void ajoutRegion(String variableAjouter) {
        boolean estPresent = verificationDupli(regions, variableAjouter); // Vérification de la duplication
        if (estPresent) {
            regions.add(variableAjouter); // Ajout de l'élément à la liste
            actualiseRegion(); // Synchronisation de la liste avec le JLabel
            donnees.museesCorrespondants();
        }
    }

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
     * Récupère la liste des types de graphiques sélectionnés.
     * <p>
     * Renvoie la liste des types de graphiques sélectionnés par l'utilisateur.
     * </p>
     * 
     * @return {@code List<String>} Liste des types de graphiques sélectionnés.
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
}