package src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.elements;

import java.awt.Component;

import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.ListCellRenderer;
import javax.swing.plaf.basic.BasicComboBoxUI;

import src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.InterfaceUtilisateur;

public class Combobox<T> extends JComboBox<T> {

    @SuppressWarnings({ "rawtypes", "unchecked" })
    public Combobox() {
        super();

        setModel(new DefaultComboBoxModel());
        setRenderer(new CustomComboBoxRenderer());

        setUI(new BasicComboBoxUI() {
            @Override
            public void installDefaults() {
                super.installDefaults();
                setBorder(BorderFactory.createLineBorder(InterfaceUtilisateur.couleurElements, 1));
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