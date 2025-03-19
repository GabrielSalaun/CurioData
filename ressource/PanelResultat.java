package ressource;

import java.awt.Color;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import com.formdev.flatlaf.extras.FlatSVGIcon;

import fr.univrennes.istic.l2gen.visustats.*;
import src.fr.univrennes.istic.l2gen.musee.DiagrammeGenerator;

/*
    — Nombre de musées de chaque domaine thematique selon la granularité choisie.
    — Nombre de musées par d´epartements/régions choisis répondant aux critères sélectionnés.
    — Statistique d’âge des musées sélectionnés (champs annee creation).
    — Liste des musées (avec leur URL) répondant aux critères sélectionnés.
 */

public class PanelResultat extends JScrollPane {
    public static List<IDataVisualiseur> diags;
    private String[] granulites;
    private String[] criteres;
    private Color backgroundColor;
    private JPanel panelDiags;

    public class ImagePanel extends JLabel {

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
        PanelResultat.diags = new ArrayList<>();

        for (int i = 0; i < regions.length + departements.length; i++) {
            if (i < regions.length) {
                granulites[i] = regions[i];
            } else {
                granulites[i] = departements[i - regions.length];
            }
        }

        setDoubleBuffered(true);
        setFocusable(true);

        panelDiags = new JPanel();

        panelDiags.setBackground(backgroundColor);
        panelDiags.setSize(1000, 720);

        setViewportView(panelDiags);
        setAlignmentY(LEFT_ALIGNMENT);

    }

    public void afficherPanelResultat() {
        diags.clear();
        DiagrammeGenerator.genererDiagrammes(granulites, criteres);
        DiagrammeGenerator.genererDiagrammes(granulites, criteres);

        panelDiags.setLayout(new GridLayout(diags.size() + 1, 0, 0, 0));

        JTextArea texte = new JTextArea("Liens des musées correspondants à la selection :\n");

        texte.setFocusable(false);
        texte.setBackground(backgroundColor);
        texte.setForeground(Color.black);

        panelDiags.removeAll();

        for (IDataVisualiseur diag : diags) {

            JLabel image = new ImagePanel("temporaire/DiagrammeDomainesThematiques.svg", (int) diag.largeur(),
                    (int) (diag.hauteur() * 0.5 * (diag.largeur() / diag.hauteur())));

            panelDiags.add(image);
        }

        panelDiags.add(texte);

        setViewportView(panelDiags);
    }

}
