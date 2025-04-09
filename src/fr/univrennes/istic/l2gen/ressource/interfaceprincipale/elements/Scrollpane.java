package src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.elements;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JScrollPane;
import javax.swing.plaf.basic.BasicScrollBarUI;

public class Scrollpane extends JScrollPane {

    public Scrollpane(){
        super();

        setUIStyle();
    }

    public Scrollpane(Component c){
        super(c);

        setUIStyle();

    }

    public Scrollpane(Component c, int vsbPolicy, int hsbPolicy) {
        super(c, vsbPolicy, hsbPolicy);
        setUIStyle();
    }


    private void setUIStyle() {
        // Appliquer notre style de scrollbar aux deux barres
        getVerticalScrollBar().setUI(new MinimalScrollBarUI());
        getHorizontalScrollBar().setUI(new MinimalScrollBarUI());

        // Réduire la taille des barres
        getVerticalScrollBar().setPreferredSize(new Dimension(4, Integer.MAX_VALUE));
        getHorizontalScrollBar().setPreferredSize(new Dimension(Integer.MAX_VALUE, 4));

        // Optionnel : pas de bordure autour du JScrollPane
        setBorder(BorderFactory.createEmptyBorder());
    }

    // UI custom intégrée
    private static class MinimalScrollBarUI extends BasicScrollBarUI {

        @Override
        protected void configureScrollBarColors() {
            thumbColor = Color.GRAY;
            trackColor = new Color(0, 0, 0, 0); // Transparent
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
            JButton button = new JButton();
            button.setPreferredSize(new Dimension(0, 0));
            button.setMinimumSize(new Dimension(0, 0));
            button.setMaximumSize(new Dimension(0, 0));
            button.setFocusable(false);
            button.setBorder(null);
            button.setOpaque(false);
            return button;
        }

        @Override
        protected void paintTrack(Graphics g, JComponent c, Rectangle trackBounds) {
            // Rien ici = pas de piste
        }

        @Override
        protected void paintThumb(Graphics g, JComponent c, Rectangle thumbBounds) {
            if (!scrollbar.isEnabled()) return;

            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(thumbColor);
            g2.fillRoundRect(thumbBounds.x, thumbBounds.y, thumbBounds.width, thumbBounds.height, 10, 10);
            g2.dispose();
        }
    }
}
