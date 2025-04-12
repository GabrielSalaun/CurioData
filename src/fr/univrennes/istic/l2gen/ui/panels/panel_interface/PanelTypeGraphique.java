package src.fr.univrennes.istic.l2gen.ui.panels.panel_interface;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import fr.univrennes.istic.l2gen.visustats.DiagType;
import src.fr.univrennes.istic.l2gen.ui.components.Boutons;
import src.fr.univrennes.istic.l2gen.ui.windows.InterfaceUtilisateur;
import src.fr.univrennes.istic.l2gen.utilis.UIManagerConfigurateur;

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
        removeAll();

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
                if (panelDescription != null) {
                    panelDescription.ajoutTypeGraphique();
                }
            }
        });

        fHorizontal.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                typeDiagramme = DiagType.DIAGBARRES;
                if (panelDescription != null) {
                    panelDescription.ajoutTypeGraphique();
                }
            }
        });

        fVertical.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                typeDiagramme = DiagType.DIAGCOLONNES;
                if (panelDescription != null) {
                    panelDescription.ajoutTypeGraphique();
                }
            }
        });

        camembert.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (typeDiagramme != DiagType.DIAGCAMEMBERTS) {
                    camembert.setBackground(InterfaceUtilisateur.couleurBackground3);
                    repaint();
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (typeDiagramme != DiagType.DIAGCAMEMBERTS) {
                    camembert.setBackground(InterfaceUtilisateur.couleurBackground3);
                    repaint();
                } else {
                    camembert.setBackground(InterfaceUtilisateur.couleurElements);
                    repaint();
                }
            }

            @Override
            public void mousePressed(MouseEvent e) {
                camembert.setBackground(InterfaceUtilisateur.couleurRouge);
                repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                camembert.setBackground(InterfaceUtilisateur.couleurElements);
                repaint();
            }
        });

        fHorizontal.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (typeDiagramme != DiagType.DIAGBARRES) {
                    fHorizontal.setBackground(InterfaceUtilisateur.couleurBackground3);
                    repaint();
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (typeDiagramme != DiagType.DIAGBARRES) {
                    fHorizontal.setBackground(InterfaceUtilisateur.couleurBackground3);
                    repaint();
                } else {
                    fHorizontal.setBackground(InterfaceUtilisateur.couleurElements);
                    repaint();
                }
            }

            @Override
            public void mousePressed(MouseEvent e) {
                fHorizontal.setBackground(InterfaceUtilisateur.couleurRouge);
                repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                fHorizontal.setBackground(InterfaceUtilisateur.couleurElements);
                repaint();
            }
        });

        fVertical.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (typeDiagramme != DiagType.DIAGCOLONNES) {
                    fVertical.setBackground(InterfaceUtilisateur.couleurBackground3);
                    repaint();
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (typeDiagramme != DiagType.DIAGCOLONNES) {
                    fVertical.setBackground(InterfaceUtilisateur.couleurBackground3);
                    repaint();
                } else {
                    fVertical.setBackground(InterfaceUtilisateur.couleurElements);
                    repaint();
                }
            }

            @Override
            public void mousePressed(MouseEvent e) {
                fVertical.setBackground(InterfaceUtilisateur.couleurRouge);
                repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                fVertical.setBackground(InterfaceUtilisateur.couleurElements);
                repaint();
            }
        });

        // Ajout du titre
        JLabel titre = new JLabel("Type de graphique :", JLabel.CENTER);
        titre.setFont(UIManagerConfigurateur.getTitreFont());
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
                camembert.setBackground(InterfaceUtilisateur.couleurBackground3); // Réinitialise la couleur des boutons
                fHorizontal.setBackground(InterfaceUtilisateur.couleurBackground3); // Réinitialise la couleur des
                                                                                    // boutons
                fVertical.setBackground(InterfaceUtilisateur.couleurBackground3); // Réinitialise la couleur des boutons
                source.setBackground(Color.lightGray); // Change la couleur du bouton cliqué
            }
        };

        camembert.addActionListener(boutonListener); // Ajout de l'écouteur d'action pour le bouton "Camembert"
        // Ajout de l'écouteur d'action pour le bouton "Faisceau Horizontal"
        fHorizontal.addActionListener(boutonListener);
        fVertical.addActionListener(boutonListener); // Ajout de l'écouteur d'action pour le bouton "Faisceau Vertical"

        fVertical.doClick();
        fVertical.setBackground(InterfaceUtilisateur.couleurElements);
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
