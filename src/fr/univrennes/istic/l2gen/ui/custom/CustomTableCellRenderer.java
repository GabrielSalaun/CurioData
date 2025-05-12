package src.fr.univrennes.istic.l2gen.ui.custom;

import java.awt.Component;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.TableCellRenderer;
import src.fr.univrennes.istic.l2gen.utilis.UIManagerConfigurateur;

/**
 * {@code CustomTableCellRenderer} est une implémentation personnalisée de
 * {@link TableCellRenderer} utilisée pour définir l'apparence des cellules dans
 * un {@link JTable}.
 * <p>
 * Cette classe étend {@link JLabel} afin de tirer parti de ses capacités de
 * rendu de texte et permet de personnaliser dynamiquement le fond, la bordure
 * et d'autres propriétés visuelles des cellules selon leur état (focus,
 * sélection, etc.).
 * </p>
 *
 * <p>
 * Exemple d'utilisation :
 * 
 * <pre>{@code
 * table.setDefaultRenderer(String.class, new CustomTableCellRenderer());
 * }</pre>
 * </p>
 *
 * @see javax.swing.table.TableCellRenderer
 * @see javax.swing.JLabel
 * @author CurioData
 */
public class CustomTableCellRenderer extends JLabel implements TableCellRenderer {

    /**
     * Constructeur de la classe {@code CustomTableCellRenderer}.
     * <p>
     * Initialise le renderer pour les cellules d'un {@link JTable} en définissant
     * l'opacité du composant à {@code true}, ce qui permet à la couleur de fond
     * d'être visible. Ce renderer est conçu pour personnaliser l'affichage des
     * cellules selon le focus ou la sélection.
     * </p>
     */
    public CustomTableCellRenderer() {
        super.setOpaque(true);
    }

    /**
     * Personnalise l'affichage d'une cellule dans un {@link JTable}.
     * <p>
     * Cette méthode est appelée par le composant {@code JTable} pour obtenir le
     * rendu visuel d'une cellule. Elle définit le texte, la couleur de fond et la
     * bordure en fonction de l'état de sélection ou du focus de la cellule.
     * </p>
     *
     * @param table      Le tableau qui utilise ce renderer pour dessiner la
     *                   cellule.
     * @param value      La valeur à afficher dans la cellule.
     * @param isSelected Indique si la cellule est sélectionnée.
     * @param hasFocus   Indique si la cellule a le focus.
     * @param row        L'indice de la ligne de la cellule.
     * @param column     L'indice de la colonne de la cellule.
     * @return Le composant {@link Component} utilisé pour afficher la cellule.
     */
    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
            boolean hasFocus, int row, int column) {

        setText(value.toString()); // Affiche la valeur de la cellule

        if (hasFocus) { // Si la cellule a le focus
            // On applique le style de focus
            setBackground(UIManagerConfigurateur.getCouleurBackground1());
            // On applique une bordure pour indiquer le focus
            setBorder(BorderFactory.createLineBorder(UIManagerConfigurateur.getCouleurBackground1()));
        } else { // Sinon, on applique le style par défaut
            setBackground(UIManagerConfigurateur.getCouleurBackground2());
            // On enlève la bordure
            setBorder(BorderFactory.createEmptyBorder());
        }
        return this;
    }
}