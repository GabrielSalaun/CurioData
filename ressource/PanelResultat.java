package ressource;

import java.awt.Color;
import java.awt.GridLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import fr.univrennes.istic.l2gen.visustats.*;
import src.fr.univrennes.istic.l2gen.musee.DiagrammeGenerator;

/**
 * Classe {@code PanelResultat}.
 * Cette classe permet de créer un panneau de résultats personnalisé qui hérite de
 * {@code JScrollPane}.
 */
public class PanelResultat extends JScrollPane {
    public static IDataVisualiseur diag;

    /**
     * Classe interne {@code ImagePanel} héritant de {@code JLabel}.
     * Cette classe permet de créer un panneau d'image à partir d'un fichier SVG.
     */
    public class ImagePanel extends JLabel {

        /**
         * Constructeur de l'ImagePanel.
         * Initialise un nouveau panneau d'image avec un fichier SVG donné,
         * redimensionné aux dimensions spécifiées.
         *
         * @param filename {@code String} correspondant au chemin du fichier SVG
         * @param width    {@code int} correspondant à la largeur de l'image
         * @param height   {@code int} correspondant à la hauteur de l'image
         */
        public ImagePanel(String filename, int width, int height) {
            FlatSVGIcon img = new FlatSVGIcon(filename, width, height);
            img = img.derive((float) 0.15);
            setIcon(img);
        }
    }

    /**
     * Constructeur du panneau de résultats.
     * Initialise un nouveau panneau de résultats avec une couleur de fond, un type
     * de diagramme, des régions, des départements et des critères de sélection.
     *
     * @param backgroundColor {@code Color} correspondant à la couleur de fond du panneau
     * @param typeDiagramme   {@code DiagType} correspondant au type de diagramme à afficher
     * @param regions         {@code String[]} correspondant aux régions sélectionnées
     * @param departements    {@code String[]} correspondant aux départements sélectionnés
     * @param criteres        {@code String...} correspondant aux critères de sélection
     */
    public PanelResultat(Color backgroundColor, DiagType typeDiagramme, String[] regions, String[] departements,
            String... criteres) {
        String[] granulites = new String[regions.length + departements.length];
        for (int i = 0; i < regions.length + departements.length; i++) {
            if (i < regions.length) {
                granulites[i] = regions[i];
            } else {
                granulites[i] = departements[i - regions.length];
            }
        }

        DiagrammeGenerator.creationDiagrammeDomainesThematiques(granulites, criteres, typeDiagramme);

        setDoubleBuffered(true);
        setFocusable(true);

        JPanel diags = new JPanel(new GridLayout(2, 0, 0, 0));
        diags.setBackground(backgroundColor);

        JTextArea texte = new JTextArea("Liens des musées correspondants à la sélection :\n");
        texte.setFocusable(false);
        texte.setBackground(backgroundColor);
        texte.setForeground(Color.black);

        JLabel image = new ImagePanel("temporaire/DiagrammeDomainesThematiques.svg", (int) diag.largeur(),
                (int) (diag.hauteur() * 0.5 * (diag.largeur() / diag.hauteur())));

        diags.add(image);
        diags.add(texte);

        diags.setSize(1000, 720);

        setViewportView(diags);
        setAlignmentY(LEFT_ALIGNMENT);
        setVisible(true);
    }
}
