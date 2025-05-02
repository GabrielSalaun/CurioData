package src.fr.univrennes.istic.l2gen.ui.components;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;
import src.fr.univrennes.istic.l2gen.utilis.UIManagerConfigurateur;

/**
 * La classe {@code Boutons} étend {@code JButton} pour créer des boutons personnalisés avec des effets visuels.
 * <p>
 * Cette classe permet de créer des boutons avec des couleurs de fond et de texte personnalisées, ainsi que des effets visuels
 * lors des interactions de la souris (survol, clic, relâchement).
 * </p>
 */
public class Boutons extends JButton {

    /**
     * Couleur de base du bouton.
     */
    private Color baseColor;

    /**
     * Constructeur de la classe {@code Boutons}.
     * <p>
     * Initialise un bouton avec un nom spécifié et des couleurs de fond et de texte par défaut.
     * </p>
     *
     * @param name Le nom du bouton.
     */
    public Boutons(String name) {
        super(name);
        // Définir la couleur de texte
        setForeground(UIManagerConfigurateur.getCouleurBackground1());
        // Définir la couleur de fond
        setBackground(UIManagerConfigurateur.getCouleurElements());

        // Initialiser la couleur de base de l'objet
        baseColor = UIManagerConfigurateur.getCouleurElements();

        // Rendre le fond transparent
        setContentAreaFilled(false);
        setOpaque(false);
        setFocusPainted(false);
        setRolloverEnabled(true);
        setFocusable(true);

        // Ajouter les écouteurs de souris
        listeners();
    }

    /**
     * Constructeur de la classe {@code Boutons} avec des couleurs personnalisées.
     * <p>
     * Initialise un bouton avec un nom spécifié et des couleurs de fond et de texte personnalisées.
     * </p>
     *
     * @param name        Le nom du bouton.
     * @param background  La couleur de fond du bouton.
     * @param foreground  La couleur de texte du bouton.
     */
    public Boutons(String name, Color background, Color foreground) {
        super(name);
        // Définir la couleur de texte
        setForeground(foreground);
        // Initialiser la couleur de base de l'objet
        baseColor = background;
        // Définir la couleur de fond
        setBackground(baseColor);

        // Rendre le fond transparent
        setContentAreaFilled(false);
        setOpaque(false);
        setFocusPainted(false);
        setRolloverEnabled(true);
        setFocusable(true);

        // Ajouter les écouteurs de souris
        listeners();
    }

    /**
     * Méthode de dessin du composant.
     * <p>
     * Redéfinit la méthode {@code paintComponent} pour dessiner le bouton avec des coins arrondis et une couleur de fond.
     * </p>
     *
     * @param g Le contexte graphique utilisé pour dessiner le bouton.
     */
    @Override
    protected void paintComponent(Graphics g) {
        // Convertir le contexte graphique en Graphics2D
        Graphics2D g2 = (Graphics2D) g;

        // Définir la marge autour du bouton
        int margin = 5;

        // Obtenir les dimensions du bouton
        int x = margin;
        int y = margin;
        int w = getWidth() - margin * 2;
        int h = getHeight() - margin * 2;

        // Définir la couleur de fond du bouton
        g2.setColor(getBackground());
        // Dessiner un rectangle arrondi avec la couleur de fond
        g2.fillRoundRect(x, y, w, h, 20, 20);
        // Appeler la méthode paintComponent de la superclasse
        super.paintComponent(g2);

        // Libérer les ressources graphiques
        g2.dispose();
    }

    /**
     * Méthode pour ajouter des écouteurs de souris au bouton.
     * <p>
     * Ajoute des écouteurs pour gérer les événements de survol, de clic et de relâchement de la souris.
     * </p>
     */
    public void listeners() {
        // Ajouter un écouteur de souris au bouton
        addMouseListener(new MouseAdapter() {
            /**
             * Méthode appelée lorsque la souris entre dans la zone du bouton.
             * <p>
             * Change la couleur de fond du bouton lorsque la souris entre dans la zone du bouton.
             * </p>
             *
             * @param e L'événement de la souris.
             */
            @Override
            public void mouseEntered(MouseEvent e) {
                // Changer la couleur de fond lorsque la souris entre dans la zone du bouton
                setBackground(UIManagerConfigurateur.getCouleurBackground3());
                // Redessiner le bouton
                repaint();
            }

            /**
             * Méthode appelée lorsque la souris sort de la zone du bouton.
             * <p>
             * Réinitialise la couleur de fond du bouton lorsque la souris sort de la zone du bouton.
             * </p>
             *
             * @param e L'événement de la souris.
             */
            @Override
            public void mouseExited(MouseEvent e) {
                // Réinitialiser la couleur de fond lorsque la souris sort de la zone du bouton
                setBackground(baseColor);
                // Redessiner le bouton
                repaint();
            }

            /**
             * Méthode appelée lorsque le bouton est pressé.
             * <p>
             * Change la couleur de fond du bouton lorsque le bouton est pressé.
             * </p>
             *
             * @param e L'événement de la souris.
             */
            @Override
            public void mousePressed(MouseEvent e) {
                // Changer la couleur de fond lorsque le bouton est pressé
                setBackground(UIManagerConfigurateur.getCouleurRouge());
                // Redessiner le bouton
                repaint();
            }

            /**
             * Méthode appelée lorsque le bouton est relâché.
             * <p>
             * Réinitialise la couleur de fond du bouton lorsque le bouton est relâché.
             * </p>
             *
             * @param e L'événement de la souris.
             */
            @Override
            public void mouseReleased(MouseEvent e) {
                // Réinitialiser la couleur de fond lorsque le bouton est relâché
                setBackground(baseColor);
                // Redessiner le bouton
                repaint();
            }
        });
    }
}
