package src.fr.univrennes.istic.l2gen.ui.components;

import java.awt.Component;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.ListCellRenderer;
import src.fr.univrennes.istic.l2gen.ui.custom.CustomComboBoxUI;
import src.fr.univrennes.istic.l2gen.utilis.UIManagerConfigurateur;

/**
 * La classe {@code Combobox} étend {@code JComboBox} pour créer des listes déroulantes personnalisées.
 * <p>
 * Cette classe permet de créer des listes déroulantes avec une interface utilisateur personnalisée,
 * des couleurs et des bordures spécifiques, ainsi qu'un rendu personnalisé des éléments de la liste.
 * </p>
 *
 * @param <T> Le type des éléments contenus dans la liste déroulante.
 */
public class ComboBox<T> extends JComboBox<T> {

    /**
     * Constructeur de la classe {@code Combobox}.
     * <p>
     * Initialise une liste déroulante avec une largeur de défilement spécifiée, un modèle par défaut,
     * un rendu personnalisé des éléments et une interface utilisateur personnalisée.
     * </p>
     *
     * @param scrollWidth La largeur de défilement de la liste déroulante.
     */
    @SuppressWarnings({ "rawtypes", "unchecked" })
    public ComboBox(int scrollWidth) {
        super();
        // Définir le modèle par défaut pour la liste déroulante
        setModel(new DefaultComboBoxModel());
        // Définir le rendu personnalisé des éléments de la liste
        setRenderer(new CustomComboBoxRenderer());
        // Définir l'interface utilisateur personnalisée pour la liste déroulante
        setUI(new CustomComboBoxUI(scrollWidth));

        // Définir la couleur de fond de la liste déroulante
        setBackground(UIManagerConfigurateur.getCouleurBackground3());
        // Définir la bordure de la liste déroulante
        setBorder(BorderFactory.createLineBorder(UIManagerConfigurateur.getCouleurElements()));
    }

    /**
     * Classe interne pour le rendu personnalisé des éléments de la liste déroulante.
     * * <p>
     * Cette classe permet de personnaliser l'apparence des éléments de la liste déroulante, en modifiant 
     * la couleur de fond, les bordures et le texte en fonction de l'état de sélection de chaque élément.
     * </p>
     */
    @SuppressWarnings("rawtypes")
    private class CustomComboBoxRenderer extends JLabel implements ListCellRenderer {

        /**
         * Constructeur de la classe {@code CustomComboBoxRenderer}.
         * <p>
         * Initialise le rendu personnalisé des éléments de la liste déroulante.
         * </p>
         */
        public CustomComboBoxRenderer() {
            // Rendre le fond opaque
            setOpaque(true);
        }

        /**
         * Méthode de rendu des cellules de la liste déroulante.
         * <p>
         * Définit l'apparence des cellules de la liste déroulante en fonction de leur état (sélectionné ou non).
         * </p>
         *
         * @param list         La liste contenant les éléments.
         * @param value        La valeur de l'élément à rendre.
         * @param index        L'index de l'élément dans la liste.
         * @param isSelected   Indique si l'élément est sélectionné.
         * @param cellHasFocus Indique si la cellule a le focus.
         * @return Le composant rendu pour l'élément de la liste.
         */
        @Override
        public Component getListCellRendererComponent(JList list, Object value,
                int index, boolean isSelected, boolean cellHasFocus) {
            // Définir le texte de l'élément
            setText(value == null ? "" : value.toString());
            // Définir la couleur de fond par défaut de l'élément
            setBackground(UIManagerConfigurateur.getCouleurBackground2());

            // Vérifier si l'élément est sélectionné
            if (isSelected) {
                // Définir la couleur de fond de l'élément sélectionné
                setBackground(UIManagerConfigurateur.getCouleurBackground1());
                // Définir la bordure de l'élément sélectionné
                setBorder(BorderFactory.createLineBorder(UIManagerConfigurateur.getCouleurBackground3()));
            } else {
                // Définir la couleur de fond de l'élément non sélectionné
                setBackground(UIManagerConfigurateur.getCouleurBackground2());
                // Définir la bordure de l'élément non sélectionné
                setBorder(BorderFactory.createEmptyBorder());
            }
            // Retourner le composant rendu pour l'élément de la liste
            return this;
        }
    }
}
