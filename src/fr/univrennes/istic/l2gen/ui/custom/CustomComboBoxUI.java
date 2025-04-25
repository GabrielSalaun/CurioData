package src.fr.univrennes.istic.l2gen.ui.custom;

import java.awt.Color;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;
import javax.swing.SwingConstants;
import javax.swing.plaf.basic.BasicArrowButton;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicComboPopup;
import javax.swing.plaf.basic.ComboPopup;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurCritique;
import src.fr.univrennes.istic.l2gen.utilis.UIManagerConfigurateur;

public class CustomComboBoxUI extends BasicComboBoxUI {
    private int scrollWidth;

    public CustomComboBoxUI(int scrollWidth) {
        try {
            if (scrollWidth <= 0) {
                throw new IllegalArgumentException("scrollWidth doit être supérieur à 0");
            }
            this.scrollWidth = scrollWidth;
        } catch (IllegalArgumentException e) {
            throw new ErreurCritique("Erreur dans CustomComboBoxUI", CustomCheckBoxUI.class, e);
        } catch (Exception e) {
            throw new ErreurCritique("Erreur inattendue dans CustomComboBoxUI", CustomCheckBoxUI.class, e);
        }
    }

    @Override
    protected ComboPopup createPopup() {
        try {
            if (comboBox == null) {
                throw new IllegalStateException("ComboBox est null");
            }
            return new BasicComboPopup(comboBox) {
                @Override
                protected JScrollPane createScroller() {
                    JScrollPane scroller = new JScrollPane(list, ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED,
                            ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

                    JScrollBar scrollBar = scroller.getVerticalScrollBar();

                    if (scrollBar == null) {
                        throw new IllegalStateException("VerticalScrollBar est null");
                    }

                    scrollBar.setUI(new CustomScrollBarUI(scrollBar, scrollWidth));

                    return scroller;
                }
            };
        } catch (IllegalStateException e) {
            throw new ErreurCritique("Erreur dans CustomComboBoxUI", CustomCheckBoxUI.class, e);
        } catch (Exception e) {
            throw new ErreurCritique("Erreur inattendue dans CustomComboBoxUI", CustomCheckBoxUI.class, e);
        }
    }

    @Override
    protected JButton createArrowButton() {
        JButton arrowButton = new BasicArrowButton(SwingConstants.SOUTH, UIManagerConfigurateur.getCouleurElements(),
                Color.red, UIManagerConfigurateur.getCouleurBackground2(), Color.green);
        arrowButton.setBorder(BorderFactory.createEmptyBorder());
        return arrowButton;
    }
}
