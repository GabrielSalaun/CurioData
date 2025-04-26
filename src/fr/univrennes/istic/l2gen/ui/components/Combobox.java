package src.fr.univrennes.istic.l2gen.ui.components;

import java.awt.Component;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.ListCellRenderer;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurCritique;
import src.fr.univrennes.istic.l2gen.ui.custom.CustomComboBoxUI;
import src.fr.univrennes.istic.l2gen.utilis.UIManagerConfigurateur;

public class Combobox<T> extends JComboBox<T> {

    @SuppressWarnings({ "rawtypes", "unchecked" })
    public Combobox(int scrollWidth) {
        super();
        setModel(new DefaultComboBoxModel());
        setRenderer(new CustomComboBoxRenderer());
        setUI(new CustomComboBoxUI(scrollWidth));

        try {
        setBackground(UIManagerConfigurateur.getCouleurBackground3());
        } catch (Exception e) {
            throw new ErreurCritique(
                "Verifiez que le fichier de configuration est bien présent",
                Combobox.class,
                new Exception("Erreur lors de la sélection de la couleur"));
        }

        setBorder(BorderFactory.createLineBorder(UIManagerConfigurateur.getCouleurElements()));
    }

    @SuppressWarnings("rawtypes")
    private class CustomComboBoxRenderer extends JLabel implements ListCellRenderer {

        public CustomComboBoxRenderer() {
            setOpaque(true);
        }

        @Override
        public Component getListCellRendererComponent(JList list, Object value,
                int index, boolean isSelected, boolean cellHasFocus) {
            setText(value == null ? "" : value.toString());
            try {
                setBackground(UIManagerConfigurateur.getCouleurBackground2());

                if (isSelected) {
                    setBackground(UIManagerConfigurateur.getCouleurBackground1());
                    setBorder(BorderFactory.createLineBorder(UIManagerConfigurateur.getCouleurBackground3()));
                } else {
                    setBackground(UIManagerConfigurateur.getCouleurBackground2());
                    setBorder(BorderFactory.createEmptyBorder());
                }
            } catch (Exception e) {
                throw new ErreurCritique(
                    "Verifiez que le fichier de configuration est bien présent",
                    Combobox.class, 
                    new Exception("Erreur lors de la sélection de la couleur"));
            }

            return this;
        }
    }
}