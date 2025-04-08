package src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.elements;

import java.awt.Component;

import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.ListCellRenderer;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicComboBoxUI;

import src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.InterfaceUtilisateur;

public class Combobox<T> extends JComboBox<T> {

    @SuppressWarnings({ "rawtypes", "unchecked" })
    public Combobox() {
        super();

        setModel(new DefaultComboBoxModel());
        setBorder(new EmptyBorder(0, 0, 0, 0));
        setRenderer(new CustomComboBoxRenderer());

        setUI(new BasicComboBoxUI() {
            @Override
            public void installDefaults() {
                super.installDefaults();
                // pas de bordures sur le Jcombobox
                comboBox.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
            }
        });

        setFont(InterfaceUtilisateur.corpsFonts);
        setBackground(InterfaceUtilisateur.couleurBackground3);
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
            setFont(InterfaceUtilisateur.corpsFonts);
            setBackground(InterfaceUtilisateur.couleurBackground2);

            if (isSelected) {
                setBackground(InterfaceUtilisateur.couleurBackground1);
            } else {
                setBackground(InterfaceUtilisateur.couleurBackground2);
            }

            return this;
        }

    }

}