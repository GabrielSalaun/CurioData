package src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.elements;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Paint;
import java.awt.Rectangle;
import java.awt.GradientPaint;

import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.ListCellRenderer;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicComboPopup;
import javax.swing.plaf.basic.BasicScrollBarUI;
import javax.swing.plaf.basic.ComboPopup;

import src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.InterfaceUtilisateur;

public class Combobox<T> extends JComboBox<T> {

    @SuppressWarnings({ "rawtypes", "unchecked" })
    public Combobox() {
        super();

        setModel(new DefaultComboBoxModel());
        setRenderer(new CustomComboBoxRenderer());

        setUI(new CustomComboBoxUI());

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
                setBorder(BorderFactory.createLineBorder(InterfaceUtilisateur.couleurBackground3));
            } else {
                setBackground(InterfaceUtilisateur.couleurBackground2);
                setBorder(BorderFactory.createEmptyBorder());
            }

            return this;
        }

    }

    private class CustomScrollBarUI extends BasicScrollBarUI {
        public void paintThumb(Graphics g, JComponent c, Rectangle thumbBounds) {
            setThumbBounds(thumbBounds.x, thumbBounds.y, 10, (int) thumbBounds.getHeight());

            super.paintThumb(g, c, getThumbBounds());
            int tw = thumbBounds.width;
            int th = thumbBounds.height;
            g.translate(thumbBounds.x, thumbBounds.y);
            Graphics2D g2 = (Graphics2D) g;
            Paint gp = null;

            if (this.scrollbar.getOrientation() == JScrollBar.VERTICAL) {
                gp = new GradientPaint(0, 0,
                        InterfaceUtilisateur.couleurBackground1, tw, 0,
                        InterfaceUtilisateur.couleurBackground2);
            }

            g2.setColor(InterfaceUtilisateur.couleurBackground1);
            g2.fillRect(1, 0, tw, th);

            g2.setPaint(gp);
            g2.fillRoundRect(0, 0, tw - 1, th - 1, 10, 10);

            g2.setColor(InterfaceUtilisateur.couleurElements);
            g2.drawRoundRect(0, 0, tw - 1, th - 1, 10, 10);

            g2.drawLine(0, 0, 0, th - 1);
        }

        @Override
        protected void paintTrack(Graphics g, JComponent c, Rectangle trackBounds) {
            super.paintTrack(g, c, trackBounds);
            int tw = trackBounds.width;
            int th = trackBounds.height;
            g.translate(trackBounds.x, trackBounds.y);
            Graphics2D g2 = (Graphics2D) g;

            g2.setColor(InterfaceUtilisateur.couleurBackground1);
            g2.fillRect(0, 0, tw, th);

            g2.setColor(InterfaceUtilisateur.couleurElements);
            g2.drawRect(0, 0, tw, th);

        }

        @Override
        protected JButton createDecreaseButton(int orientation) {
            return createZeroButton();
        }

        @Override
        protected JButton createIncreaseButton(int orientation) {
            return createZeroButton();
        }

        private JButton createZeroButton() {
            JButton jbutton = new JButton();
            jbutton.setPreferredSize(new Dimension(0, 0));
            jbutton.setMinimumSize(new Dimension(0, 0));
            jbutton.setMaximumSize(new Dimension(0, 0));
            return jbutton;
        }
    }

    private class CustomComboBoxUI extends BasicComboBoxUI {

        @Override
        public void installDefaults() {
            super.installDefaults();
            setBorder(BorderFactory.createLineBorder(InterfaceUtilisateur.couleurElements, 1));
        }

        @Override
        protected ComboPopup createPopup() {
            return new BasicComboPopup(comboBox) {
                @Override
                protected JScrollPane createScroller() {
                    JScrollPane scroller = new JScrollPane(list, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

                    JScrollBar scrollBar = scroller.getVerticalScrollBar();

                    scrollBar.setUI(new CustomScrollBarUI());

                    scrollBar.setPreferredSize(new Dimension(10, scrollBar.getHeight()));

                    return scroller;
                }
            };

        }

    }

}