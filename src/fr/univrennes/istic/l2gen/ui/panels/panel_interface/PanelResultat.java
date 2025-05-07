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
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.event.MouseEvent;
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
 * La classe {@code PanelResultat}.
 * <p>
 * Cette classe représente un panneau de résultats qui affiche des diagrammes et
 * des informations sur les musées en fonction des critères et granularités sélectionnés.
 * Elle hérite de {@code Scrollpane}.
 * </p>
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
    private JFrame frame;

    /**
     * Méthode de tri actuelle.
     */
    private String sortingMethod;

    /**
     * Panneau de carte d'identité pour afficher les détails d'un musée.
     */
    private static PanelCarteIdentite panelCI;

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
        this.sortingMethod = "nom";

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
        if (panelCI != null) {
            panelCI.quitter(); // Ferme le panneau de carte d'identité
        }

        // Récupération des musées sélectionnés
        List<Musee> musees = new ArrayList<>();
        musees.addAll(PanelDescription.getDonnees().getMuseesSelectionnes()); // Ajoute les musées sélectionnés à la liste

        // Création du label de texte pour les liens des musées
        JLabel texte = new JLabel("Liens des musées correspondants à la sélection :\n");
        texte.setFont(UIManagerConfigurateur.getTitreFont()); // Définit la police du texte

        // Suppression de tous les composants du panneau interne
        panelFinal.removeAll(); // Supprime tous les composants actuels du panneau interne

        // Attente de 500 ms (à revoir)
        double time = System.currentTimeMillis();
        while (System.currentTimeMillis() - time < 500) {
            // TODO : à revoir
        }

        // Création et ajout du titre du panneau
        JLabel titre = new JLabel("Résultat de la recherche :");
        titre.setFont(UIManagerConfigurateur.getTitreFont()); // Définit la police du titre
        panelFinal.add(titre); // Ajoute le titre au panneau
        panelFinal.add(new Placeholder()); // Ajoute un espace réservé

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
                    if (path.equals(Propriete.getCheminDossierDiagramme() + Propriete.getNomDiagrammeDomaineThematique())) {
                        resolvedPath = pathDomaine;
                    } else if (path.equals(Propriete.getCheminDossierDiagramme() + Propriete.getNomDiagrammeCritere())) {
                        resolvedPath = pathCritere;
                    } else if (path.equals(Propriete.getCheminDossierDiagramme() + Propriete.getNomDiagrammeAnneeCreation())) {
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
        JButton sortButton1 = new Boutons("Trier par Noms");
        JButton sortButton2 = new Boutons("Trier par Régions");
        JButton sortButton3 = new Boutons("Trier par Départements");

        // Ajout des écouteurs d'action pour les boutons de tri
        sortButton1.addActionListener(e -> {
            sortingMethod = "nom"; // Définit la méthode de tri par nom
            affichageResultats(); // Met à jour l'affichage des résultats
        });

        sortButton2.addActionListener(e -> {
            sortingMethod = "région"; // Définit la méthode de tri par région
            affichageResultats(); // Met à jour l'affichage des résultats
        });

        sortButton3.addActionListener(e -> {
            sortingMethod = "département"; // Définit la méthode de tri par département
            affichageResultats(); // Met à jour l'affichage des résultats
        });

        // Ajout du label de texte et des boutons de tri au panneau
        panelFinal.add(texte); // Ajoute le label de texte au panneau
        panelFinal.add(sortButton1); // Ajoute le bouton de tri par nom au panneau
        panelFinal.add(sortButton2); // Ajoute le bouton de tri par région au panneau
        panelFinal.add(sortButton3); // Ajoute le bouton de tri par département au panneau

        // Tri des musées en fonction de la méthode de tri sélectionnée
        switch (sortingMethod) {
            case "nom" -> {
                musees.sort(new Comparator<Musee>() {
                    @Override
                    public int compare(Musee o1, Musee o2) {
                        return o1.getNomOfficiel().compareTo(o2.getNomOfficiel()); // Tri par nom
                    }
                });
            }
            case "région" -> {
                musees.sort(new Comparator<Musee>() {
                    @Override
                    public int compare(Musee o1, Musee o2) {
                        if (o1.getRegion().compareTo(o2.getRegion()) == 0) {
                            if (o1.getDepartement().compareTo(o2.getDepartement()) == 0) {
                                return o1.getNomOfficiel().compareTo(o2.getNomOfficiel()); // Tri par nom si les régions et départements sont identiques
                            } else {
                                return o1.getDepartement().compareTo(o2.getDepartement()); // Tri par département si les régions sont identiques
                            }
                        } else {
                            return o1.getRegion().compareTo(o2.getRegion()); // Tri par région
                        }
                    }
                });
            }
            case "département" -> {
                musees.sort(new Comparator<Musee>() {
                    @Override
                    public int compare(Musee o1, Musee o2) {
                        if (o1.getDepartement().compareTo(o2.getDepartement()) == 0) {
                            return o1.getNomOfficiel().compareTo(o2.getNomOfficiel()); // Tri par nom si les départements sont identiques
                        } else {
                            return o1.getDepartement().compareTo(o2.getDepartement()); // Tri par département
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
     * Définit le JFrame parent pour ce panneau.
     *
     * @param f Le JFrame parent.
     */
    public void setJFrame(JFrame f) {
        frame = f; // Définit la fenêtre principale associée à ce panneau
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
                // Création de l'icône SVG
                FlatSVGIcon img = new FlatSVGIcon(filename, width, height); // Crée une nouvelle icône SVG
                setIcon(img); // Définit l'icône du label
            } catch (Exception e) {
                throw new ErreurFatale(
                        "Veuillez vérifier que le fichier " + filename + " existe bien dans le dossier data/diagramme",
                        PanelResultat.class,
                        new Exception("Erreur lors de la création de l'icône SVG"));
            }
        }
    }

    /**
     * Classe interne {@code TexteBouton} qui hérite de {@code JLabel}.
     * <p>
     * Cette classe permet d'afficher un bouton de texte cliquable pour chaque musée.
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
            setText(musee.getNomOfficiel() + " | " + musee.getRegion() + " ; " + musee.getDepartement()); // Définit le texte du bouton

            // Ajout d'un écouteur de clic pour afficher les détails du musée
            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    if (panelCI != null) {
                        panelCI.quitter(); // Ferme le panneau de carte d'identité s'il est ouvert
                        if (musee.getNomOfficiel().equals(panelCI.getNom())) {
                            panelCI = null; // Réinitialise le panneau de carte d'identité
                            return;
                        }
                    }

                    // Création de la liste des informations du musée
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
                    InterfaceUtilisateur.quitterFenetreDroit();
                    panelCI = new PanelCarteIdentite(frame, l); // Crée un nouveau panneau de carte d'identité avec les informations du musée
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

    public static boolean panelDroitActif(){
        return panelCI != null;
    }

    public static void quitter(){
        if(panelDroitActif()){
            panelCI.quitter();
            panelCI = null;
        }
    }
}
