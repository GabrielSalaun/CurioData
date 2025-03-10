package ressource;

import javax.swing.*;

public class PanelTypeGraphique extends JPanel{
    private JButton camembert;
    private JButton fHorizontal;
    private JButton fVertical;

    public PanelTypeGraphique(){
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        camembert = new JButton("Camembert");
        fHorizontal = new JButton("Faisceau Horizontal");
        fVertical = new JButton("Faisceau Vertical");

        add(new JLabel("Choisissez un type de graphique :"));
        add(Box.createVerticalStrut(10)); // Espacement
        add(camembert);
        add(fHorizontal);
        add(fVertical);
    }
}
