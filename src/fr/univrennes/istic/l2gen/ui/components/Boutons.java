package src.fr.univrennes.istic.l2gen.ui.components;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurCritique;
import src.fr.univrennes.istic.l2gen.utilis.UIManagerConfigurateur;

public class Boutons extends JButton {

    private Color baseColor;

    public Boutons(String name) {
        super(name);
        try {
            setForeground(UIManagerConfigurateur.getCouleurBackground1());
            setBackground(UIManagerConfigurateur.getCouleurElements());
        } catch (Exception e) {
            setForeground(Color.WHITE); // couleur par défaut
            setBackground(Color.GRAY); // couleur par défaut
            throw new ErreurCritique(
                    "Verifiez que le fichier de configuration est bien présent",
                    Boutons.class,
                    new Exception("Erreur lors de la sélection de la couleur"));
        }
        baseColor = UIManagerConfigurateur.getCouleurElements(); // initialiser la couleur de base de l'objet

        // Rendre le fond transparent
        setContentAreaFilled(false);
        setOpaque(false);
        setFocusPainted(false);
        setRolloverEnabled(true);
        setFocusable(true);

        listeners();
    }

    public Boutons(String name, Color background, Color foreground) {
        super(name);
        setForeground(foreground);
        baseColor = background; // initialiser la couleur de base de l'objet
        setBackground(baseColor);

        // Rendre le fond transparent
        setContentAreaFilled(false);
        setOpaque(false);
        setFocusPainted(false);
        setRolloverEnabled(true);
        setFocusable(true);

        listeners();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;

        int margin = 5;

        // Obtention des dimensions du bouton
        int x = margin;
        int y = margin;
        int w = getWidth() - margin * 2;
        int h = getHeight() - margin * 2;

        g2.setColor(getBackground());
        g2.fillRoundRect(x, y, w, h, 20, 20);
        super.paintComponent(g2);

        g2.dispose();

    }

    public void listeners() {
        addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                try {
                    setBackground(UIManagerConfigurateur.getCouleurBackground3());
                } catch (Exception ex) {
                    setBackground(Color.LIGHT_GRAY); // couleur par défaut
                    throw new ErreurCritique(
                        "Verifiez que le fichier de configuration est bien présent",
                        Boutons.class, 
                        new Exception("Erreur lors de la sélection de la couleur"));
                }
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                setBackground(baseColor);
                repaint();
            }

            @Override
            public void mousePressed(MouseEvent e) {
                try {
                    setBackground(UIManagerConfigurateur.getCouleurRouge());
                } catch (Exception ex) {
                    setBackground(Color.RED); // couleur par défaut
                    throw new ErreurCritique(
                        "Verifiez que le fichier de configuration est bien présent", 
                        Boutons.class,
                        new Exception("Erreur lors de la sélection de la couleur"));
                }
                repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                setBackground(baseColor);
                repaint();
            }
        });
    }
}
