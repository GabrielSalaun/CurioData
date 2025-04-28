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
 * creation d'un checkBox personnalisé pour l'interface graphique du projet
 * 
 * <p>
 * un {@code CustomCheckBoxUI} est une classe qui étend {@link BasicCheckBoxUI} 
 * pour créer une interface utilisateur personnalisée pour les cases à cocher.
 * elle sert dans l'application pour customiser le raport des musées 
 * et les options de recherche.
 * </p>
 * 
 * 
 * */
public class CustomCheckBoxUI extends BasicCheckBoxUI {
    private int checkSize;
    private Color bgColor;
    private Color focusColor;
    private Color checkColor;
    private CheckBox checkBox;

    /**
     * Constructeur de la classe CustomCheckBoxUI qui initialise les propriétés
     * par défaut d'un CheckBox.
     * 
     * <p>
     * Ce constructeur initialise la taille de la case à cocher, la couleur de fond,
     * la couleur de focus et la couleur de la case à cocher. Il crée également un
     * écouteur de souris pour gérer les événements de clic sur la case à cocher.
     * </p>
     */
    public CustomCheckBoxUI(CheckBox c) {
        super();
        this.checkSize = 20;
        this.bgColor = UIManagerConfigurateur.getCouleurBackground3();
        this.focusColor = UIManagerConfigurateur.getCouleurBackground2();
        this.checkColor = UIManagerConfigurateur.getCouleurBackground1();
        this.checkBox = c;

        initialize();
    }

    /**
     * Constructeur de la classe CustomCheckBoxUI qui initialise les propriétés
     * personnalisées d'un CheckBox.
     * 
     * <p>
     * Ce constructeur initialise la taille de la case à cocher, la couleur de fond,
     * la couleur de focus et la couleur de la case à cocher. Il crée également un
     * écouteur de souris pour gérer les événements de clic sur la case à cocher.
     * </p>
     * @param c le CheckBox à personnaliser
     * @param checkSize  la taille de la case à cocher
     * @param bgColor    la couleur de fond de la case à cocher
     * @param focusColor la couleur de focus de la case à cocher
     * @param checkColor la couleur de la case à cocher
     */
    public CustomCheckBoxUI(CheckBox c, int checkSize, Color bgColor, Color focusColor, Color checkColor) {
        super();
        this.checkSize = checkSize;
        this.bgColor = bgColor;
        this.focusColor = focusColor;
        this.checkColor = checkColor;
        this.checkBox = c;

        initialize();
    }

    /**
     * Méthode d'initialisation de la case à cocher personnalisée.
     * 
     * <p>
     * Cette méthode configure la case à cocher avec les propriétés définies dans le
     * constructeur et ajoute un écouteur de souris pour gérer les événements de
     * clic.
     * </p>
     */
    public void initialize() {
        checkBox.setBackground(bgColor);
        checkBox.setIcon(unselectedIcon());

        checkBox.addMouseListener(new MouseListener() {

            @Override
            public void mouseClicked(MouseEvent e) {
                if (checkBox.isSelected()) {
                    checkBox.setIcon(selectedIcon());
                } else {
                    checkBox.setIcon(unselectedIcon());
                }
            }

            @Override
            public void mousePressed(MouseEvent e) {
                // Cette méthode est vide car nous ne voulons pas de comportement particulier
                // lors du clic
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                checkBox.setBackground(focusColor);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                checkBox.setBackground(bgColor);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                // Cette méthode est vide car nous ne voulons pas de comportement particulier
                // lors du relâchement du clic
            }

        });
    }

    /**
     * methode de création de l'icône de la case à cocher sélectionnée.
     * 
     * <p>
     * cette méthode crée une icône personnalisée pour la case à cocher
     * avec une image de checkmark. elle utilise la classe BufferedImage pour
     * charger l'image à partir d'un fichier et la dessine sur la case à cocher.
     * </p>
     * @throws ErreurFatale si le chemin de l'image est incorrect
     */
    private Icon selectedIcon() {
        return new Icon() {

            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                x = c.getWidth() / 2 - checkSize / 2;
                y = c.getHeight() / 2 - checkSize / 2;

                g.setColor(checkColor);
                g.fillRect(x, y, checkSize, checkSize);

                g.setColor(UIManagerConfigurateur.getCouleurElements());
                g.drawRect(x, y, checkSize, checkSize);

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

            @Override
            public int getIconWidth() {
                return checkSize;
            }

            @Override
            public int getIconHeight() {
                return checkSize;
            }
        };
    }

    /**
     * méthode de création de l'icône de la case à cocher non sélectionnée.
     * 
     * <p>
     * cette méthode crée une icône personnalisée pour la case à cocher
     * non sélectionnée. elle dessine un carré vide avec une bordure.
     * </p>
     */
    private Icon unselectedIcon() {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                x = c.getWidth() / 2 - checkSize / 2;
                y = c.getHeight() / 2 - checkSize / 2;

                g.setColor(checkColor);
                g.fillRect(x, y, checkSize, checkSize);

                g.setColor(UIManagerConfigurateur.getCouleurElements());
                g.drawRect(x, y, checkSize, checkSize);
            }

            @Override
            public int getIconWidth() {
                return checkSize;
            }

            @Override
            public int getIconHeight() {
                return checkSize;
            }
        };
    }
}


