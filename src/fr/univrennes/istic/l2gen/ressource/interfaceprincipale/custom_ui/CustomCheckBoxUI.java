package src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.custom_ui;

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
import src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.InterfaceUtilisateur;
import src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.elements_ui.CheckBox;

public class CustomCheckBoxUI extends BasicCheckBoxUI {
    private int checkSize;
    private Color bgColor;
    private Color focusColor;
    private Color checkColor;
    private CheckBox checkBox;

    public CustomCheckBoxUI(CheckBox c) {
        super();
        this.checkSize = 20;
        this.bgColor = InterfaceUtilisateur.couleurBackground3;
        this.focusColor = InterfaceUtilisateur.couleurBackground2;
        this.checkColor = InterfaceUtilisateur.couleurBackground1;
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
            }

        });
    }

    private Icon selectedIcon() {
        return new Icon() {

            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                x = c.getWidth() / 2 - checkSize / 2;
                y = c.getHeight() / 2 - checkSize / 2;

                g.setColor(checkColor);
                g.fillRect(x, y, checkSize, checkSize);

                g.setColor(InterfaceUtilisateur.couleurElements);
                g.drawRect(x, y, checkSize, checkSize);

                BufferedImage img = null;
                try {
                    img = ImageIO.read(new File("data/graphisms/checkmark.png"));
                } catch (IOException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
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

                g.setColor(InterfaceUtilisateur.couleurElements);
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
