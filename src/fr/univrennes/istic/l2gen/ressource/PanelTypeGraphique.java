package src.fr.univrennes.istic.l2gen.ressource;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import fr.univrennes.istic.l2gen.visustats.DiagType;

/**
 * Classe {@code PanelTypeGraphique}.
 * Cette classe permet de créer un panneau de sélection de type de graphique
 * personnalisé qui hérite de {@code JPanel}. Le panneau propose différents types
 * de graphiques (camembert, faisceau horizontal, faisceau vertical) que l'utilisateur
 * peut sélectionner via des boutons.
 */
public class PanelTypeGraphique extends JPanel {
    private JButton camembert;
    private JButton fHorizontal;
    private JButton fVertical;
    public static DiagType typeDiagramme;
    private PanelDescription panelDescription;

    /**
     * Constructeur du panneau de choix de type de graphique.
     * Appelle l'initialisateur du PanelTypeGraphque
     */
    public PanelTypeGraphique() {
        typeDiagramme = DiagType.DIAGCOLONNES;
        initialisationPanelGraphique();     
    }

    /**
     * Initialise un nouveau panneau avec des boutons pour sélectionner le type de
     * graphique souhaité. Le type de graphique par défaut est le diagramme en colonnes.
     */
    public void initialisationPanelGraphique(){
        setLayout(new GridLayout(2, 1));
        setPreferredSize(new Dimension(360, 100));
        setBackground(new Color(71, 78, 104));

        camembert = new JButton("Camembert");
        fHorizontal = new JButton("Faisceau Horizontal");
        fVertical = new JButton("Faisceau Vertical");

        camembert.addActionListener(new ActionListener() {
            /**
             * Action à effectuer lorsque le bouton "Camembert" est cliqué.
             * Change le type de diagramme à {@code DiagType.DIAGCAMEMBERTS}.
             *
             * @param e {@code ActionEvent} correspondant à l'événement déclenché
             */
            @Override
            public void actionPerformed(ActionEvent e) {
                typeDiagramme = DiagType.DIAGCAMEMBERTS;
                panelDescription.ajoutTypeGraphique();
            }
        });

        fHorizontal.addActionListener(new ActionListener() {
            /**
             * Action à effectuer lorsque le bouton "Faisceau Horizontal" est cliqué.
             * Change le type de diagramme à {@code DiagType.DIAGBARRES}.
             *
             * @param e {@code ActionEvent} correspondant à l'événement déclenché
             */
            @Override
            public void actionPerformed(ActionEvent e) {
                typeDiagramme = DiagType.DIAGBARRES;
                panelDescription.ajoutTypeGraphique();
            }
        });

        fVertical.addActionListener(new ActionListener() {
            /**
             * Action à effectuer lorsque le bouton "Faisceau Vertical" est cliqué.
             * Change le type de diagramme à {@code DiagType.DIAGCOLONNES}.
             *
             * @param e {@code ActionEvent} correspondant à l'événement déclenché
             */
            @Override
            public void actionPerformed(ActionEvent e) {
                typeDiagramme = DiagType.DIAGCOLONNES;
                panelDescription.ajoutTypeGraphique();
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

    public void getPanelDesc(PanelDescription p){
        panelDescription = p;
    }
}
