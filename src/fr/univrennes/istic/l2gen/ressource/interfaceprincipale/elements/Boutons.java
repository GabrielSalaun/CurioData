package src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.elements;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JButton;

import src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.InterfaceUtilisateur;

public class Boutons extends JButton {

    public Boutons(String name) {
        super(name);
        setForeground(InterfaceUtilisateur.couleurBackground1);
        setBackground(InterfaceUtilisateur.couleurElements);
        // Rendre le fond transparent
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setRolloverEnabled(true);
        setFocusable(true);

        listeners();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics g2 = (Graphics2D) g;

        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);

        super.paintComponent(g2);

        g2.dispose();

    }

    public void listeners() {
        addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {

                setBackground(InterfaceUtilisateur.couleurBackground3);
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                setBackground(InterfaceUtilisateur.couleurElements);
                repaint();
            }

            @Override
            public void mousePressed(MouseEvent e) {
                setBackground(InterfaceUtilisateur.couleurRouge);
                repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                setBackground(InterfaceUtilisateur.couleurElements);
                repaint();
            }
        });
    }
}
