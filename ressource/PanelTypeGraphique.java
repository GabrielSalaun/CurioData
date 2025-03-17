package ressource;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

import fr.univrennes.istic.l2gen.visustats.DiagType;

public class PanelTypeGraphique extends JPanel {
    private JButton camembert;
    private JButton fHorizontal;
    private JButton fVertical;
    public static DiagType typeDiagramme;

    /**
     * Création d'objet représentant le panel de choix de type graphique graphique
     */
    public PanelTypeGraphique() {
        typeDiagramme = DiagType.DIAGCOLONNES;

        setLayout(new GridLayout(2, 1));
        setPreferredSize(new Dimension(360, 100));
        setBackground(new Color(71, 78, 104));

        camembert = new JButton("Camembert");
        fHorizontal = new JButton("Faisceau Horizontal");
        fVertical = new JButton("Faisceau Vertical");

        camembert.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                typeDiagramme = DiagType.DIAGCAMEMBERTS;
            }
        });

        fHorizontal.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                typeDiagramme = DiagType.DIAGBARRES;
            }
        });

        fVertical.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                typeDiagramme = DiagType.DIAGCOLONNES;
            }
        });

        // Ajout du titre
        JLabel titre = new JLabel("Type de graphique :", JLabel.CENTER);
        titre.setForeground(Color.white);
        add(titre);

        // Ajout d'un panel contenant les boutons
        JPanel boutons = new JPanel();
        boutons.setLayout(new GridLayout(1, 3));
        boutons.add(camembert);
        boutons.add(fHorizontal);
        boutons.add(fVertical);

        add(boutons);
    }
}
