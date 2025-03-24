package src.fr.univrennes.istic.l2gen.ressource;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;

/**
 * La classe {@code PanelRapport}.
 * <p>
 * Cette classe représente un panneau de rapport qui permet de rafraîchir les diagrammes affichés
 * dans le panneau de résultats ({@code PanelResultat}). Elle gère également les granulités et
 * critères de sélection choisis par l'utilisateur.
 * </p>
 *
 * @author Groupe A
 */
public class PanelRapport extends JPanel {
    private JButton refresh; // Bouton pour rafraîchir les diagrammes affichés dans PanelResultat.
    private static List<String> granulites; // Liste des granulités choisies.
    private static List<String> criteres; // Liste des critères de sélection choisis.

    /**
     * Constructeur du panneau de rapport.
     * <p>
     * Initialise les listes de granulités et de critères, configure le panneau, crée un bouton
     * "Rafraîchir" pour actualiser l'affichage du panneau de résultats, et ajoute un label "Rapport"
     * pour identifier le panneau.
     * </p>
     *
     * @param panelDroit Le panneau de résultats ({@code PanelResultat}) à actualiser.
     */
    public PanelRapport(PanelResultat panelDroit) {
        // Initialisation des listes
        granulites = new ArrayList<>();
        criteres = new ArrayList<>();

        // Mise en forme du panneau
        setLayout(new GridLayout(2, 2));
        setPreferredSize(new Dimension(360, 100));
        setBackground(new Color(71, 78, 104));

        // Création d'un bouton "Rafraîchir" pour actualiser l'affichage de PanelResultat
        refresh = new JButton("Rafraîchir");

        // Détection d'un clic sur le bouton
        refresh.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Lorsque le bouton est cliqué, on appelle l'affichage des résultats dans PanelResultat
                panelDroit.afficherPanelResultat(granulites, criteres);
            }
        });

        // Création d'un label "Rapport" pour identifier le panneau
        JLabel titre = new JLabel("Rapport :", JLabel.CENTER);

        // Coloration du label en blanc
        titre.setForeground(Color.white);

        // Ajout du label et du bouton au panneau
        add(titre);
        add(refresh);
    }

    /**
     * Ajoute une granulité à la liste des granulités choisies.
     *
     * @param granulite La granulité à ajouter.
     */
    public static void ajouteGranulite(String granulite) {
        granulites.add(granulite);
    }

    /**
     * Ajoute un critère à la liste des critères de sélection choisis.
     *
     * @param critere Le critère à ajouter.
     */
    public static void ajouteCritere(String critere) {
        criteres.add(critere);
    }
}
