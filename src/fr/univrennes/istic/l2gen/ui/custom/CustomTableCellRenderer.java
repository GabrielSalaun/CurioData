package src.fr.univrennes.istic.l2gen.ui.custom;

import java.awt.Component;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.TableCellRenderer;

import src.fr.univrennes.istic.l2gen.utilis.UIManagerConfigurateur;

public class CustomTableCellRenderer extends JLabel implements TableCellRenderer {

    public CustomTableCellRenderer() {
        super.setOpaque(true);
    }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
            boolean hasFocus, int row, int column) {

        setText(value.toString());

        if (hasFocus) {
            setBackground(UIManagerConfigurateur.getCouleurBackground1());
            setBorder(BorderFactory.createLineBorder(UIManagerConfigurateur.getCouleurBackground1()));
        } else {
            setBackground(UIManagerConfigurateur.getCouleurBackground2());
            setBorder(BorderFactory.createEmptyBorder());
        }

        return this;
    }

}