package src.fr.univrennes.istic.l2gen.ressource;

import java.util.ArrayList;
import java.util.List;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import javax.swing.*;

import fr.univrennes.istic.l2gen.visustats.DiagType;
import src.fr.univrennes.istic.l2gen.musee.Traitements;

/**
 * La classe {@code PanelDescription}.
 * <p>
 * Cette classe représente un panneau de description qui affiche les domaines
 * thématiques,
 * régions, départements et types de graphiques sélectionnés par l'utilisateur.
 * Elle permet
 * également de mettre à jour ces informations dynamiquement.
 * </p>
 *
 * @author Groupe A
 */
public class PanelDescription extends JPanel {
    private static List<String> domaineThematiques; // Liste contenant les domaines thématiques sélectionnés par
                                                    // l'utilisateur
    private static List<String> regions; // Liste contenant les régions sélectionnées
    private static List<String> departements; // Liste contenant les départements sélectionnés
    private List<String> typeGraphique; // Liste contenant le type de graphique sélectionné
    private JLabel descriptionDT; // JLabel affichant la liste des domaines thématiques
    private JLabel descriptionDepart; // JLabel affichant la liste des départements
    private JLabel descriptionReg; // JLabel affichant la liste des régions
    private JLabel descriptionTypeGraphique; // JLabel affichant le type de graphique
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
        setBackground(new Color(71, 78, 104)); // Couleur de fond

        JLabel titre = new JLabel("Description : ", JLabel.CENTER); // JLabel titre au centre
        titre.setForeground(Color.WHITE);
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
        descriptionDT.setForeground(Color.WHITE); // Couleur du texte
        actualiseDT();

        descriptionDepart = new JLabel();
        descriptionDepart.setForeground(Color.WHITE); // Couleur du texte
        actualiseDepart();

        descriptionReg = new JLabel();
        descriptionReg.setForeground(Color.WHITE); // Couleur du texte
        actualiseRegion();

        descriptionTypeGraphique = new JLabel();
        descriptionTypeGraphique.setForeground(Color.WHITE); // Couleur du texte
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
     * puis ajoute les titres en tant que premier élément de chaque liste.
     * </p>
     */
    public void reset() {
        domaineThematiques.clear(); // Vider la liste
        departements.clear(); // Vider la liste
        regions.clear(); // Vider la liste
        typeGraphique.clear(); // Vider la liste

        actualiseDT();
        actualiseDepart();
        actualiseRegion();
        actualiseTypeGraphique();
    }

    /**
     * Change le type de graphique sélectionné.
     *
     * @param s Une {@code String} correspondant au nouveau type de graphique
     *          sélectionné.
     */
    public void changeTypeGraphique(String s) {
        typeGraphique.clear(); // Vider la liste
        typeGraphique.add("  Type graphique : "); // Ajout du titre
        typeGraphique.add(s); // Ajout du nouveau choix utilisateur
        actualiseTypeGraphique(); // Actualiser le type de graphique
    }

    /**
     * Actualise l'affichage des domaines thématiques.
     * <p>
     * Met à jour le JLabel pour afficher tous les éléments de la liste des domaines
     * thématiques.
     * </p>
     */
    public void actualiseDT() {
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
    public void actualiseDepart() {
        StringBuilder line = new StringBuilder();
        line.append("  Département : ");
        for (int i = 0; i < departements.size(); i++) {
            if (i == departements.size() - 1) {
                line.append(departements.get(i));
            } else {
                line.append(departements.get(i) + " , ");
            }
        }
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
        for (int i = 1; i < typeGraphique.size(); i++) {
            line.append(typeGraphique.get(i));
        }
        descriptionTypeGraphique.setText(line.toString());
    }

    /**
     * Vérifie qu'un élément à ajouter dans la description n'est pas déjà présent.
     *
     * @param l Une {@code List<String>} correspondant aux données.
     * @param s Une {@code String} à comparer avec la liste.
     * @return {@code boolean} true si l'élément n'est pas dans la liste, sinon
     *         false.
     */
    public boolean verificationDupli(List<String> l, String s) {
        for (int i = 0; i < l.size(); i++) {
            if (l.get(i).equals(s)) {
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
        donnees.museesCorrespondants();
    }

    /**
     * Ajoute un domaine thématique sélectionné par l'utilisateur à la description.
     *
     * @param s Élément à ajouter.
     */
    public void ajoutDomaineThematique(String s) {
        boolean b = verificationDupli(domaineThematiques, s); // Vérification de la duplication
        if (b) {
            domaineThematiques.add(s); // Ajout de l'élément à la liste
            actualiseDT(); // Synchronisation de la liste avec le JLabel
            donnees.museesCorrespondants();
        }
    }

    /**
     * Ajoute un département sélectionné par l'utilisateur à la description.
     *
     * @param s Élément à ajouter.
     */
    public void ajoutDepartement(String s) {
        boolean b = verificationDupli(departements, s); // Vérification de la duplication
        if (b) {
            departements.add(s); // Ajout de l'élément à la liste
            actualiseDepart(); // Synchronisation de la liste avec le JLabel
            donnees.museesCorrespondants();
        }
    }

    /**
     * Ajoute une région sélectionnée par l'utilisateur à la description.
     *
     * @param s Élément à ajouter.
     */
    public void ajoutRegion(String s) {
        boolean b = verificationDupli(regions, s); // Vérification de la duplication
        if (b) {
            regions.add(s); // Ajout de l'élément à la liste
            actualiseRegion(); // Synchronisation de la liste avec le JLabel
            donnees.museesCorrespondants();
        }
    }
    public static List<String> getDomainesSelectionnees() {
        return domaineThematiques;
    }

    public static List<String> getDepartementsSelectionnees() {
        return departements;
    }

    public static List<String> getRegionsSelectionnees() {
        return regions;
    }

    public static Traitements getDonnees() {
        return donnees;
    }

    public void setTraitement(Traitements t) {
        donnees = t;
    }

}
