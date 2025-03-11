package ressource;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;

import javax.swing.*;

public class Rapport extends JPanel{
    private JButton refresh;

    public Rapport(){
        setLayout(new GridLayout(2,2));
        setPreferredSize(new Dimension(360,100));
        setBackground(new Color(71, 78, 104));

        refresh = new JButton("Rafraichir");

        JLabel titre = new JLabel("Rapport :", JLabel.CENTER);
        titre.setForeground(Color.white);
        add(titre);

        add(refresh);
    }
}
