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

import src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.InterfaceUtilisateur;

public class Scrollpane extends JScrollPane {

    /**
     * Constructeur sans paramètre
     */
    public Scrollpane(){
        super();

        setUIStyle();
    }

    /**
     * Constructeur a 1 paramètre 
     * 
     * @param c Element {@code Component} désignant l'élément a ajouter dans la ScrollBar pouvant être un JPanel, JLabel,...
     */
    public Scrollpane(Component c){
        super(c);

        setUIStyle();

    }

    /**
     * Constructeur a 3 paramètre 
     * 
     * @param c {@code Component} qui désigne l'élément a ajouter dans la ScrollBar
     * @param a {@code int} paramètre de précision du comportement de la ScrollBar
     * @param b {@code int} paramètre de précision du comportemetn de la ScrollBar
     */
    public Scrollpane(Component c, int a, int b) {
        super(c, a, b);

        setUIStyle();
    }

    /**
     * Mise en place du style de la scrollBar 
     */
    private void setUIStyle() {
        // Appliquer Style aux barres
        getVerticalScrollBar().setUI(new MinimalScrollBarUI());
        getHorizontalScrollBar().setUI(new MinimalScrollBarUI());

        // Taille des barres
        getVerticalScrollBar().setPreferredSize(new Dimension(4, Integer.MAX_VALUE));
        getHorizontalScrollBar().setPreferredSize(new Dimension(Integer.MAX_VALUE, 4));

        // pas de bordures
        setBorder(BorderFactory.createEmptyBorder());
    }

    /**
     * Classe de dessin de la scrollBar
     */
    private static class MinimalScrollBarUI extends BasicScrollBarUI {

        /**
         * Ajouter les couleurs
         */
        @Override
        protected void configureScrollBarColors() {
            thumbColor = InterfaceUtilisateur.couleurElements; // Poignée de scroll
            trackColor = InterfaceUtilisateur.couleurBackground1; // Couleur sous la poignée
        }

        /**
         * Supprimer le bouton de diminution de la scrollbar
         */
        @Override
        protected JButton createDecreaseButton(int orientation) {
            return createZeroButton();
        }

        /**
         * Supprimer le bouton d'augmentation de la scrollbar
         */
        @Override
        protected JButton createIncreaseButton(int orientation) {
            return createZeroButton();
        }

        /**
         * Méthode de suppression des boutons 
         * 
         * @return {@code JButton}
         */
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

        /**
         * Dessiner la partie sous la scrollBar
         */
        @Override
        protected void paintTrack(Graphics g, JComponent c, Rectangle trackBounds) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(trackColor);
            g2.fillRect(trackBounds.x, trackBounds.y, trackBounds.width, trackBounds.height);
            g2.dispose();
        }

        /**
         * Dessiner le pointeur de la scroll bar
         */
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
