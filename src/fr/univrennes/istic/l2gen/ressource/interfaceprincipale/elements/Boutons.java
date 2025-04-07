package src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.elements;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Component;

import javax.swing.JButton;

import src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.InterfaceUtilisateur;

public class Boutons extends JButton{
    
    public Boutons(String name){
        super(name);
        setForeground(InterfaceUtilisateur.couleurBackground1);

        //Rendre le fond transparent
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
    }

    @Override
    protected void paintComponent(Graphics g){
        Graphics g2 = (Graphics2D) g;

        g2.setColor(InterfaceUtilisateur.couleurElements);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);

        super.paintComponent(g2);

        g2.dispose();

    }
}
