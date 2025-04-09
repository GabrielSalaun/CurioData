package src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.custom_ui;

import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicComboPopup;
import javax.swing.plaf.basic.ComboPopup;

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

}
