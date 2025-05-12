package src.fr.univrennes.istic.l2gen.ui.custom;

import java.util.List;
import javax.swing.table.AbstractTableModel;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurCritique;

/**
 * Modèle de table personnalisé pour l'affichage de données textuelles dans une
 * table Swing.
 * <p>
 * La classe {@code CustomTableModel} hérite de
 * {@link javax.swing.table.AbstractTableModel} et permet de représenter une
 * liste de chaînes de caractères, chacune affichée dans une ligne unique et une
 * seule colonne. Elle est conçue pour des interfaces graphiques nécessitant un
 * tableau simple sans structure tabulaire complexe.
 * </p>
 *
 * <p>
 * Ce modèle est principalement destiné à un usage dans des composants
 * {@link javax.swing.JTable}, lorsqu'une structure unidimensionnelle doit être
 * affichée sous forme tabulaire.
 * </p>
 *
 * @author CurioData
 */
public class CustomTableModel extends AbstractTableModel {

    /**
     * colonneNames est un tableau de chaînes de caractères qui contient les noms
     * des colonnes
     * de la table. Dans ce cas, il n'y a qu'une seule colonne nommée "Critères de
     * sélection".
     */
    private String[] columnNames = { "Critères de sélection" };

    /**
     * data est un tableau à deux dimensions qui contient les données de la table.
     * Chaque ligne représente un élément de la liste, et chaque colonne représente
     * une propriété de cet élément.
     */
    private String[][] data;

    /**
     * Constructeur de la classe CustomTableModel.
     * <p>
     * Ce constructeur initialise le modèle de table avec une liste de chaînes de
     * caractères. Chaque élément de la liste est stocké dans une ligne du tableau
     * de données.
     * </p>
     *
     * @param listeDonnee La liste de chaînes de caractères à afficher dans le
     *                    modèle de table.
     */
    public CustomTableModel(List<String> listeDonnee) {
        if (listeDonnee == null) { // Vérification si la liste de données est nulle
            throw new ErreurCritique(
                    "Veuillez fournir une liste de données valide pour initialiser le modèle de table.",
                    CustomTableModel.class,
                    new NullPointerException("La liste de données est nulle."));
        }

        if (listeDonnee.isEmpty()) { // Vérification si la liste de données est vide
            throw new ErreurCritique(
                    "Veuillez fournir une liste de données non vide pour initialiser le modèle de table.",
                    CustomTableModel.class,
                    new IllegalArgumentException("La liste de données est vide."));
        }
        // Initialisation du tableau de données avec la taille de la liste fournie
        data = new String[listeDonnee.size()][1]; // Chaque ligne a une seule colonne
        for (int i = 0; i < listeDonnee.size(); i++) {
            String[] item = new String[1]; // Chaque élément de la liste est stocké dans un tableau à une dimension
            // Remplissage de la première colonne avec les éléments de la liste
            item[0] = listeDonnee.get(i);
            data[i] = item; // Ajout de l'élément au tableau de données
        }
    }

    /**
     * Tableau décrivant le type de données de chaque colonne du modèle de table.
     * <p>
     * Ce tableau est utilisé par la méthode {@link #getColumnClass(int)} pour
     * informer les composants d'affichage (comme {@link javax.swing.JTable}) du
     * type de données attendu dans chaque colonne. Ici, le modèle ne comporte
     * qu'une seule colonne, dont le type est {@link String}.
     * </p>
     */
    private final Class<?>[] columnClass = new Class<?>[] {
            String.class
    };

    /**
     * getColumnName est une méthode qui retourne le nom de la colonne spécifiée par
     * l'index.
     * Dans ce cas, il n'y a qu'une seule colonne, donc l'index doit être 0.
     *
     * @param column L'index de la colonne dont on veut obtenir le nom.
     * @return Le nom de la colonne spécifiée.
     */
    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    /**
     * getColumnClass est une méthode qui retourne la classe de la colonne spécifiée
     * par l'index.
     * Dans ce cas, il n'y a qu'une seule colonne de type String.
     *
     * @param columnIndex L'index de la colonne dont on veut obtenir la classe.
     * @return La classe de la colonne spécifiée.
     */
    @Override
    public Class<?> getColumnClass(int columnIndex) {
        return columnClass[columnIndex];
    }

    /**
     * getRowCount est une méthode qui retourne le nombre de lignes dans le modèle
     * de table.
     * Dans ce cas, le nombre de lignes est égal à la taille de la liste fournie au
     * constructeur.
     *
     * @return Le nombre de lignes dans le modèle de table.
     */
    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    /**
     * getRowCount est une méthode qui retourne le nombre de lignes dans le modèle
     * de table.
     * Dans ce cas, le nombre de lignes est égal à la taille de la liste fournie au
     * constructeur.
     *
     * @return Le nombre de lignes dans le modèle de table.
     */
    @Override
    public int getRowCount() {
        return data.length;
    }

    /**
     * getValueAt est une méthode qui retourne la valeur de la cellule spécifiée par
     * l'index de ligne et de colonne.
     * Dans ce cas, elle retourne la chaîne de caractères stockée dans la cellule
     * correspondante du tableau de données.
     *
     * @param rowIndex    L'index de la ligne de la cellule dont on veut obtenir la
     *                    valeur.
     * @param columnIndex L'index de la colonne de la cellule dont on veut obtenir
     *                    la valeur.
     * @return La valeur de la cellule spécifiée.
     */
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        return data[rowIndex][columnIndex];
    }
}
