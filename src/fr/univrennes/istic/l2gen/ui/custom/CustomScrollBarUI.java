package src.fr.univrennes.istic.l2gen.ui.custom;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JScrollBar;
import javax.swing.plaf.basic.BasicScrollBarUI;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurCritique;
import src.fr.univrennes.istic.l2gen.utilis.UIManagerConfigurateur;

/**
 * La classe {@code CustomScrollBarUI} étend
 * {@link javax.swing.plaf.basic.BasicScrollBarUI} pour personnaliser
 * l'apparence et le comportement des barres de défilement dans l'interface
 * graphique.
 * <p>
 * Cette classe permet de créer des barres de défilement entièrement
 * personnalisées, avec des couleurs, des bordures et des animations
 * spécifiques. Elle peut être utilisée pour modifier l'apparence des barres de
 * défilement verticales et horizontales dans les composants de l'interface
 * utilisateur comme {@link JScrollPane}.
 * </p>
 * 
 * <p>
 * Exemple d'utilisation :
 * 
 * <pre>
 * CustomScrollBarUI customScrollBarUI = new CustomScrollBarUI();
 * JScrollPane scrollPane = new JScrollPane();
 * scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
 * scrollPane.getVerticalScrollBar().setUI(customScrollBarUI); // Application du style personnalisé
 * </pre>
 * </p>
 * 
 * @see javax.swing.plaf.basic.BasicScrollBarUI
 */
public class CustomScrollBarUI extends BasicScrollBarUI {

    /**
     * Couleur de la barre de défilement.
     */
    private Color thumbColor;

    /**
     * Couleur de la piste de la barre de défilement.
     */
    private Color trackColor;

    /**
     * Largeur de la barre de défilement.
     */
    private int width;

    /**
     * Barre de défilement.
     */
    private JScrollBar bar;

    /**
     * Constructeur de la classe CustomScrollBarUI qui initialise les propriétés
     * par défaut d'une barre de défilement.
     * 
     * <p>
     * Ce constructeur initialise la couleur du barre, la couleur de la piste et la
     * largeur de la barre de défilement. Il crée également un écouteur de souris
     * pour gérer les événements de clic sur la barre de défilement pour pouvir
     * deplacer la barre.
     * </p>
     * 
     * @param bar   la barre de défilement
     * @param width la largeur de la barre de défilement
     * @throws IllegalArgumentException si la scrollBar est null
     * @throws IllegalArgumentException si la largeur est inférieure ou égale à 0
     * @throws ErreurCritique           si il y a une erreur dans la création de la
     *                                  barre de défilement personnalisée
     * @throws ErreurCritique           si il y a une erreur inattendue dans la
     *                                  création de la barre de défilement
     *                                  personnalisée
     */
    public CustomScrollBarUI(JScrollBar bar, int width) {
        try {
            if (bar == null) {
                throw new IllegalArgumentException("JScrollBar ne peut pas être null");
            }
            if (width <= 0) {
                throw new IllegalArgumentException("La largeur doit être supérieure à 0");
            }

            this.thumbColor = UIManagerConfigurateur.getCouleurElements();
            this.trackColor = UIManagerConfigurateur.getCouleurBackground1();
            this.width = width;
            this.bar = bar;

            bar.setBorder(BorderFactory.createEmptyBorder());

            if (bar.getOrientation() == VERTICAL) {
                bar.setPreferredSize(new Dimension(width, Integer.MAX_VALUE));
                bar.setUnitIncrement(20);
            } else {
                bar.setPreferredSize(new Dimension(Integer.MAX_VALUE, width));
                bar.setUnitIncrement(20);
            }
        } catch (IllegalArgumentException e) {
            throw new ErreurCritique("Erreur dans la création de la barre de défilement personnalisée",
                    CustomScrollBarUI.class, e);
        } catch (Exception e) {
            throw new ErreurCritique("Erreur inattendue dans la création de la barre de défilement personnalisée",
                    CustomScrollBarUI.class, e);
        }
    }

    /**
     * Constructeur de la classe CustomScrollBarUI qui initialise les propriétés
     * personnalisées d'une barre de défilement.
     * 
     * <p>
     * Ce constructeur initialise la couleur de la barre, la couleur de la piste et
     * la largeur de la barre de défilement. Il crée également un écouteur de souris
     * pour gérer les événements de clic sur la barre de défilement pour pouvir
     * deplacer la barre.
     * </p>
     * 
     * @param bar        la barre de défilement
     * @param thumbColor la couleur de la barre
     * @param trackColor la couleur de la piste
     * @param width      la largeur de la barre de défilement
     * @throws IllegalArgumentException si la scrollBar est null
     * @throws IllegalArgumentException si la couleur de la barre est null
     * @throws IllegalArgumentException si la largeur est inférieure ou égale à 0
     * @throws ErreurCritique           si il y a une erreur dans la création de la
     *                                  barre de défilement personnalisée
     * @throws ErreurCritique           si il y a une erreur inattendue dans la
     *                                  création de la barre de défilement
     *                                  personnalisée
     */
    public CustomScrollBarUI(JScrollBar bar, Color thumbColor, Color trackColor, int width) {
        try {
            if (bar == null) {
                throw new IllegalArgumentException("JScrollBar ne peut pas être null");
            }
            if (thumbColor == null || trackColor == null) {
                throw new IllegalArgumentException("Couleurs ne peuvent pas être nulles");
            }
            if (width <= 0) {
                throw new IllegalArgumentException("La largeur doit être supérieure à 0");
            }

            this.thumbColor = thumbColor;
            this.trackColor = trackColor;
            this.width = width;
            this.bar = bar;
        } catch (IllegalArgumentException e) {
            throw new ErreurCritique("Erreur dans la création de la barre de défilement personnalisée",
                    CustomScrollBarUI.class, e);
        } catch (Exception e) {
            throw new ErreurCritique("Erreur inattendue dans la création de la barre de défilement personnalisée",
                    CustomScrollBarUI.class, e);
        }
    }

    /**
     * Méthode d'initialisation de la barre de défilement personnalisée.
     * 
     * <p>
     * Cette méthode configure la barre de défilement avec les paramètres
     * graphiques définis dans le constructeur et ajoute un écouteur de souris
     * pour gérer les événements de clic.
     * </p>
     * 
     * @param graphics    composant graphique
     * @param component   piste de la barre de défilement
     * @param thumbBounds rectangle de la barre de défilement
     * @throws ErreurCritique si le composant est null
     */
    @Override
    public void paintThumb(Graphics graphics, JComponent component, Rectangle thumbBounds) {
        if (thumbBounds == null) { // Vérification si le rectangle est null
            throw new ErreurCritique(
                    "Le rectangle de la barre de défilement ne peut pas être null",
                    CustomScrollBarUI.class,
                    new NullPointerException("Le rectangle est null"));
        }

        if (bar.getOrientation() == VERTICAL) {
            setThumbBounds(thumbBounds.x, thumbBounds.y, width, (int) thumbBounds.getHeight());
        } else {
            setThumbBounds(thumbBounds.x, thumbBounds.y, (int) thumbBounds.getWidth(), width);
        }

        super.paintThumb(graphics, component, getThumbBounds());
        int tw = thumbBounds.width;
        int th = thumbBounds.height;
        graphics.translate(thumbBounds.x, thumbBounds.y);

        Graphics2D g2 = (Graphics2D) graphics;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(trackColor);
        g2.fillRect(0, 0, tw, th);
        g2.setPaint(thumbColor);
        g2.fillRoundRect(0, 0, tw - 1, th - 1, 10, 10);
        g2.setColor(UIManagerConfigurateur.getCouleurElements());
        g2.drawRoundRect(0, 0, tw - 1, th - 1, 10, 10);
    }

    /**
     * Méthode d'initialisation de la piste de la barre de défilement
     * 
     * <p>
     * Cette méthode configure la piste de la barre de défilement avec les
     * paramètres graphiques définis dans le constructeur.
     * </p>
     * 
     * @param g           composant graphique
     * @param c           piste de la barre de défilement
     * @param trackBounds rectangle de la barre de défilement
     * @throws ErreurCritique si le rectangle est null
     */
    @Override
    protected void paintTrack(Graphics g, JComponent c, Rectangle trackBounds) {
        if (trackBounds == null) {
            throw new ErreurCritique(
                    "Le rectangle de la barre de défilement ne peut pas être null",
                    CustomScrollBarUI.class,
                    new NullPointerException("Le rectangle est null"));
        }

        super.paintTrack(g, c, trackBounds);
        int tw = trackBounds.width;
        int th = trackBounds.height;
        g.translate(trackBounds.x, trackBounds.y);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(trackColor);
        g2.fillRect(0, 0, tw, th);

    }

    /**
     * Méthode d'initialisation du bouton de la barre de défilement
     * 
     * <p>
     * Cette méthode configure le bouton de la barre de défilement avec
     * l'orientation spécifiée. Elle crée un bouton de taille nulle pour
     * masquer le bouton de défilement par défaut.
     * </p>
     * 
     * @param orientation l'orientation du bouton
     * @return le bouton de défilement personnalisé
     */
    @Override
    protected JButton createDecreaseButton(int orientation) {
        return createZeroButton();
    }

    /**
     * Méthode d'initialisation du bouton de la barre de défilement
     * 
     * <p>
     * Cette méthode configure le bouton de la barre de défilement avec
     * l'orientation spécifiée. Elle crée un bouton de taille nulle pour
     * masquer le bouton de défilement par défaut.
     * </p>
     * 
     * @param orientation l'orientation du bouton
     * @return le bouton de défilement personnalisé
     */
    @Override
    protected JButton createIncreaseButton(int orientation) {
        return createZeroButton();
    }

    /**
     * Méthode de création d'un bouton de taille nulle
     * 
     * <p>
     * Cette méthode crée un bouton de taille nulle.
     * </p>
     * 
     * @return le bouton de taille nulle
     */
    private JButton createZeroButton() {
        JButton jbutton = new JButton();
        jbutton.setPreferredSize(new Dimension(0, 0));
        jbutton.setMinimumSize(new Dimension(0, 0));
        jbutton.setMaximumSize(new Dimension(0, 0));
        return jbutton;
    }
}
