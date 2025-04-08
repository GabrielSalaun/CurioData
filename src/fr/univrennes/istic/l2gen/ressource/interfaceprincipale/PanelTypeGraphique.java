package src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import fr.univrennes.istic.l2gen.visustats.DiagType;
import src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.elements.Boutons;

/**
 * La classe {@code PanelTypeGraphique}.
 * <p>
 * Cette classe permet de créer un panneau de sélection de type de graphique
 * personnalisé qui hérite de {@code JPanel}. Le panneau propose différents
 * types de graphiques (camembert, faisceau horizontal, faisceau vertical) que
 * l'utilisateur peut sélectionner via des boutons.
 * </p>
 *
 * @author Groupe A
 */
public class PanelTypeGraphique extends JPanel {

    /**
     * Boutons pour sélectionner le diagramme camembert
     */
    private JButton camembert;

    /**
     * Boutons pour sélectionner le diagramme Faisceau Horizontal.
     */
    private JButton fHorizontal;

    /**
     * Boutons pour sélectionner le diagramme Faisceau Vertical.
     */
    private JButton fVertical;

    /**
     * Type de diagramme sélectionné.
     * <p>
     * Cette variable est commentée car elle n'est pas utilisée dans le code
     * actuel.
     * </p>
     */
    public static DiagType typeDiagramme;

    /**
     * Panneau de description associé.
     * <p>
     * Ce panneau est utilisé pour afficher des informations supplémentaires sur le
     * type de graphique sélectionné.
     * </p>
     */
    private PanelDescription panelDescription;

    /**
     * Constructeur du panneau de choix de type de graphique.
     * <p>
     * Initialise le panneau de choix de type de graphique en appelant la méthode
     * d'initialisation et en définissant le type de diagramme par défaut.
     * </p>
     */
    public PanelTypeGraphique() {
        typeDiagramme = DiagType.DIAGCOLONNES;
        initialisationPanelGraphique();
    }

    /**
     * Initialise un nouveau panneau avec des boutons pour sélectionner le type de
     * graphique souhaité. Le type de graphique par défaut est le diagramme en
     * colonnes.
     */
    public void initialisationPanelGraphique() {
        setLayout(new GridLayout(2, 1));
        setPreferredSize(new Dimension(360, 100));
        setBackground(InterfaceUtilisateur.couleurBackground2);

        camembert = new Boutons("Camembert");
        fHorizontal = new Boutons("<html><div style='text-align: center'>Faisceau<br>Horizontal</div></html>");
        fVertical = new Boutons("<html><div style='text-align: center'>Faisceau<br>Vertical</div></html>");

        camembert.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                typeDiagramme = DiagType.DIAGCAMEMBERTS;
                panelDescription.ajoutTypeGraphique();
            }
        });

        fHorizontal.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                typeDiagramme = DiagType.DIAGBARRES;
                panelDescription.ajoutTypeGraphique();
            }
        });

        fVertical.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                typeDiagramme = DiagType.DIAGCOLONNES;
                panelDescription.ajoutTypeGraphique();
            }
        });

        // Ajout du titre
        JLabel titre = new JLabel("Type de graphique :", JLabel.CENTER);
        titre.setForeground(Color.BLACK);
        titre.setFont(InterfaceUtilisateur.titresFonts);
        add(titre);

        // Ajout d'un panneau contenant les boutons
        JPanel boutons = new JPanel();
        boutons.setBackground(InterfaceUtilisateur.couleurBackground2);
        boutons.setLayout(new GridLayout(1, 3));
        boutons.add(camembert);
        boutons.add(fHorizontal);
        boutons.add(fVertical);

        add(boutons);

        // Ajout des boutons à un groupe de boutons
        ButtonGroup groupeBouton = new ButtonGroup();
        groupeBouton.add(camembert);
        groupeBouton.add(fHorizontal);
        groupeBouton.add(fVertical);

        // Ajout d'un écouteur d'action pour les boutons
        ActionListener boutonListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JButton source = (JButton) e.getSource(); // Récupère le bouton cliqué
                camembert.setBackground(null); // Réinitialise la couleur des boutons
                fHorizontal.setBackground(null); // Réinitialise la couleur des boutons
                fVertical.setBackground(null); // Réinitialise la couleur des boutons
                source.setBackground(Color.lightGray); // Change la couleur du bouton cliqué
            }
        };

        camembert.addActionListener(boutonListener); // Ajout de l'écouteur d'action pour le bouton "Camembert"
        // Ajout de l'écouteur d'action pour le bouton "Faisceau Horizontal"
        fHorizontal.addActionListener(boutonListener);
        fVertical.addActionListener(boutonListener); // Ajout de l'écouteur d'action pour le bouton "Faisceau Vertical"
    }

    /**
     * Récupère le panneau de description.
     * <p>
     * Met à jour le panneau de description avec une nouvelle instance fournie.
     * </p>
     *
     * @param newPanelDescription {@code PanelDescription} correspondant au nouveau
     *                            panneau de description
     */
    public void getPanelDesc(PanelDescription newPanelDescription) {
        panelDescription = newPanelDescription;
    }
}
