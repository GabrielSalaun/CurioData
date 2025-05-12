package src.fr.univrennes.istic.l2gen.ui.components;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;
import src.fr.univrennes.istic.l2gen.utilis.UIManagerConfigurateur;

/**
 * La classe {@code Boutons} étend {@link javax.swing.JButton} pour créer des
 * boutons personnalisés avec des effets visuels interactifs.
 * <p>
 * Cette classe permet de créer des boutons avec des couleurs de fond et de
 * texte personnalisées, tout en ajoutant des effets visuels lors des
 * interactions avec la souris (survol, clic, relâchement). Les effets visuels
 * peuvent inclure des changements de couleur, des surlignages ou d'autres
 * animations pour améliorer l'expérience utilisateur.
 * </p>
 *
 * <p>
 * Exemple d'utilisation :
 * 
 * <pre>
 * Boutons bouton = new Boutons("Cliquez moi");
 * bouton.setCouleurFond(Color.RED);
 * bouton.setCouleurTexte(Color.WHITE);
 * </pre>
 * </p>
 * 
 * @see javax.swing.JButton
 */
public class Boutons extends JButton {

    /**
     * Couleur de base du bouton.
     */
    private Color couleurBase;

    /**
     * Constructeur de la classe {@code Boutons}.
     * <p>
     * Initialise un bouton avec un nom spécifié et des couleurs de fond et de texte
     * par défaut.
     * </p>
     * <ul>
     * <li>Définit la couleur de texte à celle obtenue via
     * {@link UIManagerConfigurateur#getCouleurBackground1()}.</li>
     * <li>Définit la couleur de fond à celle obtenue via
     * {@link UIManagerConfigurateur#getCouleurElements()}.</li>
     * <li>Configure le bouton avec un fond transparent et sans bordure
     * visible.</li>
     * <li>Active le changement d'apparence au survol et autorise la
     * focalisation.</li>
     * <li>Ajoute des écouteurs de souris pour gérer les interactions avec le
     * bouton.</li>
     * </ul>
     * 
     * @param nom Le nom du bouton.
     */
    public Boutons(String nom) {
        super(nom);
        // Définir la couleur de texte
        setForeground(UIManagerConfigurateur.getCouleurBackground1());
        // Définir la couleur de fond
        setBackground(UIManagerConfigurateur.getCouleurElements());

        // Initialiser la couleur de base de l'objet
        couleurBase = UIManagerConfigurateur.getCouleurElements();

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
     * Initialise un bouton avec un nom spécifié et des couleurs de fond et de texte
     * personnalisées.
     * </p>
     * <ul>
     * <li>Définit la couleur de texte avec la couleur spécifiée dans
     * {@code foreground}.</li>
     * <li>Définit la couleur de fond avec la couleur spécifiée dans
     * {@code background}.</li>
     * <li>Configure le bouton avec un fond transparent et sans bordure
     * visible.</li>
     * <li>Active le changement d'apparence au survol et autorise la
     * focalisation.</li>
     * <li>Ajoute des écouteurs de souris pour gérer les interactions avec le
     * bouton.</li>
     * </ul>
     * 
     * @param name       Le nom du bouton.
     * @param background La couleur de fond du bouton.
     * @param foreground La couleur de texte du bouton.
     */
    public Boutons(String name, Color background, Color foreground) {
        super(name);
        // Définir la couleur de texte
        setForeground(foreground);
        // Initialiser la couleur de base de l'objet
        couleurBase = background;
        // Définir la couleur de fond
        setBackground(couleurBase);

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
     * Redéfinit la méthode {@code paintComponent} pour dessiner le bouton avec des
     * coins arrondis et une couleur de fond.
     * Cette méthode est appelée lors du rendu graphique du bouton. Elle permet de
     * personnaliser l'apparence du bouton
     * en dessinant un rectangle aux coins arrondis avec la couleur de fond
     * spécifiée. La méthode appelle ensuite la méthode
     * {@code paintComponent} de la superclasse pour dessiner tout autre contenu du
     * bouton (comme le texte, etc.).
     * </p>
     *
     * @param graphics Le contexte graphique utilisé pour dessiner le bouton.
     */
    @Override
    protected void paintComponent(Graphics graphics) {
        // Convertir le contexte graphique en Graphics2D
        Graphics2D g2 = (Graphics2D) graphics;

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
     * Ajoute des écouteurs pour gérer les événements de survol, de clic et de
     * relâchement de la souris.
     * <ul>
     * <li>Survol de la souris : change la couleur de fond du bouton lorsque la
     * souris entre dans la zone du bouton.</li>
     * <li>Clic de la souris : change la couleur de fond lorsque le bouton est
     * pressé.</li>
     * <li>Relâchement de la souris : rétablit la couleur de fond originale du
     * bouton lorsque le bouton est relâché.</li>
     * </ul>
     * </p>
     */
    public void listeners() {
        // Ajouter un écouteur de souris au bouton
        addMouseListener(new MouseAdapter() {
            /**
             * Méthode appelée lorsque la souris entre dans la zone du bouton.
             * <p>
             * Change la couleur de fond du bouton lorsque la souris entre dans la zone du
             * bouton.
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
             * Réinitialise la couleur de fond du bouton lorsque la souris sort de la zone
             * du bouton.
             * </p>
             *
             * @param e L'événement de la souris.
             */
            @Override
            public void mouseExited(MouseEvent e) {
                // Réinitialiser la couleur de fond lorsque la souris sort de la zone du bouton
                setBackground(couleurBase);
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
                setBackground(couleurBase);
                // Redessiner le bouton
                repaint();
            }
        });
    }
}
