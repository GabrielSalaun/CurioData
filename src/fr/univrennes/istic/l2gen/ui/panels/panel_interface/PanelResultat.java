package src.fr.univrennes.istic.l2gen.ui.panels.panel_interface;

import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;

import org.apache.batik.transcoder.TranscoderException;
import org.apache.batik.transcoder.TranscoderInput;
import org.apache.batik.transcoder.TranscoderOutput;
import org.apache.batik.transcoder.image.ImageTranscoder;
import org.apache.batik.transcoder.image.TIFFTranscoder;

import com.formdev.flatlaf.extras.FlatSVGIcon;
import fr.univrennes.istic.l2gen.visustats.*;
import src.fr.univrennes.istic.l2gen.constants.Propriete;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurFatale;
import src.fr.univrennes.istic.l2gen.service.generation.GenerateurDiagramme;
import src.fr.univrennes.istic.l2gen.service.gestion.Musee;
import src.fr.univrennes.istic.l2gen.ui.components.Boutons;
import src.fr.univrennes.istic.l2gen.ui.components.Scrollpane;
import src.fr.univrennes.istic.l2gen.ui.windows.InterfaceUtilisateur;
import src.fr.univrennes.istic.l2gen.utilis.UIManagerConfigurateur;

/**
 * La classe {@code PanelResultat} représente un panneau d'affichage des
 * résultats qui présente des diagrammes et des informations détaillées sur les
 * musées en fonction des critères et des granularités sélectionnés par
 * l'utilisateur.
 * <p>
 * Cette classe hérite de {@code ScrollPane}, ce qui permet d'afficher
 * dynamiquement un contenu potentiellement long ou volumineux dans une zone
 * défilable, incluant des graphiques et des données de manière fluide. Les
 * résultats sont présentés sous forme de visuels (comme des diagrammes) et de
 * tableaux d'informations qui peuvent être personnalisés selon les besoins de
 * l'utilisateur.
 * </p>
 * <p>
 * Les principaux objectifs de ce panneau sont :
 * </p>
 * <ul>
 * <li>Afficher des diagrammes pour illustrer les statistiques relatives aux
 * musées.</li>
 * <li>Présenter des informations détaillées et organisées selon des critères
 * tels que l'année de création, la région, ou le type de musée, entre
 * autres.</li>
 * <li>Permettre à l'utilisateur de visualiser les résultats sous différentes
 * granularités et filtres.</li>
 * </ul>
 * <p>
 * Le panneau s'adapte en fonction des interactions de l'utilisateur, permettant
 * de personnaliser l'affichage des résultats, qu'il s'agisse de graphiques
 * interactifs ou de données tabulaires.
 * </p>
 * <p>
 * Exemple d'utilisation :
 * </p>
 * 
 * <pre>{@code
 * PanelResultat panel = new PanelResultat();
 * panel.addResults(data, "diagrams");
 * }</pre>
 *
 * @author CurioData
 * @version 1.0
 */
public class PanelResultat extends Scrollpane {

    /**
     * Liste des diagrammes à afficher dans le panneau de résultats.
     * <p>
     * Cette liste est initialisée dans la méthode {@code afficherPanelResultat()}.
     * </p>
     */
    public static Map<String, IDataVisualiseur> diags;

    /**
     * Diagramme des critères.
     */
    public static IDataVisualiseur diagCriteres;

    /**
     * Diagramme des domaines thématiques.
     */
    public static IDataVisualiseur diagDomaines;

    /**
     * Diagramme des âges des musées.
     */
    public static IDataVisualiseur diagAgesMusees;

    /**
     * Panneau interne pour afficher les diagrammes et les informations.
     */
    private JPanel panelFinal;

    /**
     * Fenêtre principale associée à ce panneau.
     */
    private JFrame mainFrame;

    /**
     * Méthode de tri actuelle.
     */
    private String methodeTri;

    /**
     * Panneau de carte d'identité pour afficher les détails d'un musée.
     */
    private static PanelCarteIdentite panelCarteIdentite;

    /**
     * Définit le JFrame parent pour ce panneau.
     *
     * @param frame Le JFrame parent.
     */
    public void setJFrame(JFrame frame) {
        this.mainFrame = frame; // Définit la fenêtre principale associée à ce panneau
    }

    /**
     * Constructeur du panneau de résultats.
     * <p>
     * Initialise le panneau de résultats avec une couleur de fond spécifiée et
     * configure les propriétés de base du panneau.
     * </p>
     *
     * @param backgroundColor La couleur de fond du panneau.
     */
    public PanelResultat(Color backgroundColor) {
        // Initialisation de la liste des diagrammes
        PanelResultat.diags = new TreeMap<>();
        // Définition de la méthode de tri par défaut
        this.methodeTri = "nom";

        // Configuration des propriétés du panneau
        setDoubleBuffered(true); // Active le double buffering pour améliorer le rendu
        setFocusable(true); // Permet au panneau de recevoir le focus

        // Création et configuration du panneau interne
        panelFinal = new JPanel();
        panelFinal.setBackground(backgroundColor); // Définit la couleur de fond du panneau interne

        // Ajout du panneau interne au panneau principal
        add(panelFinal);
        setViewportView(panelFinal); // Définit le panneau interne comme vue principale
        setAlignmentY(LEFT_ALIGNMENT); // Aligne le panneau à gauche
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
    public void affichageResultats() {
        // Chemins des fichiers de diagrammes
        String pathDomaine = Propriete.getCheminDossierDiagramme() + Propriete.getNomDiagrammeDomaineThematique();
        String pathCritere = Propriete.getCheminDossierDiagramme() + Propriete.getNomDiagrammeCritere();
        String pathCreation = Propriete.getCheminDossierDiagramme() + Propriete.getNomDiagrammeAnneeCreation();

        // Réinitialisation de la liste des diagrammes
        diags.clear();

        // Génération des diagrammes
        GenerateurDiagramme.genererDiagrammes();

        // Ajout des diagrammes à la liste
        diags.put(pathDomaine, diagDomaines);
        diags.put(pathCritere, diagCriteres);
        diags.put(pathCreation, diagAgesMusees);

        // Configuration du layout du panneau interne
        panelFinal.setLayout(new BoxLayout(panelFinal, BoxLayout.Y_AXIS)); // Disposition verticale des composants

        // Fermeture du panneau de carte d'identité s'il est ouvert
        if (panelCarteIdentite != null) {
            panelCarteIdentite.quitter(); // Ferme le panneau de carte d'identité
        }

        // Récupération des musées sélectionnés
        List<Musee> musees = new ArrayList<>();
        musees.addAll(PanelDescription.getDonnees().getMuseesSelectionnes()); // Ajoute les musées sélectionnés à la
                                                                              // liste

        // Création du label de texte pour les liens des musées
        JLabel texte = new JLabel("Liens des musées correspondants à la sélection :\n");
        texte.setFont(UIManagerConfigurateur.getTitreFont()); // Définit la police du texte

        // Suppression de tous les composants du panneau interne
        panelFinal.removeAll(); // Supprime tous les composants actuels du panneau interne

        // Création et ajout du titre du panneau
        JLabel titre = new JLabel("Résultat de la recherche :");
        titre.setFont(UIManagerConfigurateur.getTitreFont()); // Définit la police du titre
        panelFinal.add(titre); // Ajoute le titre au panneau
        panelFinal.add(new Placeholder()); // Ajoute un espace réservé

        double time = System.currentTimeMillis();

        while (System.currentTimeMillis() - time < 500) {
        }

        // Ajout des diagrammes au panneau
        for (Entry<String, IDataVisualiseur> entry : diags.entrySet()) {
            IDataVisualiseur diag = entry.getValue();
            String path = entry.getKey();

            JLabel image = new JLabel();

            if (diag != null) {
                // Calcul du facteur de redimensionnement
                double facteur = (800 / diag.largeur());
                int width = (int) diag.largeur();
                int height = (int) diag.hauteur();

                // Redimensionnement si nécessaire
                if (facteur < 1) {
                    width *= facteur;
                    height *= facteur;
                }

                try {
                    // Résolution du chemin du fichier de diagramme
                    String resolvedPath = null;
                    if (path.equals(
                            Propriete.getCheminDossierDiagramme() + Propriete.getNomDiagrammeDomaineThematique())) {
                        resolvedPath = pathDomaine;
                    } else if (path
                            .equals(Propriete.getCheminDossierDiagramme() + Propriete.getNomDiagrammeCritere())) {
                        resolvedPath = pathCritere;
                    } else if (path
                            .equals(Propriete.getCheminDossierDiagramme() + Propriete.getNomDiagrammeAnneeCreation())) {
                        resolvedPath = pathCreation;
                    }

                    // Création de l'image SVG si le chemin est résolu
                    if (resolvedPath != null) {
                        image = new ImagePanel(resolvedPath, width, height); // Crée une nouvelle image SVG
                    }
                } catch (Exception e) {
                    throw new ErreurFatale(
                            "Veuillez vérifier que le fichier " + path + " existe bien dans le dossier data/diagramme",
                            PanelResultat.class,
                            new Exception("Erreur lors de la création du diagramme"));
                }

                // Ajout de l'image au panneau
                panelFinal.add(image); // Ajoute l'image au panneau
                panelFinal.add(new Placeholder()); // Ajoute un espace réservé
            }
        }

        // Création des boutons de tri
        JButton sortButtonNom = new Boutons("Trier par Noms");
        JButton sortButtonRegion = new Boutons("Trier par Régions");
        JButton sortButtonDepartement = new Boutons("Trier par Départements");

        // Ajout des écouteurs d'action pour les boutons de tri
        sortButtonNom.addActionListener(e -> {
            methodeTri = "nom"; // Définit la méthode de tri par nom
            affichageResultats(); // Met à jour l'affichage des résultats
        });

        sortButtonRegion.addActionListener(e -> {
            methodeTri = "région"; // Définit la méthode de tri par région
            affichageResultats(); // Met à jour l'affichage des résultats
        });

        sortButtonDepartement.addActionListener(e -> {
            methodeTri = "département"; // Définit la méthode de tri par département
            affichageResultats(); // Met à jour l'affichage des résultats
        });

        // Ajout du label de texte et des boutons de tri au panneau
        panelFinal.add(texte); // Ajoute le label de texte au panneau
        panelFinal.add(sortButtonNom); // Ajoute le bouton de tri par nom au panneau
        panelFinal.add(sortButtonRegion); // Ajoute le bouton de tri par région au panneau
        panelFinal.add(sortButtonDepartement); // Ajoute le bouton de tri par département au panneau

        // Tri des musées en fonction de la méthode de tri sélectionnée
        switch (methodeTri) {
            case "nom" -> { // tri en fonction du nom
                musees.sort(new Comparator<Musee>() {
                    @Override
                    public int compare(Musee museum1, Musee museum2) {
                        // Tri par nom officiel des musées
                        return museum1.getNomOfficiel().compareTo(museum2.getNomOfficiel());
                    }
                });
            }
            case "région" -> { // tri en fonction de la région
                musees.sort(new Comparator<Musee>() {
                    @Override
                    public int compare(Musee museum1, Musee museum2) {
                        if (museum1.getRegion().compareTo(museum2.getRegion()) == 0) {
                            if (museum1.getDepartement().compareTo(museum2.getDepartement()) == 0) {
                                return museum1.getNomOfficiel().compareTo(museum2.getNomOfficiel()); // Tri par nom si
                                                                                                     // les régions et
                                                                                                     // départements
                                                                                                     // sont identiques
                            } else {
                                return museum1.getDepartement().compareTo(museum2.getDepartement()); // Tri par
                                                                                                     // département si
                                                                                                     // les régions sont
                                                                                                     // identiques
                            }
                        } else {
                            return museum1.getRegion().compareTo(museum2.getRegion()); // Tri par région
                        }
                    }
                });
            }
            case "département" -> { // tri en fonction du département
                musees.sort(new Comparator<Musee>() {
                    @Override
                    // Tri par département
                    public int compare(Musee museum1, Musee museum2) {
                        if (museum1.getDepartement().compareTo(museum2.getDepartement()) == 0) {
                            return museum1.getNomOfficiel().compareTo(museum2.getNomOfficiel()); // Tri par nom si les
                                                                                                 // départements sont
                                                                                                 // identiques
                        } else {
                            return museum1.getDepartement().compareTo(museum2.getDepartement()); // Tri par département
                        }
                    }
                });
            }
        }

        // Création des boutons pour afficher le panel de droite
        for (Musee m : musees) {
            TexteBouton bouton = new TexteBouton(m); // Crée un nouveau bouton de texte pour chaque musée
            panelFinal.add(bouton); // Ajoute le bouton au panneau
        }

        // Mise à jour de la vue du panneau
        setViewportView(panelFinal); // Met à jour la vue du panneau avec le panneau interne
    }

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
            try {
                BufferedImage img = convertFromSvg(filename, width, height);
                ImageIcon icon = new ImageIcon(img);
                setIcon(icon); // Définit l'icône du label
            } catch (Exception e) {
                throw new ErreurFatale(
                        "Veuillez vérifier que le fichier " + filename + " existe bien dans le dossier data/diagramme",
                        PanelResultat.class,
                        new Exception("Erreur lors de la création de l'icône SVG"));
            }
        }

        /**
         * An image transcoder which allows to retrieve an {@link BufferedImage}.
         */
        private static class BufferedImageTranscoder extends ImageTranscoder {

            private BufferedImage img = null;

            @Override
            public BufferedImage createImage(final int w, final int h) {
                BufferedImage bi = new BufferedImage(w, h,
                        BufferedImage.TYPE_INT_ARGB);
                return bi;
            }

            @Override
            public void writeImage(final BufferedImage image, final TranscoderOutput output) {
                this.img = image;
            }

            public BufferedImage getBufferedImage() {
                return this.img;
            }
        }

        /**
         * Renders an SVG image into a {@link BufferedImage}.
         *
         * @param filename filename
         * @param width    the width
         * @param height   the height
         * @return a buffered image
         * @throws TranscoderException
         */
        public static BufferedImage convertFromSvg(final String filename, final int width, final int height)
                throws TranscoderException {
            BufferedImageTranscoder imageTranscoder = new BufferedImageTranscoder();

            imageTranscoder.addTranscodingHint(TIFFTranscoder.KEY_WIDTH, (float) width);
            imageTranscoder.addTranscodingHint(TIFFTranscoder.KEY_HEIGHT, (float) height);

            TranscoderInput input = new TranscoderInput(filename);
            imageTranscoder.transcode(input, null);

            return imageTranscoder.getBufferedImage();
        }
    }

    /**
     * Classe interne {@code TexteBouton} qui hérite de {@code JLabel}.
     * <p>
     * Cette classe permet d'afficher un bouton de texte cliquable pour chaque
     * musée.
     * </p>
     */
    private class TexteBouton extends JLabel {
        /**
         * Constructeur de la classe {@code TexteBouton}.
         *
         * @param musee Le musée associé à ce bouton.
         */
        public TexteBouton(Musee musee) {
            // Définition du texte du bouton
            setText(musee.getNomOfficiel() + " | " + musee.getRegion() + " ; " + musee.getDepartement()); // Définit le
                                                                                                          // texte du
                                                                                                          // bouton

            // Ajout d'un écouteur de clic pour afficher les détails du musée
            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    if (panelCarteIdentite != null) {
                        panelCarteIdentite.quitter(); // Ferme le panneau de carte d'identité s'il est ouvert
                        if (musee.getNomOfficiel().equals(panelCarteIdentite.getNom())) {
                            panelCarteIdentite = null; // Réinitialise le panneau de carte d'identité
                            return;
                        }
                    }

                    // Création de la liste des informations du musée
                    List<String> resultatListe = new ArrayList<>();
                    resultatListe.add(musee.getNomOfficiel());
                    resultatListe.add(musee.getRegion());
                    resultatListe.add(musee.getDepartement());
                    resultatListe.add(musee.getDomainesThematiques().toString());
                    resultatListe.add(musee.getVille());
                    resultatListe.add(musee.getAdresse());
                    resultatListe.add(musee.getAnneeDeCreation());
                    resultatListe.add(musee.getCategorie());
                    resultatListe.add(musee.getHistoire());
                    resultatListe.add(musee.getThemes().toString());
                    resultatListe.add((musee.isProtected() == true ? "OUI" : "NON"));
                    resultatListe.add(musee.getUrl());
                    resultatListe.add(musee.getCoordonnees());
                    InterfaceUtilisateur.quitterFenetreDroit();
                    panelCarteIdentite = new PanelCarteIdentite(mainFrame, resultatListe); // Crée un nouveau panneau de
                                                                                           // carte d'identité avec les
                                                                                           // informations du musée
                }
            });
        }
    }

    /**
     * Classe interne {@code Placeholder} qui hérite de {@code JLabel}.
     * <p>
     * Cette classe permet d'afficher un espace réservé avec un texte par défaut.
     * </p>
     */
    private class Placeholder extends JLabel {
        /**
         * Constructeur de la classe {@code Placeholder}.
         */
        public Placeholder() {
            // Définition du texte et des propriétés du placeholder
            setText("PlaceHolder"); // Définit le texte du placeholder
            setFont(UIManagerConfigurateur.getTitreFont()); // Définit la police du texte
            setForeground(UIManagerConfigurateur.getCouleurBackground1()); // Définit la couleur du texte
        }
    }

    /**
     * Vérifie si le panneau de carte d'identité est actif.
     *
     * @return {@code true} si le panneau de carte d'identité est actif,
     *         {@code false} sinon.
     */
    public static boolean panelDroitActif() {
        return panelCarteIdentite != null;
    }

    /**
     * Ferme le panneau de carte d'identité s'il est actif.
     * <p>
     * Cette méthode est appelée lorsque l'utilisateur souhaite quitter le panneau
     * de
     * carte d'identité.
     * </p>
     */
    public static void quitter() {
        if (panelDroitActif()) {
            panelCarteIdentite.quitter();
            panelCarteIdentite = null;
        }
    }
}
