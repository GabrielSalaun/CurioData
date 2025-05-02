package src.fr.univrennes.istic.l2gen.ui.panels.panel_interface;

import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Toolkit;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.WindowConstants;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurFatale;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurFonctionnelle;
import src.fr.univrennes.istic.l2gen.service.gestion.Musee;
import src.fr.univrennes.istic.l2gen.service.gestion.Traitements;
import src.fr.univrennes.istic.l2gen.ui.components.Boutons;
import src.fr.univrennes.istic.l2gen.utilis.UIManagerConfigurateur;

/**
 * La classe {@code PanelFinition}.
 * <p>
 * Cette classe représente un panneau de finition qui contient des boutons
 * pour rafraîchir les résultats et générer un rapport. Elle hérite de
 * {@code JPanel}.
 * </p>
 *
 * @author Groupe A
 */
public class PanelFinition extends JPanel {

    /**
     * Bouton pour rafraîchir les diagrammes affichés dans PanelResultat.
     */
    private JButton visualiser;

    /**
     * Bouton pour générer un rapport.
     */
    private JButton rapport;

    /**
     * Instance de la classe {@code Traitements} pour gérer les données.
     */
    private Traitements donnees;

    /**
     * Panneau de résultats associé.
     */
    private PanelResultat panelDroit;

    /**
     * Constructeur du panneau de finition.
     * <p>
     * Initialise les listes de granulités et de critères, configure le panneau,
     * crée un bouton "Rafraîchir" pour actualiser l'affichage du panneau de
     * résultats, et ajoute un label "Rapport" pour identifier le panneau.
     * </p>
     *
     * @param panelDroit Le panneau de résultats ({@code PanelResultat}) à
     *                   actualiser.
     */
    public PanelFinition(PanelResultat panelDroit) {
        this.panelDroit = panelDroit;

        // Mise en forme du panneau avec une grille de 3 lignes et 1 colonne
        setLayout(new GridLayout(3, 1));
        // Définition de la taille du panneau
        setPreferredSize(new Dimension(360, 100));

        // Création d'un bouton "Rafraîchir" pour actualiser l'affichage de
        // PanelResultat
        visualiser = new Boutons("Visualiser les résultats");
        rapport = new Boutons("Générer le rapport");

        // Création d'un label "Rapport" pour identifier le panneau
        JLabel titre = new JLabel("Finition :", SwingConstants.CENTER);

        // Définition de la Font du label
        titre.setFont(UIManagerConfigurateur.getTitreFont());

        // Ajout du label et des boutons au panneau
        add(titre);
        add(visualiser);
        add(rapport);
        actionListenerPanelFinition();
    }

    /**
     * Ajoute des contrôleurs d'action aux boutons du panneau.
     * <p>
     * Le bouton "Visualiser les résultats" rafraîchit les résultats affichés dans
     * le panneau de résultats. Le bouton "Générer le rapport" ouvre une nouvelle
     * fenêtre pour générer un rapport si des musées sont sélectionnés.
     * </p>
     */
    public void actionListenerPanelFinition() {
        // Détection d'un clic sur le bouton "Visualiser les résultats"
        visualiser.addActionListener(e -> {
            // Lorsque le bouton est cliqué, on appelle l'affichage des résultats dans
            // PanelResultat
            donnees.museesCorrespondants();
            panelDroit.afficherPanelResultat();
        });

        // Détection d'un clic sur le bouton "Générer le rapport"
        rapport.addActionListener(e -> {
            List<Musee> museesSelectionnees = donnees.getMuseesSelectionnes();
            if (museesSelectionnees.isEmpty()) {
                // Si la liste est vide, on affiche un message d'erreur
                throw new ErreurFonctionnelle(
                        "Aucun musée ne correspond aux critères de sélection. Veuillez modifier les critères de recherche.",
                        PanelFinition.class);
            } else {
                JFrame frame = new JFrame(UIManagerConfigurateur.getApplicationNom());
                frame.add(new PanelParametre(donnees, panelDroit, frame));
                frame.setVisible(true);

                frame.setLayout(new GridLayout());
                frame.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
                frame.setSize(400, 600);
                frame.setLocationRelativeTo(null);

                // Chargement de l’icône
                Image icone = Toolkit.getDefaultToolkit().getImage(UIManagerConfigurateur.getCheminIcone());
                if (icone == null) {
                    throw new ErreurFatale(
                            "Veuillez vérifier que le chemin de l'icône est correct.",
                            PanelFinition.class,
                            new NullPointerException("L'icône est nulle."));
                }
                frame.setIconImage(icone); // Définir l'icône de la fenêtre
                frame.setResizable(false); // Bloquer le plein écran
                frame.setVisible(true);
            }
        });
    }

    /**
     * Définit les données à utiliser pour le traitement.
     * <p>
     * Permet de définir une instance de la classe {@code Traitements} pour gérer
     * les données.
     * </p>
     *
     * @param donnee Une instance de la classe {@code Traitements}.
     */
    public void setDonnees(Traitements donnee) {
        donnees = donnee;
    }
}
