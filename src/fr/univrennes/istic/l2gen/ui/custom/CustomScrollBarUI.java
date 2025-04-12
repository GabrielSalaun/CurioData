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
import src.fr.univrennes.istic.l2gen.ui.windows.InterfaceUtilisateur;
import src.fr.univrennes.istic.l2gen.utilis.UIManagerConfigurateur;

public class CustomScrollBarUI extends BasicScrollBarUI {
    private Color thumbColor;
    private Color trackColor;
    private int width;
    private JScrollBar bar;

    public CustomScrollBarUI(JScrollBar bar, int width) {
        this.thumbColor = InterfaceUtilisateur.couleurElements;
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
    }

    public CustomScrollBarUI(JScrollBar bar, Color thumbColor, Color trackColor, int width) {
        this.thumbColor = thumbColor;
        this.trackColor = trackColor;
        this.width = width;
        this.bar = bar;
    }

    public void paintThumb(Graphics g, JComponent c, Rectangle thumbBounds) {
        if (bar.getOrientation() == VERTICAL) {
            setThumbBounds(thumbBounds.x, thumbBounds.y, width, (int) thumbBounds.getHeight());
        } else {
            setThumbBounds(thumbBounds.x, thumbBounds.y, (int) thumbBounds.getWidth(), width);
        }

        super.paintThumb(g, c, getThumbBounds());
        int tw = thumbBounds.width;
        int th = thumbBounds.height;
        g.translate(thumbBounds.x, thumbBounds.y);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(trackColor);
        g2.fillRect(0, 0, tw, th);

        g2.setPaint(thumbColor);

        g2.fillRoundRect(0, 0, tw - 1, th - 1, 10, 10);

        g2.setColor(InterfaceUtilisateur.couleurElements);

        g2.drawRoundRect(0, 0, tw - 1, th - 1, 10, 10);
    }

    @Override
    protected void paintTrack(Graphics g, JComponent c, Rectangle trackBounds) {
        super.paintTrack(g, c, trackBounds);
        int tw = trackBounds.width;
        int th = trackBounds.height;
        g.translate(trackBounds.x, trackBounds.y);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(trackColor);
        g2.fillRect(0, 0, tw, th);

    }

    @Override
    protected JButton createDecreaseButton(int orientation) {
        return createZeroButton();
    }

    @Override
    protected JButton createIncreaseButton(int orientation) {
        return createZeroButton();
    }

    private JButton createZeroButton() {
        JButton jbutton = new JButton();
        jbutton.setPreferredSize(new Dimension(0, 0));
        jbutton.setMinimumSize(new Dimension(0, 0));
        jbutton.setMaximumSize(new Dimension(0, 0));
        return jbutton;
    }
}
