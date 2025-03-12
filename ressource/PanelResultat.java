package ressource;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextPane;
import javax.swing.JViewport;
import javax.swing.GroupLayout.Alignment;
import javax.swing.text.JTextComponent;

import com.formdev.flatlaf.extras.FlatSVGIcon;

/*
    — Nombre de musées de chaque domaine thematique selon la granularité choisie.
    — Nombre de musées par d´epartements/régions choisis répondant aux critères sélectionnés.
    — Statistique d’âge des musées sélectionnés (champs annee creation).
    — Liste des musées (avec leur URL) répondant aux critères sélectionnés.
 */

public class PanelResultat extends JScrollPane {

    public class ImagePanel extends JLabel {

        public ImagePanel(String filename, int width, int height) {
            FlatSVGIcon img = new FlatSVGIcon(filename, width, height);
            img = img.derive((float) 1.05);
            setIcon(img);
        }
    }

    public PanelResultat(Color backgroundColor) {
        this.setDoubleBuffered(true);
        this.setFocusable(true);
        this.setVisible(true);

        // Ajouter un panneau central pour le résultat

        JLabel image = new ImagePanel("temp/Diagramme_Barres.svg", 720, 360);
        JLabel image2 = new ImagePanel("temp/Diagramme_Barres.svg", 720, 360);

        JPanel diags = new JPanel(new GridLayout(3, 1, 0, 0));
        diags.setBackground(backgroundColor);

        diags.add(image);
        diags.add(image2);

        JTextArea texte = new JTextArea("""
                    Test du display de texte:

                    dbwtehhrsfezrhtyfylkjjhryjubklhj;yjth
                    xtrfjhge<rhguhviuyjthrdtfkcg,fnbgfghn
                    dwfnjxyktuylifutytyrtrqgewsdtfcgyuk
                    wdjtxfycguvhimojkphjgrgyjtrhsgefrhdcghjvkb;,hf
                    <sgdfghkvjklbkhgeqfsgthjlbk;yrg
                    tu;:fdhhv:jkv:ghgeqfztyfuiomphoytgefrgjg
                    dwhchvkjjrgsfh
                    dwfghxhefqgfhhv:kjjtrtjykugfnfbgfhjk
                """);

        texte.setFocusable(false);
        texte.setBackground(backgroundColor);
        texte.setForeground(Color.black);

        diags.add(texte);

        setViewportView(diags);
        setAlignmentY(LEFT_ALIGNMENT);

    }
}
