package src.fr.univrennes.istic.l2gen.ui.panels.panel_interface;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import fr.univrennes.istic.l2gen.visustats.DiagType;
import src.fr.univrennes.istic.l2gen.ui.components.Boutons;
import src.fr.univrennes.istic.l2gen.utilis.UIManagerConfigurateur;

/**
 * La classe {@code PanelTypeGraphique} représente un panneau de sélection
 * permettant à l'utilisateur de choisir le type de graphique à afficher.
 * <p>
 * Cette classe hérite de {@code JPanel} et fournit une interface permettant à
 * l'utilisateur de sélectionner différents types de graphiques (par exemple :
 * camembert, faisceau horizontal, faisceau vertical) via des boutons
 * interactifs. Le panneau facilite ainsi l'intégration dynamique de ces choix
 * pour une utilisation dans des rapports ou des visualisations de données.
 * </p>
 * <p>
 * Les différents types de graphiques proposés sont les suivants :
 * </p>
 * <ul>
 * <li><strong>Camembert</strong> : Un graphique circulaire pour représenter les
 * proportions.</li>
 * <li><strong>Faisceau horizontal</strong> : Un graphique à barres horizontales
 * pour comparer des valeurs.</li>
 * <li><strong>Faisceau vertical</strong> : Un graphique à barres verticales
 * pour visualiser des distributions.</li>
 * </ul>
 * <p>
 * Ce panneau permet ainsi de personnaliser l'affichage des graphiques selon les
 * préférences de l'utilisateur en offrant une interface simple et intuitive.
 * </p>
 * 
 * @author CurioData
 * @version 1.0
 */
public class PanelTypeGraphique extends JPanel {

    /**
     * Bouton pour sélectionner le diagramme camembert.
     */
    private JButton camembert;

    /**
     * Bouton pour sélectionner le diagramme Faisceau Horizontal.
     */
    private JButton faisceauHorizontal;

    /**
     * Bouton pour sélectionner le diagramme Faisceau Vertical.
     */
    private JButton faisceauVertical;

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
     * Récupère le panneau de description.
     * <p>
     * Met à jour le panneau de description avec une nouvelle instance fournie.
     * </p>
     *
     * @param newPanelDescription {@code PanelDescription} correspondant au nouveau
     *                            panneau de description
     */
    public void getPanelDescription(PanelDescription newPanelDescription) {
        panelDescription = newPanelDescription;
    }

    /**
     * Constructeur du panneau de choix de type de graphique.
     * <p>
     * Initialise le panneau de choix de type de graphique en appelant la méthode
     * d'initialisation et en définissant le type de diagramme par défaut.
     * </p>
     */
    public PanelTypeGraphique() {
        // Définir le type de diagramme par défaut
        typeDiagramme = DiagType.DIAGCOLONNES;
        // Initialiser le panneau graphique
        initialisation();
    }

    /**
     * Initialise un nouveau panneau avec des boutons pour sélectionner le type de
     * graphique souhaité. Le type de graphique par défaut est le diagramme en
     * colonnes.
     */
    public void initialisation() {
        // Supprimer tous les composants existants du panneau
        removeAll();

        // Définir la disposition du panneau en grille avec 2 lignes et 1 colonne
        setLayout(new GridLayout(2, 1));
        // Définir la taille préférée du panneau
        setPreferredSize(new Dimension(360, 100));

        // Créer les boutons pour chaque type de graphique
        camembert = new Boutons("Camembert");
        faisceauHorizontal = new Boutons("<html><div style='text-align: center'>Faisceau<br>Horizontal</div></html>");
        faisceauVertical = new Boutons("<html><div style='text-align: center'>Faisceau<br>Vertical</div></html>");

        // Ajouter des actions listeners pour chaque bouton
        camembert.addActionListener(e -> {
            // Mettre à jour le type de diagramme et le panneau de description
            typeDiagramme = DiagType.DIAGCAMEMBERTS;
            if (panelDescription != null) {
                panelDescription.ajoutTypeGraphique();
            }
        });

        faisceauHorizontal.addActionListener(e -> {
            // Mettre à jour le type de diagramme et le panneau de description
            typeDiagramme = DiagType.DIAGBARRES;
            if (panelDescription != null) {
                panelDescription.ajoutTypeGraphique();
            }
        });

        faisceauVertical.addActionListener(e -> {
            // Mettre à jour le type de diagramme et le panneau de description
            typeDiagramme = DiagType.DIAGCOLONNES;
            if (panelDescription != null) {
                panelDescription.ajoutTypeGraphique();
            }
        });

        // Ajouter des mouses listeners pour chaque bouton
        camembert.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                // Changer la couleur de fond lorsque la souris entre dans le bouton
                if (typeDiagramme != DiagType.DIAGCAMEMBERTS) {
                    camembert.setBackground(UIManagerConfigurateur.getCouleurBackground3());
                    repaint();
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                // Réinitialiser la couleur de fond lorsque la souris sort du bouton
                if (typeDiagramme != DiagType.DIAGCAMEMBERTS) {
                    camembert.setBackground(UIManagerConfigurateur.getCouleurBackground3());
                    repaint();
                } else {
                    camembert.setBackground(UIManagerConfigurateur.getCouleurElements());
                    repaint();
                }
            }

            @Override
            public void mousePressed(MouseEvent e) {
                // Changer la couleur de fond lorsque le bouton est pressé
                camembert.setBackground(UIManagerConfigurateur.getCouleurRouge());
                repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                // Réinitialiser la couleur de fond lorsque le bouton est relâché
                camembert.setBackground(UIManagerConfigurateur.getCouleurElements());
                repaint();
            }
        });

        faisceauHorizontal.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                // Changer la couleur de fond lorsque la souris entre dans le bouton
                if (typeDiagramme != DiagType.DIAGBARRES) {
                    faisceauHorizontal.setBackground(UIManagerConfigurateur.getCouleurBackground3());
                    repaint();
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                // Réinitialiser la couleur de fond lorsque la souris sort du bouton
                if (typeDiagramme != DiagType.DIAGBARRES) {
                    faisceauHorizontal.setBackground(UIManagerConfigurateur.getCouleurBackground3());
                    repaint();
                } else {
                    faisceauHorizontal.setBackground(UIManagerConfigurateur.getCouleurElements());
                    repaint();
                }
            }

            @Override
            public void mousePressed(MouseEvent e) {
                // Changer la couleur de fond lorsque le bouton est pressé
                faisceauHorizontal.setBackground(UIManagerConfigurateur.getCouleurRouge());
                repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                // Réinitialiser la couleur de fond lorsque le bouton est relâché
                faisceauHorizontal.setBackground(UIManagerConfigurateur.getCouleurElements());
                repaint();
            }
        });

        faisceauVertical.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                // Changer la couleur de fond lorsque la souris entre dans le bouton
                if (typeDiagramme != DiagType.DIAGCOLONNES) {
                    faisceauVertical.setBackground(UIManagerConfigurateur.getCouleurBackground3());
                    repaint();
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                // Réinitialiser la couleur de fond lorsque la souris sort du bouton
                if (typeDiagramme != DiagType.DIAGCOLONNES) {
                    faisceauVertical.setBackground(UIManagerConfigurateur.getCouleurBackground3());
                    repaint();
                } else {
                    faisceauVertical.setBackground(UIManagerConfigurateur.getCouleurElements());
                    repaint();
                }
            }

            @Override
            public void mousePressed(MouseEvent e) {
                // Changer la couleur de fond lorsque le bouton est pressé
                faisceauVertical.setBackground(UIManagerConfigurateur.getCouleurRouge());
                repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                // Réinitialiser la couleur de fond lorsque le bouton est relâché
                faisceauVertical.setBackground(UIManagerConfigurateur.getCouleurElements());
                repaint();
            }
        });

        // Ajouter le titre au panneau
        JLabel titre = new JLabel("Type de graphique :", SwingConstants.CENTER);
        titre.setFont(UIManagerConfigurateur.getTitreFont());
        add(titre);

        // Créer un panneau pour contenir les boutons
        JPanel boutons = new JPanel();
        boutons.setLayout(new GridLayout(1, 3));
        boutons.add(camembert);
        boutons.add(faisceauHorizontal);
        boutons.add(faisceauVertical);

        // Ajouter le panneau de boutons au panneau principal
        add(boutons);

        // Créer un groupe de boutons pour gérer la sélection unique
        ButtonGroup groupeBouton = new ButtonGroup();
        groupeBouton.add(camembert);
        groupeBouton.add(faisceauHorizontal);
        groupeBouton.add(faisceauVertical);

        // Ajouter un action listener pour les boutons
        ActionListener boutonListener = e -> {
            JButton source = (JButton) e.getSource(); // Récupérer le bouton cliqué
            // Réinitialiser la couleur de fond des boutons
            camembert.setBackground(UIManagerConfigurateur.getCouleurBackground3());
            faisceauHorizontal.setBackground(UIManagerConfigurateur.getCouleurBackground3());
            faisceauVertical.setBackground(UIManagerConfigurateur.getCouleurBackground3());
            // Changer la couleur de fond du bouton cliqué
            source.setBackground(Color.lightGray);
        };

        // Ajouter un action listener à chaque bouton
        camembert.addActionListener(boutonListener);
        faisceauHorizontal.addActionListener(boutonListener);
        faisceauVertical.addActionListener(boutonListener);

        // Simuler un clic sur le bouton "Faisceau Vertical" pour le sélectionner par
        // défaut
        faisceauVertical.doClick();
        faisceauVertical.setBackground(UIManagerConfigurateur.getCouleurElements());
    }
}
