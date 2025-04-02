package src.fr.univrennes.istic.l2gen.ressource;

import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;


import com.formdev.flatlaf.extras.FlatSVGIcon;
import fr.univrennes.istic.l2gen.visustats.*;
import src.fr.univrennes.istic.l2gen.musee.DiagrammeGenerator;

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

    private JLabel afficherCI;

    private JFrame frame;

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
        
        //CECI EST UN TEST
        afficherCI = new JLabel("Cliquez moi (•̀ᴗ•́)و ̑̑");

        afficherCI.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {
                List<String> l = new ArrayList<>();
                l.add("Musée du 6*7");
                l.add("Auvergne-Rhône-Alpes");
                l.add("Loire");
                l.add("Tarte aux pommes");
                l.add("Saint Etienne");
                l.add("PLACE DU PALAIS DE JUSTICE");
                l.add("2050");
                l.add("Histoire de la vie");
                l.add("Beaucoup, sans être trop, mais un peu quand meme ");
                l.add("Histoire sans la vie");
                l.add("NON");
                l.add("https://www.gnu.org/software/emacs/refcards/pdf/refcard.pdf");
                l.add("PLACE DU PALAIS DE JUSTICE 42022 St etienne");
                PanelCI test = new PanelCI(frame, l);
            }           
            
        });


        panelDiags = new JPanel();
        panelDiags.setBackground(backgroundColor);
        panelDiags.setSize(1000, 720);
        panelDiags.setBorder(BorderFactory.createLineBorder(java.awt.Color.BLACK, 3));
        
        panelDiags.add(afficherCI); // Bouton de test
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
         * DiagrammeGenerator.genererDiagrammes();
         */

        panelDiags.setLayout(new GridLayout(diags.size() + 1, 0, 0, 0));

        String str = "";

        for (String s : PanelDescription.getDonnees().getMuseesSelectionnes()) {
            str += s + "\n";
        }

        JTextArea texte = new JTextArea("Liens des musées correspondants à la sélection :\n\n" + str);
        texte.setFocusable(false);
        texte.setBackground(backgroundColor);
        texte.setForeground(Color.BLACK);

        panelDiags.removeAll();

        for (int i = 0; i < diags.size(); i++) {

            IDataVisualiseur diag = diags.get(i);
            JLabel image = new JLabel();

            if (i == 0) {
                image = new ImagePanel("temporaire/DiagrammeDomainesThematiques.svg", (int) diag.largeur(),
                        (int) (diag.hauteur() * 0.5 * (diag.largeur() / diag.hauteur())));
            } else if (i == 1) {
                image = new ImagePanel("temporaire/DiagrammeCriteres.svg", (int) diag.largeur(),
                        (int) (diag.hauteur() * 0.5 * (diag.largeur() / diag.hauteur())));
            }

            panelDiags.add(image);
        }

        panelDiags.add(texte);
        setViewportView(panelDiags);
    }

    public void setJFrame(JFrame f){
        frame = f;
    }

}
