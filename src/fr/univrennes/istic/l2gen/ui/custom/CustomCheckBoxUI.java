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
import src.fr.univrennes.istic.l2gen.exceptions.ErreurFatale;
import src.fr.univrennes.istic.l2gen.ui.components.CheckBox;
import src.fr.univrennes.istic.l2gen.utilis.UIManagerConfigurateur;

public class CustomCheckBoxUI extends BasicCheckBoxUI {
    private int checkSize;
    private Color bgColor;
    private Color focusColor;
    private Color checkColor;
    private CheckBox checkBox;

    public CustomCheckBoxUI(CheckBox c) {
        super();
        this.checkSize = 20;
        this.bgColor = UIManagerConfigurateur.getCouleurBackground3();
        this.focusColor = UIManagerConfigurateur.getCouleurBackground2();
        this.checkColor = UIManagerConfigurateur.getCouleurBackground1();
        this.checkBox = c;

        initialize();
    }

    public CustomCheckBoxUI(CheckBox c, int checkSize, Color bgColor, Color focusColor, Color checkColor) {
        super();
        this.checkSize = checkSize;
        this.bgColor = bgColor;
        this.focusColor = focusColor;
        this.checkColor = checkColor;
        this.checkBox = c;
        
        initialize();
    }

    public void initialize() {
        try {
            checkBox.setBackground(bgColor);
            checkBox.setIcon(unselectedIcon());

            checkBox.addMouseListener(new MouseListener() {

                @Override
                public void mouseClicked(MouseEvent e) {
                    try {
                        if (checkBox.isSelected()) {
                            checkBox.setIcon(selectedIcon());
                        } else {
                            checkBox.setIcon(unselectedIcon());
                        }
                    } catch (RuntimeException ex) {
                        throw new ErreurFatale("Erreur lors du clic sur la case à cocher", CustomCheckBoxUI.class, ex);
                    }
                }

                @Override
                public void mousePressed(MouseEvent e) {
                    // Cette méthode est vide car nous ne voulons pas de comportement particulier lors du clic
                }

                @Override
                public void mouseEntered(MouseEvent e) {
                    try {
                        checkBox.setBackground(focusColor);
                    } catch (RuntimeException ex) {
                        throw new ErreurFatale("Erreur lors de l'entrée de la souris", CustomCheckBoxUI.class, ex);
                    }
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    try {
                        checkBox.setBackground(bgColor);
                    } catch (RuntimeException ex) {
                        throw new ErreurFatale("Erreur lors de la sortie de la souris", CustomCheckBoxUI.class, ex);
                    }
                }

                @Override
                public void mouseReleased(MouseEvent e) {
                    // Cette méthode est vide car nous ne voulons pas de comportement particulier lors du relâchement du clic
                }

            });
        } catch (RuntimeException ex) {
            throw new ErreurFatale("Erreur lors de l'initialisation de la case à cocher", CustomCheckBoxUI.class, ex);
        }
    }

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
                    img = ImageIO.read(new File("data/graphisms/checkmark.png"));
                } catch (IOException e) {
                    throw new ErreurFatale("Erreur lors du chargement de l'image de la case à cocher", CustomCheckBoxUI.class, e);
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
