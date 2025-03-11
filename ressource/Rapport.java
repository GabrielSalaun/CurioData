package ressource;

import java.awt.GridLayout;

import javax.swing.*;

public class Rapport extends JPanel{
    private JButton refresh;

    public Rapport(){
        //setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setLayout(new GridLayout(2,2));
        refresh = new JButton("Rafraichir");

        
        add(new JLabel("Rapport :"));

        // Ajouter un espacement vertical de 10 px
        //add(Box.createVerticalStrut(10));

        add(refresh);
    }
}
