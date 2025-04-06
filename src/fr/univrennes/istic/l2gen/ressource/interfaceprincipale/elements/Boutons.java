package src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.elements;

import java.awt.Component;
import java.awt.Graphics;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.border.Border;

import src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.InterfaceUtilisateur;

public class Boutons extends JButton{
    
    public Boutons(String name){
        super(name);

        setBackground(InterfaceUtilisateur.couleurElements);
        setForeground(InterfaceUtilisateur.couleurBackground1);

        setBorder(new RoundBtn(10));
    }
}

class RoundBtn implements Border{
    private int r;
    RoundBtn(int r) {
        this.r = r;
    }
    public Insets getBorderInsets(Component c) {
        return new Insets(this.r+1, this.r+1, this.r+2, this.r);
    }
    public boolean isBorderOpaque() {
        return true;
    }
    public void paintBorder(Component c, Graphics g, int x, int y, 
    int width, int height) {
        g.drawRoundRect(x, y, width-1, height-1, r, r);
    }
}
