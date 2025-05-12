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
 * La classe {@code ComboBox} étend {@link javax.swing.JComboBox} pour créer des
 * listes déroulantes personnalisées.
 * <p>
 * Cette classe permet de créer des listes déroulantes avec une interface
 * utilisateur personnalisée, incluant des couleurs de fond et de texte, des
 * bordures spécifiques, ainsi qu'un rendu personnalisé des éléments de la
 * liste. Elle peut être utilisée pour améliorer l'interaction utilisateur dans
 * les interfaces graphiques en offrant un contrôle plus complet sur l'apparence
 * et le comportement de la {@link javax.swing.JComboBox}.
 * </p>
 *
 * <p>
 * Exemple d'utilisation :
 * 
 * <pre>
 * ComboBox<String> combo = new ComboBox<>();
 * combo.addItem("Option 1");
 * combo.addItem("Option 2");
 * combo.setCouleurFond(Color.LIGHT_GRAY);
 * combo.setCouleurTexte(Color.BLACK);
 * </pre>
 * </p>
 *
 * @param <T> Le type des éléments contenus dans la liste déroulante. Cela
 *            permet de créer des {@code ComboBox} avec n'importe quel type
 *            d'éléments (par exemple, {@code String}, {@code Integer}, ou des
 *            objets personnalisés).
 * 
 * @see javax.swing.JComboBox
 */
public class ComboBox<T> extends JComboBox<T> {

    /**
     * Constructeur de la classe {@code ComboBox}.
     * <p>
     * Initialise une liste déroulante avec une largeur de défilement spécifiée, un
     * modèle par défaut,
     * un rendu personnalisé des éléments et une interface utilisateur
     * personnalisée.
     * </p>
     *
     * @param scrollWidth La largeur de défilement de la liste déroulante.
     */
    public ComboBox(int scrollWidth) {
        super();
        // Définir le modèle par défaut pour la liste déroulante
        setModel(new DefaultComboBoxModel<>());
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
     * Classe interne pour le rendu personnalisé des éléments de la liste
     * déroulante.
     * <p>
     * Cette classe permet de personnaliser l'apparence des éléments de la liste
     * déroulante, en modifiant
     * la couleur de fond, les bordures et le texte en fonction de l'état de
     * sélection de chaque élément.
     * </p>
     */
    private class CustomComboBoxRenderer extends JLabel implements ListCellRenderer<T> {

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
         * Définit l'apparence des cellules de la liste déroulante en fonction de leur
         * état (sélectionné ou non).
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
