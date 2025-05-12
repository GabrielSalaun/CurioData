package src.fr.univrennes.istic.l2gen.ui.custom;

import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.Icon;
import javax.swing.plaf.basic.BasicCheckBoxUI;
import src.fr.univrennes.istic.l2gen.constants.Propriete;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurFatale;
import src.fr.univrennes.istic.l2gen.ui.components.CheckBox;
import src.fr.univrennes.istic.l2gen.utilis.UIManagerConfigurateur;

/**
 * La classe {@code CustomCheckBoxUI} étend
 * {@link javax.swing.plaf.basic.BasicCheckBoxUI} pour créer une interface
 * utilisateur personnalisée pour les cases à cocher.
 * <p>
 * Cette classe permet de personnaliser l'apparence des cases à cocher utilisées
 * dans l'application, notamment pour la création des rapports de musées et la
 * gestion des options de recherche. Elle permet d'ajuster la couleur, la forme,
 * l'animation au survol, et autres propriétés visuelles des cases à cocher,
 * offrant ainsi une meilleure expérience utilisateur.
 * </p>
 * 
 * <p>
 * Exemple d'utilisation :
 * 
 * <pre>
 * CustomCheckBoxUI customCheckBoxUI = new CustomCheckBoxUI();
 * JCheckBox checkBox = new JCheckBox("Option de rapport");
 * checkBox.setUI(customCheckBoxUI); // Application du style personnalisé
 * </pre>
 * </p>
 * 
 * @see javax.swing.plaf.basic.BasicCheckBoxUI
 */
public class CustomCheckBoxUI extends BasicCheckBoxUI {

    /**
     * Taille de la case à cocher.
     */
    private int checkSize;

    /**
     * Couleur de fond de la case à cocher.
     */
    private Color bgColor;

    /**
     * Couleur de focus de la case à cocher.
     */
    private Color focusColor;

    /**
     * Couleur de la case à cocher.
     */
    private Color checkColor;

    /**
     * Instance de la case à cocher personnalisée.
     */
    private CheckBox checkBox;

    /**
     * Constructeur de la classe {@code CustomCheckBoxUI} qui initialise les
     * propriétés par défaut d'un {@code CheckBox}.
     * <p>
     * Ce constructeur initialise la taille de la case à cocher, la couleur de fond,
     * la couleur de focus et la couleur de la case à cocher. Il crée également un
     * écouteur de souris pour gérer les événements de clic sur la case à cocher.
     * </p>
     *
     * @param checkBox La case à cocher à personnaliser.
     */
    public CustomCheckBoxUI(CheckBox checkBox) {
        super();
        this.checkSize = 20;
        this.bgColor = UIManagerConfigurateur.getCouleurBackground3();
        this.focusColor = UIManagerConfigurateur.getCouleurBackground2();
        this.checkColor = UIManagerConfigurateur.getCouleurBackground1();
        this.checkBox = checkBox;

        initialize();
    }

    /**
     * Constructeur de la classe {@code CustomCheckBoxUI} qui initialise les
     * propriétés personnalisées d'un {@code CheckBox}.
     * <p>
     * Ce constructeur initialise la taille de la case à cocher, la couleur de fond,
     * la couleur de focus et la couleur de la case à cocher. Il crée également un
     * écouteur de souris pour gérer les événements de clic sur la case à cocher.
     * </p>
     *
     * @param checkBox   La case à cocher à personnaliser.
     * @param checkSize  La taille de la case à cocher.
     * @param bgColor    La couleur de fond de la case à cocher.
     * @param focusColor La couleur de focus de la case à cocher.
     * @param checkColor La couleur de la case à cocher.
     */
    public CustomCheckBoxUI(CheckBox checkBox, int checkSize, Color bgColor, Color focusColor, Color checkColor) {
        super();
        this.checkSize = checkSize;
        this.bgColor = bgColor;
        this.focusColor = focusColor;
        this.checkColor = checkColor;
        this.checkBox = checkBox;

        initialize();
    }

    /**
     * Méthode d'initialisation de la case à cocher personnalisée.
     * <p>
     * Cette méthode configure la case à cocher avec les propriétés définies dans le
     * constructeur et ajoute un écouteur de souris pour gérer les événements de
     * clic.
     * </p>
     * <p>
     * Lorsqu'un utilisateur interagit avec la case à cocher, cette méthode assure
     * que l'icône
     * change en fonction de l'état de sélection de la case et que la couleur de
     * fond varie
     * lors du survol de la souris.
     * </p>
     */
    public void initialize() {
        // Définir la couleur de fond de la case à cocher
        checkBox.setBackground(bgColor);
        // Définir l'icône de la case à cocher non sélectionnée
        checkBox.setIcon(unselectedIcon());

        // Ajouter un écouteur de souris pour gérer les événements de clic
        checkBox.addMouseListener(new MouseListener() {

            /**
             * Méthode appelée lorsque la case à cocher est cliquée.
             * <p>
             * Change l'icône en fonction de l'état de sélection de la case à cocher.
             * </p>
             *
             * @param e L'événement de la souris.
             */
            @Override
            public void mouseClicked(MouseEvent e) {
                if (checkBox.isSelected()) {
                    checkBox.setIcon(selectedIcon());
                } else {
                    checkBox.setIcon(unselectedIcon());
                }
            }

            /**
             * Méthode appelée lorsque la souris est pressée sur la case à cocher.
             * <p>
             * Cette méthode est vide car nous ne voulons pas de comportement particulier
             * lors du clic.
             * </p>
             *
             * @param e L'événement de la souris.
             */
            @Override
            public void mousePressed(MouseEvent e) {
                // Cette méthode est vide car nous ne voulons pas de comportement particulier
                // lors du clic
            }

            /**
             * Méthode appelée lorsque la souris entre dans la zone de la case à cocher.
             * <p>
             * Change la couleur de fond lorsque la souris entre dans la zone de la case à
             * cocher.
             * </p>
             *
             * @param e L'événement de la souris.
             */
            @Override
            public void mouseEntered(MouseEvent e) {
                checkBox.setBackground(focusColor);
            }

            /**
             * Méthode appelée lorsque la souris sort de la zone de la case à cocher.
             * <p>
             * Réinitialise la couleur de fond lorsque la souris sort de la zone de la case
             * à cocher.
             * </p>
             *
             * @param e L'événement de la souris.
             */
            @Override
            public void mouseExited(MouseEvent e) {
                checkBox.setBackground(bgColor);
            }

            /**
             * Méthode appelée lorsque la souris est relâchée sur la case à cocher.
             * <p>
             * Cette méthode est vide car nous ne voulons pas de comportement particulier
             * lors du relâchement du clic.
             * </p>
             *
             * @param e L'événement de la souris.
             */
            @Override
            public void mouseReleased(MouseEvent e) {
                // Cette méthode est vide car nous ne voulons pas de comportement particulier
                // lors du relâchement du clic
            }

        });
    }

    /**
     * Méthode de création de l'icône de la case à cocher sélectionnée.
     * <p>
     * Cette méthode crée une icône personnalisée pour la case à cocher
     * avec une image de checkmark. Elle utilise la classe {@code BufferedImage}
     * pour charger l'image à partir d'un fichier et la dessine sur la case à
     * cocher.
     * </p>
     *
     * @return L'icône personnalisée pour la case à cocher sélectionnée.
     * @throws ErreurFatale Si le chemin de l'image est incorrect.
     */
    private Icon selectedIcon() {
        return new Icon() {

            /**
             * Dessine l'icône de la case à cocher sélectionnée.
             *
             * @param c Le composant sur lequel dessiner l'icône.
             * @param g Le contexte graphique utilisé pour dessiner l'icône.
             * @param x La coordonnée x de l'icône.
             * @param y La coordonnée y de l'icône.
             */
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                // Centrer l'icône dans la case à cocher
                x = c.getWidth() / 2 - checkSize / 2;
                y = c.getHeight() / 2 - checkSize / 2;

                // Dessiner le fond de la case à cocher
                g.setColor(checkColor);
                g.fillRect(x, y, checkSize, checkSize);

                // Dessiner la bordure de la case à cocher
                g.setColor(UIManagerConfigurateur.getCouleurElements());
                g.drawRect(x, y, checkSize, checkSize);

                // Charger et dessiner l'image de checkmark
                BufferedImage img = null;
                try {
                    img = ImageIO.read(new File(Propriete.getCheminFichierCheckmark()));
                } catch (IOException e) {
                    throw new ErreurFatale(
                            "Veuillez vérifier le chemin de l'image.",
                            CustomCheckBoxUI.class,
                            new IOException("Erreur lors de la lecture de l'image"));
                }

                g.drawImage(img, x, y, checkSize, checkSize, null);
            }

            /**
             * Retourne la largeur de l'icône.
             *
             * @return La largeur de l'icône.
             */
            @Override
            public int getIconWidth() {
                return checkSize;
            }

            /**
             * Retourne la hauteur de l'icône.
             *
             * @return La hauteur de l'icône.
             */
            @Override
            public int getIconHeight() {
                return checkSize;
            }
        };
    }

    /**
     * Méthode de création de l'icône de la case à cocher non sélectionnée.
     * <p>
     * Cette méthode crée une icône personnalisée pour la case à cocher
     * non sélectionnée. Elle dessine un carré vide avec une bordure.
     * </p>
     *
     * @return L'icône personnalisée pour la case à cocher non sélectionnée.
     */
    private Icon unselectedIcon() {
        // Crée une icône personnalisée pour la case à cocher non sélectionnée
        return new Icon() {

            /**
             * Dessine l'icône de la case à cocher non sélectionnée.
             *
             * @param component      Le composant sur lequel dessiner l'icône.
             * @param graphicsObject Le contexte graphique utilisé pour dessiner l'icône.
             * @param x              La coordonnée x de l'icône.
             * @param y              La coordonnée y de l'icône.
             */
            @Override
            public void paintIcon(Component component, Graphics graphicsObject, int x, int y) {
                // Centrer l'icône dans la case à cocher
                x = component.getWidth() / 2 - checkSize / 2;
                y = component.getHeight() / 2 - checkSize / 2;

                // Dessiner le fond de la case à cocher
                graphicsObject.setColor(checkColor);
                graphicsObject.fillRect(x, y, checkSize, checkSize);

                // Dessiner la bordure de la case à cocher
                graphicsObject.setColor(UIManagerConfigurateur.getCouleurElements());
                graphicsObject.drawRect(x, y, checkSize, checkSize);
            }

            /**
             * Retourne la largeur de l'icône.
             *
             * @return La largeur de l'icône.
             */
            @Override
            public int getIconWidth() {
                return checkSize;
            }

            /**
             * Retourne la hauteur de l'icône.
             *
             * @return La hauteur de l'icône.
             */
            @Override
            public int getIconHeight() {
                return checkSize;
            }
        };
    }
}
