package src.fr.univrennes.istic.l2gen.ui.panels.panel_interface;

import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import com.github.weisj.jsvg.nodes.Image;

import src.fr.univrennes.istic.l2gen.constants.Propriete;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurCritique;
import src.fr.univrennes.istic.l2gen.service.generation.GenerateurRapport;
import src.fr.univrennes.istic.l2gen.service.gestion.Traitements;
import src.fr.univrennes.istic.l2gen.ui.components.Boutons;
import src.fr.univrennes.istic.l2gen.utilis.UIManagerConfigurateur;

/**
 * La classe {@code PanelFinition}.
 * <p>
 * Cette classe représente un panneau de finition qui contient des boutons
 * pour rafraîchir les résultats et générer un rapport. Elle hérite de
 * {@code JPanel}.
 *
 * @author Groupe A
 */
public class PanelFinition extends JPanel {

    /**
     * Bouton pour rafraîchir les diagrammes affichés dans PanelResultat.
     */
    private JButton rafraichir;

    private JButton rapport;

    private Traitements donnees;

    private PanelResultat panelDroit;

    /**
     * Constructeur du panneau de rapport.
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

        // Mise en forme du panneau avec une grille de 2 lignes et 2 colonnes
        setLayout(new GridLayout(3, 1));
        // Définition de la taille du panneau
        setPreferredSize(new Dimension(360, 100));
        // Couleur de l'arrière-plan du panneau

        // Création d'un bouton "Rafraîchir" pour actualiser l'affichage de
        // PanelResultat
        rafraichir = new Boutons("Rafraichir");
        rapport = new Boutons("Générer le rapport");

        // Création d'un label "Rapport" pour identifier le panneau
        JLabel titre = new JLabel("Finition :", JLabel.CENTER);

        // Coloration du label en blanc
        titre.setFont(UIManagerConfigurateur.getTitreFont());

        // Ajout du label et du bouton au panneau
        add(titre);
        add(rafraichir);
        add(rapport);

        actionListenerPanelFinition();
    }

    public void actionListenerPanelFinition() {
        // Détection d'un clic sur le bouton
        rafraichir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Lorsque le bouton est cliqué, on appelle l'affichage des résultats dans
                // PanelResultat
                donnees.museesCorrespondants();
                panelDroit.afficherPanelResultat();
            }
        });

        rapport.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFrame frame = new JFrame();
                frame.add(new PanelParametre());
                frame.setVisible(true);

                frame.setLayout(new GridLayout());
                frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                frame.setSize(400, 600);
                frame.setLocationRelativeTo(null);
                frame.setResizable(false);
                frame.setVisible(true);
            }
        });
    }

    public void setDonnees(Traitements donnee) {
        donnees = donnee;
    }
}