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
    private JButton refresh; // Buttton pour rafraichir les diagrammes affichés dans PanelResultat.
    private static List<String> granulites; // Liste de granulites choisis.
    private static List<String> criteres; // Liste des criteres de selection choisis.

    public PanelRapport(PanelResultat panelD) {
        // Initialisation des Listes
        granulites = new ArrayList<>();
        criteres = new ArrayList<>();

        // Mis en forme du panel.
        setLayout(new GridLayout(2, 2));
        setPreferredSize(new Dimension(360, 100));
        setBackground(new Color(71, 78, 104));
        // setBackground(Color.WHITE);
        // Creation d'un button "Rafraichir" pour actualiser l'affichage de
        // PanelResultat.
        refresh = new JButton("Rafraichir");

        // Détection d'un clic sur le button.
        refresh.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                // Lorsque le button est cliqué on appelle l'affichage des resultats dans
                // PanelResultat.
                panelD.afficherPanelResultat(granulites, criteres);
            }

        });

        // Creation d'un Label "Rapport" pour identifier le Panel.
        JLabel titre = new JLabel("Rapport :", JLabel.CENTER);

        // Colore le label en blanc.
        titre.setForeground(Color.white);

        // Ajouts du label et du button au Panel.
        add(titre);
        add(refresh);
    }

    public static void ajouteGranulite(String granulite) {
        // Ajoute la granulite à la liste des granulites choisis.
        granulites.add(granulite);
    }

    public static void ajouteCritere(String critere) {
        // Ajoute le critere à la liste des criteres de selection choisis.
        criteres.add(critere);
    }

}
