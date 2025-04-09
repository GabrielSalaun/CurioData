package src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.elements;

import java.awt.Component;
import java.awt.Dimension;

import javax.swing.BorderFactory;
import javax.swing.JScrollPane;

import src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.ui.CustomScrollBarUI;

public class Scrollpane extends JScrollPane {

    /**
     * Constructeur sans paramètre
     */
    public Scrollpane() {
        super();

        setUIStyle();
    }

    /**
     * Constructeur a 1 paramètre
     * 
     * @param c Element {@code Component} désignant l'élément a ajouter dans la
     *          ScrollBar pouvant être un JPanel, JLabel,...
     */
    public Scrollpane(Component c) {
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
        getVerticalScrollBar().setUI(new CustomScrollBarUI(getVerticalScrollBar(), 4));
        getHorizontalScrollBar().setUI(new CustomScrollBarUI(getHorizontalScrollBar(), 4));

        // Taille des barres
        getVerticalScrollBar().setPreferredSize(new Dimension(4, Integer.MAX_VALUE));
        getHorizontalScrollBar().setPreferredSize(new Dimension(Integer.MAX_VALUE, 4));

        // pas de bordures
        setBorder(BorderFactory.createEmptyBorder());
    }

}
