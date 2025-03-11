package ressource;

import java.awt.Dimension;
import java.awt.GridLayout;

import javax.swing.*;

public class Rapport extends JPanel{
    private JButton refresh;

    public Rapport(){
        setLayout(new GridLayout(2,2));
        setPreferredSize(new Dimension(360,100));

        refresh = new JButton("Rafraichir");

        
        add(new JLabel("Rapport :", JLabel.CENTER));

        add(refresh);
    }
}
