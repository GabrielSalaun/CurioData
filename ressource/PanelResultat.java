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
    private String[] granulites;
    private String[] criteres;
    private Color backgroundColor;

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

    public PanelResultat(Color backgroundColor, String[] regions, String[] departements,
            String... criteres) {
        granulites = new String[regions.length + departements.length];
        this.criteres = criteres;
        this.backgroundColor = backgroundColor;

        for (int i = 0; i < regions.length + departements.length; i++) {
            if (i < regions.length) {
                granulites[i] = regions[i];
            } else {
                granulites[i] = departements[i - regions.length];
            }
        }
    }

    public void afficherPanelResultat() {
        DiagrammeGenerator.genererDiagrammes(granulites, criteres);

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
    }
}
