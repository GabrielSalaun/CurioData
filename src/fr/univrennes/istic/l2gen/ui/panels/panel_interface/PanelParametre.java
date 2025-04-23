package src.fr.univrennes.istic.l2gen.ui.panels.panel_interface;

import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import java.awt.Dimension;
import java.awt.GridLayout;
import javax.swing.JPanel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import src.fr.univrennes.istic.l2gen.constants.Propriete;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurCritique;
import src.fr.univrennes.istic.l2gen.service.generation.GenerateurRapport;

/**
 * La classe {@code PanelParametre} représente un panneau d'interface utilisateur
 * permettant de configurer et générer un rapport personnalisé.
 * <p>
 * Ce panneau inclut des options pour sélectionner les statistiques à afficher
 * dans le rapport, telles que l'âge des musées, le nombre de musées par domaine,
 * région, département, ainsi que des graphiques et une liste détaillée des musées.
 * </p>
 *
 * @author CurioData
 */
public class PanelParametre extends JPanel {

    /**
     * Bouton permettant de générer le rapport avec les options sélectionnées.
     */
    private JButton rapport;

    /**
     * Label indiquant la section des statistiques à afficher dans le rapport.
     */
    private JLabel statistiques;

    /**
     * Constructeur de la classe {@code PanelParametre}.
     * <p>
     * Initialise le panneau avec une grille de 6 lignes et 2 colonnes,
     * et appelle la méthode {@code contenuPanel()} pour ajouter les composants.
     * </p>
     */
    public PanelParametre() {
        // Paramètres d'affichage du panneau avec une grille de 5 lignes et 2 colonnes
        setLayout(new GridLayout(5, 2, 0, 5));
        setPreferredSize(new Dimension(360, 360)); // Taille du panneau
        contenuPanel();
        setVisible(true);
    }

    public static void main(String[] args) {
        new PanelParametre();
    }

    /**
     * Méthode permettant d'ajouter les composants au panneau.
     * <p>
     * Ajoute des labels et des cases à cocher pour chaque option de statistiques,
     * ainsi qu'un bouton pour générer le rapport.
     * </p>
     */
    public void contenuPanel() {
        // Ajout du panneau des statistiques
        statistiques = new JLabel("  Statistiques :");
        add(statistiques);

        // Initialisation du panneau de recherche de l'âge des musées
        JLabel ageMusee = new JLabel("  Âge des musées :");
        add(ageMusee);
        JCheckBox ageMuseeCheckBox = new JCheckBox();
        add(ageMuseeCheckBox);

        // Initialisation du panneau de Nombre de musées par domaine
        JLabel nbMuseeDomaine = new JLabel("  Nombre de musées par domaine :");
        add(nbMuseeDomaine);
        JCheckBox nbMuseeDomaineCheckBox = new JCheckBox();
        add(nbMuseeDomaineCheckBox);

        // Initialisation du panneau de Nombre de musées par région
        JLabel nbMuseeRegion = new JLabel("  Nombre de musées par région :");
        add(nbMuseeRegion);
        JCheckBox nbMuseeRegionCheckBox = new JCheckBox();
        add(nbMuseeRegionCheckBox);

        // Initialisation du panneau de Nombre de musées par département
        JLabel nbMuseeDepartement = new JLabel("  Nombre de musées par département :");
        add(nbMuseeDepartement);
        JCheckBox nbMuseeDepartementCheckBox = new JCheckBox();
        add(nbMuseeDepartementCheckBox);

        // Initialisation du panneau des Graphes
        JLabel graphiques = new JLabel("  Graphique :");
        add(graphiques);
        JCheckBox graphiquesCheckBox = new JCheckBox();
        add(graphiquesCheckBox);

        // Initialisation du panneau de Liste Musées Détaillé
        JLabel listeMusee = new JLabel("  Liste détaillées (Nom, URL) :");
        add(listeMusee);
        JCheckBox listeMuseeCheckBox = new JCheckBox();
        add(listeMuseeCheckBox);

        // Initialisation du bouton pour générer le rapport
        rapport = new JButton("  Générer le rapport");
        add(rapport);

        // rapport.addActionListener(new ActionListener() {
        //     @Override
        //     public void actionPerformed(ActionEvent e) {
        //         GenerateurRapport generateur = new GenerateurRapport();
        //         String rapportHTML = generateur.genererRapportHTML("Rapport",
        //                 "Rapport de l'application CurioData, d'après vos critères.");
        //         donnees.museesCorrespondants();
        //         panelDroit.afficherPanelResultat();
        //         generateur.enregistrerRapport(rapportHTML);

        //         File htmlFile = new File(Propriete.getCheminFichierRapportHtml());
        //         try {
        //             Desktop.getDesktop().browse(htmlFile.toURI());

        //         } catch (IOException e1) {
        //             throw new ErreurCritique("Une erreur est survenue lors de l'ouverture du fichier HTML",
        //                     PanelFinition.class, e1);
        //         }
        //     }
        // });
    }
}
