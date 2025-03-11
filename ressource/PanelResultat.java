package ressource;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.JLabel;
import javax.swing.JPanel;

import com.formdev.flatlaf.extras.FlatSVGIcon;

/*
    — Nombre de musées de chaque domaine thematique selon la granularité choisie.
    — Nombre de musées par d´epartements/régions choisis répondant aux critères sélectionnés.
    — Statistique d’âge des musées sélectionnés (champs annee creation).
    — Liste des musées (avec leur URL) répondant aux critères sélectionnés.
 */

public class PanelResultat extends JPanel {

    public class ImagePanel extends JLabel {

        public ImagePanel(String filename, int width, int height) {
            FlatSVGIcon img = new FlatSVGIcon(filename, width, height);
            img = img.derive((float) 1);
            setIcon(img);
            setText(filename);
        }
    }

    public PanelResultat() {
        this.setDoubleBuffered(true);
        this.setFocusable(true);
        this.setVisible(true);

        setLayout(new GridLayout(1, 1, 0, 0));

        // Ajouter un panneau central pour le résultat

        JLabel image = new ImagePanel("temp/Diagramme_Barres.svg", 1280, 720);
        add(image, BorderLayout.CENTER);

    }
}
