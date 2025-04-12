package src.fr.univrennes.istic.l2gen.ui.components;

import java.awt.Component;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.ListCellRenderer;
import src.fr.univrennes.istic.l2gen.ui.custom.CustomComboBoxUI;
import src.fr.univrennes.istic.l2gen.ui.windows.InterfaceUtilisateur;
import src.fr.univrennes.istic.l2gen.utilis.UIManagerConfigurateur;

public class Combobox<T> extends JComboBox<T> {
    private int scrollWidth;

    @SuppressWarnings({ "rawtypes", "unchecked" })
    public Combobox(int scrollWidth) {
        super();
        this.scrollWidth = scrollWidth;

        setModel(new DefaultComboBoxModel());
        setRenderer(new CustomComboBoxRenderer());

        setUI(new CustomComboBoxUI(scrollWidth));

        setBackground(InterfaceUtilisateur.couleurBackground3);

        setBorder(BorderFactory.createLineBorder(InterfaceUtilisateur.couleurElements, 1));
    }

    @SuppressWarnings("rawtypes")
    private class CustomComboBoxRenderer extends JLabel implements ListCellRenderer {

        public CustomComboBoxRenderer() {
            setOpaque(true);
        }

        @Override
        public Component getListCellRendererComponent(JList list, Object value,
                int index, boolean isSelected, boolean cellHasFocus) {
            setText(value.toString());
            setBackground(InterfaceUtilisateur.couleurBackground2);

            if (isSelected) {
                setBackground(UIManagerConfigurateur.getCouleurBackground1());
                setBorder(BorderFactory.createLineBorder(InterfaceUtilisateur.couleurBackground3));
            } else {
                setBackground(InterfaceUtilisateur.couleurBackground2);
                setBorder(BorderFactory.createEmptyBorder());
            }

            return this;
        }
    }
}