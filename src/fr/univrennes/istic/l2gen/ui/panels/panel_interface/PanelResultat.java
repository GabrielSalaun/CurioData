package src.fr.univrennes.istic.l2gen.ui.panels.panel_interface;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import java.awt.event.MouseEvent;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import fr.univrennes.istic.l2gen.visustats.*;
import src.fr.univrennes.istic.l2gen.constants.Propriete;
import src.fr.univrennes.istic.l2gen.service.generation.GenerateurDiagramme;
import src.fr.univrennes.istic.l2gen.service.gestion.Musee;
import src.fr.univrennes.istic.l2gen.ui.components.Boutons;
import src.fr.univrennes.istic.l2gen.ui.components.Scrollpane;
import src.fr.univrennes.istic.l2gen.utilis.UIManagerConfigurateur;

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
    public static Map<String, IDataVisualiseur> diags;

    public static IDataVisualiseur diagCriteres;
    public static IDataVisualiseur diagDomaines;
    public static IDataVisualiseur diagAgesMusees;

    /**
     * Panneau interne pour afficher les diagrammes et les informations.
     */
    private JPanel panelFinal;

    private JFrame frame;

    private String sortingMethod;

    private PanelCarteIdentite panelCI;

    /**
     * Classe interne {@code ImagePanel} qui hérite de {@code JLabel}.
     * <p>
     * Cette classe permet d'afficher une image SVG avec des dimensions spécifiques.
     * </p>
     */
    private class ImagePanel extends JLabel {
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
            setText(musee.getNomOfficiel() + " | " + musee.getRegion() + " ; " + musee.getDepartement());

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

    private class Placeholder extends JLabel {
        public Placeholder() {
            setText("PlaceHolder");
            setFont(UIManagerConfigurateur.getTitreFont());
            setForeground(UIManagerConfigurateur.getCouleurBackground1());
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
        PanelResultat.diags = new TreeMap<>();
        this.sortingMethod = "nom";

        setDoubleBuffered(true);
        setFocusable(true);

        panelFinal = new JPanel();
        panelFinal.setBackground(backgroundColor);
        // panelFinal.setBorder(BorderFactory.createLineBorder(java.awt.Color.BLACK,
        // 3));

        add(panelFinal);

        setViewportView(panelFinal);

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

        GenerateurDiagramme.genererDiagrammes();

        diags.put(Propriete.getCheminDossierDiagramme() + Propriete.getNomDiagrammeDomaineThematique(), diagDomaines);
        diags.put(Propriete.getCheminDossierDiagramme() + Propriete.getNomDiagrammeCritere(), diagCriteres);
        diags.put(Propriete.getCheminDossierDiagramme() + Propriete.getNomDiagrammeAnneeCreation(), diagAgesMusees);

        panelFinal.setLayout(new BoxLayout(panelFinal, BoxLayout.Y_AXIS));

        if (panelCI != null) {
            panelCI.quitter();
        }

        List<Musee> musees = new ArrayList<>();
        musees.addAll(PanelDescription.getDonnees().getMuseesSelectionnes());

        JLabel texte = new JLabel("Liens des musées correspondants à la sélection :\n");
        texte.setFont(UIManagerConfigurateur.getTitreFont());

        panelFinal.removeAll();

        double time = System.currentTimeMillis();

        while (System.currentTimeMillis() - time < 500) {
        }

        JLabel titre = new JLabel("Résultat de la recherche :");
        titre.setFont(UIManagerConfigurateur.getTitreFont());

        panelFinal.add(titre);
        panelFinal.add(new Placeholder());

        for (Entry<String, IDataVisualiseur> entry : diags.entrySet()) {

            IDataVisualiseur diag = entry.getValue();
            String path = entry.getKey();

            JLabel image = new JLabel();

            double facteur = (800 / diag.largeur());

            int width = (int) diag.largeur();
            int height = (int) diag.hauteur();

            if (facteur < 1) {
                width *= facteur;
                height *= facteur;
            }

            String pathDomaine = Propriete.getCheminDossierDiagramme() + Propriete.getNomDiagrammeDomaineThematique();
            String pathCritere = Propriete.getCheminDossierDiagramme() + Propriete.getNomDiagrammeCritere();
            String pathCreation = Propriete.getCheminDossierDiagramme() + Propriete.getNomDiagrammeAnneeCreation();

            switch (path) {
                case "data/diagramme/domaine_thematique.svg" -> {
                    image = new ImagePanel(pathDomaine,
                            width,
                            height);
                }
                case "data/diagramme/critere.svg" -> {
                    image = new ImagePanel(pathCritere,
                            width, height);
                }
                case "data/diagramme/annee_creation.svg" -> {
                    image = new ImagePanel(pathCreation,
                            width, height);
                }

            }

            panelFinal.add(image);
            panelFinal.add(new Placeholder());
        }

        JButton sortButton1 = new Boutons("Trier par Noms");
        JButton sortButton2 = new Boutons("Trier par Régions");
        JButton sortButton3 = new Boutons("Trier par Départements");

        sortButton1.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                sortingMethod = "nom";
                afficherPanelResultat();
            }

        });

        sortButton2.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                sortingMethod = "région";
                afficherPanelResultat();
            }

        });

        sortButton3.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                sortingMethod = "département";
                afficherPanelResultat();
            }

        });

        panelFinal.add(texte);

        panelFinal.add(sortButton1);
        panelFinal.add(sortButton2);
        panelFinal.add(sortButton3);

        switch (sortingMethod) {
            case "nom" -> {
                musees.sort(new Comparator<Musee>() {
                    @Override
                    public int compare(Musee o1, Musee o2) {
                        return o1.getNomOfficiel().compareTo(o2.getNomOfficiel());
                    }
                });
            }
            case "région" -> {
                musees.sort(new Comparator<Musee>() {
                    @Override
                    public int compare(Musee o1, Musee o2) {
                        if (o1.getRegion().compareTo(o2.getRegion()) == 0) {
                            if (o1.getDepartement().compareTo(o2.getDepartement()) == 0) {
                                return o1.getNomOfficiel().compareTo(o2.getNomOfficiel());
                            } else {
                                return o1.getDepartement().compareTo(o2.getDepartement());
                            }
                        } else {
                            return o1.getRegion().compareTo(o2.getRegion());
                        }
                    }
                });
            }
            case "département" -> {
                musees.sort(new Comparator<Musee>() {
                    @Override
                    public int compare(Musee o1, Musee o2) {
                        if (o1.getDepartement().compareTo(o2.getDepartement()) == 0) {
                            return o1.getNomOfficiel().compareTo(o2.getNomOfficiel());
                        } else {
                            return o1.getDepartement().compareTo(o2.getDepartement());
                        }
                    }
                });
            }
        }

        // Crer les boutons pour afficher le panel de droite.
        for (Musee m : musees) {
            TexteBouton bouton = new TexteBouton(m);
            panelFinal.add(bouton);
        }

        setViewportView(panelFinal);
    }

    public void setJFrame(JFrame f) {
        frame = f;
    }
}