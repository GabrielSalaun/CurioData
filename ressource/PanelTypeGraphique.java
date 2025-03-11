package ressource;

import java.awt.GridLayout;

import javax.swing.*;

public class PanelTypeGraphique extends JPanel{
    private JButton camembert;
    private JButton fHorizontal;
    private JButton fVertical;

    /**
     * Création d'objet représentant le panel de choix de type graphique graphique 
     */
    public PanelTypeGraphique(){
        //setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setLayout(new GridLayout(2,2));


        camembert = new JButton("Camembert");
        fHorizontal = new JButton("Faisceau Horizontal");
        fVertical = new JButton("Faisceau Vertical");

        add(new JLabel("Choisissez un type de graphique :"));
        // Espacement entre les éléments
        //add(Box.createVerticalStrut(10)); 
        add(camembert);
        add(fHorizontal);
        add(fVertical);
    }
}
