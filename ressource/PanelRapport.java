package ressource;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;

public class PanelRapport extends JPanel {
    private JButton refresh;
    private static List<String> granulites;
    private static List<String> criteres;

    public PanelRapport(PanelResultat panelD) {
        granulites = new ArrayList<>();
        criteres = new ArrayList<>();
        setLayout(new GridLayout(2, 2));
        setPreferredSize(new Dimension(360, 100));
        setBackground(new Color(71, 78, 104));

        refresh = new JButton("Rafraichir");

        refresh.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                panelD.afficherPanelResultat(granulites, criteres);
            }

        });

        JLabel titre = new JLabel("Rapport :", JLabel.CENTER);
        titre.setForeground(Color.white);
        add(titre);

        add(refresh);
    }

    public static void ajouteGranulite(String granulite) {
        granulites.add(granulite);
    }

    public static void ajouteCritere(String critere) {
        criteres.add(critere);
    }

}
