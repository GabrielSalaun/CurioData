package ressource;

import java.awt.Color;
import java.awt.GridLayout;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import com.formdev.flatlaf.extras.FlatSVGIcon;

import fr.univrennes.istic.l2gen.visustats.*;

/*
    — Nombre de musées de chaque domaine thematique selon la granularité choisie.
    — Nombre de musées par d´epartements/régions choisis répondant aux critères sélectionnés.
    — Statistique d’âge des musées sélectionnés (champs annee creation).
    — Liste des musées (avec leur URL) répondant aux critères sélectionnés.
 */

public class PanelResultat extends JScrollPane {
    private Map<String, Map<String, Integer>> museesParThematiques;
    private String[] granulites;
    private List<String> musees;
    private String[] criteres;
    private final DiagType typeDiagramme;

    public class ImagePanel extends JLabel {

        public ImagePanel(String filename, int width, int height) {
            FlatSVGIcon img = new FlatSVGIcon(filename, width, height);
            img = img.derive((float) 0.15);
            setIcon(img);
        }
    }

    public PanelResultat(Color backgroundColor, DiagType typeDiagramme, String[] regions, String[] departements,
            String... criteres) {
        this.criteres = criteres;
        this.typeDiagramme = typeDiagramme;
        this.museesParThematiques = new HashMap<>();
        this.musees = new ArrayList<>();
        this.granulites = new String[regions.length + departements.length];
        for (int i = 0; i < regions.length + departements.length; i++) {
            if (i < regions.length) {
                granulites[i] = regions[i];
            } else {
                granulites[i] = departements[i - regions.length];
            }
        }

        setDoubleBuffered(true);
        setFocusable(true);
        setVisible(true);
        setBackground(backgroundColor);

        IDataVisualiseur diag = creationDiagrammeDomainesThematiques("data/musees.csv");
        sauvegarderSVG("DiagrammeDomainesThematiques.svg", diag.agencer().enSVG());

        JPanel diags = new JPanel(new GridLayout(2, 0, 0, 0));
        diags.setBackground(backgroundColor);

        JTextArea texte = new JTextArea("Liens des musées correspondants à la selection :\n");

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

    private IDataVisualiseur creationDiagrammeDomainesThematiques(String file) {
        try (Scanner reader = new Scanner(new File(file))) {
            reader.nextLine();
            String title = "Nombres de musée pour chaque domaine thématique par granulitées";

            while (reader.hasNextLine()) { // tant qu'il y a une ligne à lire
                String line = reader.nextLine();
                String[] values = line.split(";");

                for (String granulite : granulites) {
                    if (values[1].contains(granulite) || values[2].contains(granulite)) {
                        String[] themes = values[0].split(",");

                        musees.add(values[4]);

                        for (String theme : themes) {
                            if (museesParThematiques.get(theme) == null) {
                                Map<String, Integer> map = new HashMap<>();
                                map.put(granulite, 1);
                                museesParThematiques.put(theme, map);
                            } else {
                                if (museesParThematiques.get(theme).get(granulite) == null) {
                                    museesParThematiques.get(theme).put(granulite, 1);
                                } else {
                                    museesParThematiques.get(theme).put(granulite,
                                            museesParThematiques.get(theme).get(granulite) + 1);
                                }
                            }
                        }
                    }
                }
            }

            switch (typeDiagramme) { // création du diagramme en fonction du type
                case DIAGCAMEMBERTS -> {
                    DiagCamemberts diag = new DiagCamemberts(title);
                    diag.legender(granulites);
                    addDonnees(diag);
                    diag.colorier(genererCouleurs(granulites.length));
                    return diag;
                }
                case DIAGBARRES -> {
                    DiagBarres diag = new DiagBarres(title);
                    diag.legender(granulites);
                    addDonnees(diag);
                    diag.colorier(genererCouleurs(granulites.length));
                    return diag;
                }
                case DIAGCOLONNES -> {
                    DiagColonnes diag = new DiagColonnes(title);
                    diag.legender(granulites);
                    addDonnees(diag);
                    diag.colorier(genererCouleurs(granulites.length));
                    return diag;
                }
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Génère un tableau de couleurs pour les diagrammes.
     * 
     * @param size taille du tableau en {@code int}
     * @return tableau de couleurs en {@code String[]}
     */
    private static String[] genererCouleurs(int size) {
        String[] couleurs = new String[size];
        for (int i = 0; i < size; i++) {
            switch (i % 8) { // génération des couleurs
                case 0 -> couleurs[i] = "red";
                case 1 -> couleurs[i] = "orange";
                case 2 -> couleurs[i] = "yellow";
                case 3 -> couleurs[i] = "lime";
                case 4 -> couleurs[i] = "green";
                case 5 -> couleurs[i] = "cyan";
                case 6 -> couleurs[i] = "blue";
                case 7 -> couleurs[i] = "magenta";
            }
        }
        return couleurs;
    }

    /**
     * Ajoute les données au diagramme.
     * 
     * @param diag diagramme en {@code IDataVisualiseur}
     */
    private void addDonnees(IDataVisualiseur diag) {
        for (Entry<String, Map<String, Integer>> theme : museesParThematiques.entrySet()) {
            double[] donnees = new double[granulites.length];
            int i = 0;
            for (Integer val : theme.getValue().values()) {
                donnees[i] = val.intValue();
                i++;
            }

            diag.ajouterDonnees(theme.getKey(), donnees);
        }
    }

    /**
     * Sauvegarde le contenu SVG dans un fichier pour l'affichage.
     * 
     * @param nomFichier nom du fichier de sauvegarde en {@code String}
     * @param contenu    forme géométrique en {@code SVG}
     * @param chemin     chemin du fichier en {@code String}
     */
    private void sauvegarderSVG(String nomFichier, String contenu) {
        File repertoire = new File("temporaire"); // définit le répertoire de sauvegarde
        if (!repertoire.exists()) { // vérifie si le répertoire existe
            repertoire.mkdir(); // crée le répertoire s'il n'existe pas
        }

        try (FileWriter ecriture = new FileWriter(repertoire + "/" + nomFichier)) {
            ecriture.write("<svg xmlns=\"http://www.w3.org/2000/svg\">\n");
            ecriture.write(contenu.replaceFirst("<g>",
                    "<g transform=\"matrix(0.20177865,0,0,0.20608515,14.038874,3.0691519)\">"));
            ecriture.write("\n</svg>");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
