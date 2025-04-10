package src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.custom_ui;

import java.awt.Color;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.plaf.basic.BasicArrowButton;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicComboPopup;
import javax.swing.plaf.basic.ComboPopup;

import src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.InterfaceUtilisateur;

public class CustomComboBoxUI extends BasicComboBoxUI {
    private int scrollWidth;

    public CustomComboBoxUI(int scrollWidth) {
        this.scrollWidth = scrollWidth;
    }

    @Override
    protected ComboPopup createPopup() {
        return new BasicComboPopup(comboBox) {
            @Override
            protected JScrollPane createScroller() {
                JScrollPane scroller = new JScrollPane(list, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                        JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

                JScrollBar scrollBar = scroller.getVerticalScrollBar();

                scrollBar.setUI(new CustomScrollBarUI(scrollBar, scrollWidth));

                return scroller;
            }
        };

    }

    @Override
    protected JButton createArrowButton() {
        JButton arrowButton = new BasicArrowButton(BasicArrowButton.SOUTH, InterfaceUtilisateur.couleurElements,
                Color.red, InterfaceUtilisateur.couleurBackground2, Color.green);
        arrowButton.setBorder(BorderFactory.createEmptyBorder());
        return arrowButton;
    }

}
