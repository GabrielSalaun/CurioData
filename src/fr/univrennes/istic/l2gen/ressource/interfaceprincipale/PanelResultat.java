package src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale;

import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import java.awt.event.MouseEvent;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import fr.univrennes.istic.l2gen.visustats.*;
import src.fr.univrennes.istic.l2gen.musee.DiagrammeGenerator;
import src.fr.univrennes.istic.l2gen.musee.Musee;

/**
 * La classe {@code PanelResultat}.
 * <p>
 * Cette classe représente un panneau de résultats qui affiche des diagrammes et
 * des informations
 * sur les musées en fonction des critères et granularités sélectionnés. Elle
 * hérite de {@code JScrollPane}.
 * </p>
 *
 * @author Groupe A
 */
public class PanelResultat extends JScrollPane {

    /**
     * Liste des diagrammes à afficher dans le panneau de résultats.
     * <p>
     * Cette liste est initialisée dans la méthode {@code afficherPanelResultat()}.
     * </p>
     */
    public static List<IDataVisualiseur> diags;

    /**
     * Couleur de fond du panneau de résultats.
     */
    private Color backgroundColor;

    /**
     * Panneau interne pour afficher les diagrammes et les informations.
     */
    private JPanel panelDiags;

    private JFrame frame;

    private PanelCarteIdentite panelCI;

    /**
     * Classe interne {@code ImagePanel} qui hérite de {@code JLabel}.
     * <p>
     * Cette classe permet d'afficher une image SVG avec des dimensions spécifiques.
     * </p>
     */
    public class ImagePanel extends JLabel {
        /**
         * Constructeur de la classe {@code ImagePanel}.
         *
         * @param filename Le nom du fichier SVG à afficher.
         * @param width    La largeur de l'image.
         * @param height   La hauteur de l'image.
         */
        public ImagePanel(String filename, int width, int height) {
            FlatSVGIcon img = new FlatSVGIcon(filename, width, height);
            img = img.derive((float) 0.15);
            setIcon(img);
        }
    }

    private class TexteBouton extends JLabel {

        public TexteBouton(Musee musee) {
            setText(musee.getNomOfficiel() + " | " + musee.getRegion() + " ; " + musee.getDepartement() + "\n");
            setForeground(Color.black);

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    if (panelCI != null) {
                        panelCI.quitter();
                        if (musee.getNomOfficiel().equals(panelCI.getNom())) {
                            panelCI = null;
                            return;
                        }
                    }

                    List<String> l = new ArrayList<>();
                    l.add(musee.getNomOfficiel());
                    l.add(musee.getRegion());
                    l.add(musee.getDepartement());
                    l.add(musee.getDomaineThematiques().toString());
                    l.add("Saint Etienne");
                    l.add("PLACE DU PALAIS DE JUSTICE");
                    l.add(musee.getAnneeDeCreation());
                    l.add("Histoire de la vie");
                    l.add("Beaucoup, sans être trop, mais un peu quand meme ");
                    l.add("Histoire sans la vie");
                    l.add((musee.isProtected() == true ? "OUI" : "NON"));
                    l.add(musee.getUrl());
                    l.add(musee.getCoordonnees());
                    panelCI = new PanelCarteIdentite(frame, l);
                }
            });
        }
    }

    /**
     * Constructeur du panneau de résultats.
     * <p>
     * Initialise le panneau de résultats avec une couleur de fond spécifiée et
     * configure
     * les propriétés de base du panneau.
     * </p>
     *
     * @param backgroundColor La couleur de fond du panneau.
     */
    public PanelResultat(Color backgroundColor) {
        this.backgroundColor = backgroundColor;
        PanelResultat.diags = new ArrayList<>();

        setDoubleBuffered(true);
        setFocusable(true);

        panelDiags = new JPanel();
        panelDiags.setBackground(backgroundColor);
        panelDiags.setSize(1000, 720);
        panelDiags.setBorder(BorderFactory.createLineBorder(java.awt.Color.BLACK, 3));

        add(panelDiags);

        setViewportView(panelDiags);

        setAlignmentY(LEFT_ALIGNMENT);
    }

    /**
     * Affiche le panneau de résultats avec les diagrammes et les informations
     * correspondantes.
     * <p>
     * Génère les diagrammes en fonction des granularités et critères sélectionnés,
     * puis les affiche dans le panneau. Ajoute également une zone de texte pour
     * afficher les liens des musées correspondants.
     * </p>
     */
    public void afficherPanelResultat() {
        diags.clear();

        /*
         * Suppression temporaire des diagrammes pour la presentation
         */ DiagrammeGenerator.genererDiagrammes();

        panelDiags.setLayout(new GridLayout(0, 1, 0, 1));

        List<JLabel> labels = new ArrayList<>();

        if (panelCI != null) {
            panelCI.quitter();
        }

        // Crer les boutons pour afficher le panel de droite.
        for (Musee m : PanelDescription.getDonnees().getMuseesSelectionnes()) {
            TexteBouton bouton = new TexteBouton(m);
            labels.add(bouton);
        }

        JLabel texte = new JLabel("Liens des musées correspondants à la sélection :");

        panelDiags.removeAll();

        double time = System.currentTimeMillis();

        while (System.currentTimeMillis() - time < 500) {
        }

        for (int i = 0; i < diags.size(); i++) {

            IDataVisualiseur diag = diags.get(i);
            JLabel image = new JLabel();

            if (i == 0) {
                image = new ImagePanel("temporaire/DiagrammeDomainesThematiques.svg", (int) diag.largeur(),
                        (int) (diag.hauteur() * 0.5 * (diag.largeur() / diag.hauteur())));
            } else if (i == 1) {
                image = new ImagePanel("temporaire/DiagrammeCriteres.svg", 480 * 11, 216 * 11);
            } else if (i == 2) {
                image = new ImagePanel("temporaire/DiagrammeAnneesCreation.svg", 480 * 11, 216 * 11);
            }

            panelDiags.add(image);
        }

        panelDiags.add(texte);
        panelDiags.add(new JLabel(""));

        for (JLabel label : labels) {
            panelDiags.add(label);
        }

        setViewportView(panelDiags);
    }

    public void setJFrame(JFrame f) {
        frame = f;
    }

}
