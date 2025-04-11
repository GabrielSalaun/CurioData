package src.fr.univrennes.istic.l2gen.ui.panels.panel_interface;

import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.event.MouseEvent;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import fr.univrennes.istic.l2gen.visustats.*;
import src.fr.univrennes.istic.l2gen.constants.Propriete;
import src.fr.univrennes.istic.l2gen.service.generation.GenerateurDiagramme;
import src.fr.univrennes.istic.l2gen.service.gestion.Musee;
import src.fr.univrennes.istic.l2gen.ui.components.CheckBox;
import src.fr.univrennes.istic.l2gen.ui.components.Scrollpane;
import src.fr.univrennes.istic.l2gen.ui.windows.InterfaceUtilisateur;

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
public class PanelResultat extends Scrollpane {

    /**
     * Liste des diagrammes à afficher dans le panneau de résultats.
     * <p>
     * Cette liste est initialisée dans la méthode {@code afficherPanelResultat()}.
     * </p>
     */
    public static List<IDataVisualiseur> diags;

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
            setIcon(img);
        }
    }

    private class TexteBouton extends JLabel {

        public TexteBouton(Musee musee) {
            setText(musee.getNomOfficiel() + " | " + musee.getRegion() + " ; " + musee.getDepartement() + "\n");
            setFont(InterfaceUtilisateur.corpsFonts);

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
                    l.add(musee.getDomainesThematiques().toString());
                    l.add(musee.getVille());
                    l.add(musee.getAdresse());
                    l.add(musee.getAnneeDeCreation());
                    l.add(musee.getCategorie());
                    l.add(musee.getHistoire());
                    l.add(musee.getThemes().toString());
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
        PanelResultat.diags = new ArrayList<>();

        setDoubleBuffered(true);
        setFocusable(true);

        panelDiags = new JPanel();
        panelDiags.setBackground(backgroundColor);
        panelDiags.setSize(1000, 720);
        // panelDiags.setBorder(BorderFactory.createLineBorder(java.awt.Color.BLACK,
        // 3));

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
         */ GenerateurDiagramme.genererDiagrammes();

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
        texte.setFont(InterfaceUtilisateur.titresFonts);

        panelDiags.removeAll();

        JCheckBox check1 = new CheckBox();
        JCheckBox check2 = new CheckBox(100);
        JCheckBox check3 = new CheckBox(50, Color.GRAY, Color.LIGHT_GRAY, Color.PINK);

        // TEST DES CHECKBOX CUSTOM

        JPanel paneltest = new JPanel();
        paneltest.setBounds(0, 0, 360, 200);
        paneltest.setLayout(new GridLayout(3, 1, 0, 5));
        paneltest.setBackground(InterfaceUtilisateur.couleurBackground1);

        paneltest.add(check1);
        paneltest.add(check2);
        paneltest.add(check3);

        panelDiags.add(paneltest);

        // FIN DU TEST

        double time = System.currentTimeMillis();

        while (System.currentTimeMillis() - time < 500) {
        }

        for (int i = 0; i < diags.size(); i++) {

            IDataVisualiseur diag = diags.get(i);
            JLabel image = new JLabel();

            int width = (int) (diag.largeur() * (800 / diag.largeur()));
            int height = (int) (diag.hauteur() * (800 / diag.largeur()));

            if (i == 0) {
                image = new ImagePanel(
                        Propriete.getCheminDossierDiagramme() + Propriete.getNomDiagrammeDomaineThematique(),
                        width,
                        height);
            } else if (i == 1) {
                image = new ImagePanel(Propriete.getCheminDossierDiagramme() + Propriete.getNomDiagrammeCritere(),
                        width, height);
            } else if (i == 2) {
                image = new ImagePanel(Propriete.getCheminDossierDiagramme() + Propriete.getNomDiagrammeAnneeCreation(),
                        width, height);
            }

            // DIAGRAMME DÉSACTIVER POUR TESTER DES TRUCS.
            panelDiags.add(image);
        }

        JPanel panelText = new JPanel();
        panelText.setBounds(0, 200, 360, 520);
        panelText.setLayout(new GridLayout(0, 1, 0, 5));
        panelText.setBackground(InterfaceUtilisateur.couleurBackground1);

        panelText.add(texte);

        for (JLabel label : labels) {
            panelText.add(label);
        }

        panelDiags.add(panelText);

        setViewportView(panelDiags);
    }

    public void setJFrame(JFrame f) {
        frame = f;
    }
}