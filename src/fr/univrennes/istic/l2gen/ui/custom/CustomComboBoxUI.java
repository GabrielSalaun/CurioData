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
                throw new ErreurCritique(
                        "Veuillez instancier le comboBox avant d'utiliser CustomComboBoxUI",
                        CustomCheckBoxUI.class,
                        new NullPointerException("Le comboBox est null"));
            }
            return new BasicComboPopup(comboBox) {
                @Override
                protected JScrollPane createScroller() {
                    JScrollPane scroller = new JScrollPane(list, ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED,
                            ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

                    JScrollBar scrollBar = scroller.getVerticalScrollBar();

                    if (scrollBar == null) {
                        throw new ErreurCritique(
                                "Veuillez instancier le scrollBar avant d'utiliser CustomComboBoxUI",
                                CustomCheckBoxUI.class,
                                new NullPointerException("Le scrollBar est null"));
                    }

                    scrollBar.setUI(new CustomScrollBarUI(scrollBar, scrollWidth));

                    return scroller;
                }
            };
        } catch (Exception e) {
            throw new ErreurCritique(
                    "Veuillez instancier le comboBox avant d'utiliser CustomComboBoxUI",
                    CustomCheckBoxUI.class,
                    new Exception("Erreur lors de la création du popup"));
        }
    }

    @Override
    protected JButton createArrowButton() {
        try {
            JButton arrowButton = new BasicArrowButton(SwingConstants.SOUTH,
                    UIManagerConfigurateur.getCouleurElements(),
                    Color.red, UIManagerConfigurateur.getCouleurBackground2(), Color.green);
            arrowButton.setBorder(BorderFactory.createEmptyBorder());

        } catch (Exception e) {
            throw new ErreurCritique(
                    "Veuillez vérifier le fichier de configuration",
                    CustomCheckBoxUI.class,
                    new Exception("Erreur lors de la création du bouton flèche"));
        }
        return arrowButton;
    }
}
