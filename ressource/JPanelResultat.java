package ressource;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.color.ColorSpace;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.List;

import javax.imageio.ImageIO;
import javax.swing.JPanel;

import fr.univrennes.istic.l2gen.visustats.*;

/*
    — Nombre de musées de chaque domaine thematique selon la granularité choisie.
    — Nombre de musées par d´epartements/régions choisis répondant aux critères sélectionnés.
    — Statistique d’âge des musées sélectionnés (champs annee creation).
    — Liste des musées (avec leur URL) répondant aux critères sélectionnés.
 */

public class JPanelResultat extends JPanel {
    private final Color backgroundColor = Color.pink;

    public JPanelResultat(/* List<Musee> musees */) {
        this.setDoubleBuffered(true);
        this.setFocusable(true);
        this.setVisible(true);
    }

    @Override
    public void paint(Graphics g) {
        BufferedImage img = null;

        // Test d'affichage
        g.setColor(backgroundColor);
        g.fillRect(0, 0, 720, 720);

        try {
            img = ImageIO.read(new File("diagramme.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        g.drawImage(img, 200, 200, this);

        g.dispose();
    }
}
