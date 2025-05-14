package src.fr.univrennes.istic.l2gen.ui.panels.panel_interface;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.TableRowSorter;
import javax.swing.table.JTableHeader;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurCritique;
import src.fr.univrennes.istic.l2gen.service.gestion.Traitements;
import src.fr.univrennes.istic.l2gen.ui.components.Scrollpane;
import src.fr.univrennes.istic.l2gen.ui.custom.CustomTableCellRenderer;
import src.fr.univrennes.istic.l2gen.ui.custom.CustomTableModel;
import src.fr.univrennes.istic.l2gen.utilis.UIManagerConfigurateur;

/**
 * La classe {@code PanelRechercheCriteres} représente un panneau d'interface
 * utilisateur permettant de rechercher des critères spécifiques dans une liste.
 * <p>
 * Ce panneau hérite de {@code JPanel} et offre une interface graphique
 * permettant aux utilisateurs de filtrer et rechercher des critères dans une
 * table. Il comprend un champ de texte pour affiner les résultats de recherche
 * en temps réel.
 * </p>
 * <p>
 * Les utilisateurs peuvent :
 * </p>
 * <ul>
 * <li>Filtrer une liste de critères en fonction de leur entrée dans un champ de
 * texte,</li>
 * <li>Visualiser les critères filtrés dans un tableau dynamique,</li>
 * <li>Sélectionner un critère spécifique dans la liste filtrée pour effectuer
 * des actions supplémentaires.</li>
 * </ul>
 * <p>
 * Le panneau met à jour dynamiquement les résultats de recherche en fonction
 * des critères saisis par l'utilisateur, facilitant ainsi une recherche rapide
 * et efficace.
 * </p>
 * <p>
 * Ce panneau peut être utilisé dans diverses situations, telles que la
 * recherche de musées en fonction de leurs thématiques, départements ou
 * régions, en affichant les critères correspondants dans une table.
 * </p>
 * 
 * @author CurioData
 * @version 1.0
 */
public class PanelBarreRecherche extends JPanel {

    /**
     * Table des critères de recherche.
     */
    private JTable tableVisualisationRecherche;

    /**
     * Modèle de la table.
     * <p>
     * Utilisé pour gérer les données affichées dans la table.
     * </p>
     */
    private TableRowSorter listeDynamiqueFiltrer;

    /**
     * Champ de texte pour le filtre.
     * <p>
     * Permet à l'utilisateur d'entrer un critère de recherche pour filtrer les
     * résultats affichés dans la table.
     * </p>
     */
    private JTextField zoneSaisiTexte;

    /**
     * Instance de {@code Traitements}.
     * <p>
     * Utilisée pour accéder aux données et effectuer des opérations de traitement
     * sur celles-ci.
     * </p>
     */
    private Traitements donnees;

    /**
     * Panneau de description associé.
     * <p>
     * Ce panneau est utilisé pour afficher des informations supplémentaires sur le
     * type de graphique sélectionné.
     * </p>
     */
    private PanelDescription panelDescription;

    /**
     * Récupère la table des critères de recherche.
     * <p>
     * Cette méthode est utilisée pour obtenir la table des critères de recherche.
     * </p>
     *
     * @return la table des critères de recherche
     */
    public JTable getTable() {
        return tableVisualisationRecherche;
    }

    /**
     * Récupère le panneau de description.
     * <p>
     * Met à jour le panneau de description avec une nouvelle instance fournie.
     * </p>
     *
     * @param newPanelDescription {@code PanelDescription} correspondant au nouveau
     *                            panneau de description
     */
    public void setPanelDesc(PanelDescription newPanelDescription) {
        panelDescription = newPanelDescription;
    }

    /**
     * Récupère les données de traitement.
     * <p>
     * Cette méthode est utilisée pour obtenir les données de traitement.
     * </p>
     * 
     * @param donnees {@code Traitements} correspondant aux données de traitement
     *                à récupérer
     */
    public void setDonnees(Traitements donnees) {
        this.donnees = donnees;
    }

    /**
     * Constructeur de la classe {@code PanelRechercheCriteres}.
     * <p>
     * Initialise le panneau de recherche avec une liste de critères.
     * </p>
     *
     * @param listeCritere Liste de critères à afficher dans la table.
     */
    public PanelBarreRecherche(List<String> listeCritere) {
        zoneSaisiTexte = new JTextField(); // Champ de texte pour le filtre
        tableVisualisationRecherche = new JTable(new CustomTableModel(listeCritere)); // Table pour afficher les
                                                                                      // critères
        listeDynamiqueFiltrer = new TableRowSorter<>(tableVisualisationRecherche.getModel()); // Modèle de tri pour la
                                                                                              // table

        setOpaque(true); // Définit le panneau comme opaque
        setPreferredSize(new Dimension(360, 60)); // Définit la taille préférée du panneau
        // Définit la couleur de la bordure du panneau
        setBorder(BorderFactory.createLineBorder(UIManagerConfigurateur.getCouleurElements()));

        tableVisualisationRecherche.setRowSorter(listeDynamiqueFiltrer); // Applique le modèle de tri à la table
        // Définit par défaut la taille de la colonne 0
        tableVisualisationRecherche.setDefaultRenderer(tableVisualisationRecherche.getColumnClass(0),
                new CustomTableCellRenderer());

        // Définit l'action à effectuer lors du clic sur une cellule de la table
        tableVisualisationRecherche.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent clickSouris) {
                int ligne = tableVisualisationRecherche.rowAtPoint(clickSouris.getPoint());
                int colonne = tableVisualisationRecherche.columnAtPoint(clickSouris.getPoint());
                // Vérifie si le clic est effectué sur une cellule de la table
                if (ligne >= 0 && colonne >= 0) {
                    // Récupère la valeur de la cellule cliquée
                    String valeurChoisie = (String) tableVisualisationRecherche.getValueAt(ligne, colonne);

                    // Vérifie si la valeur est présente dans les données pour domaine thématique
                    if (donnees.getDomaineThematique().contains(valeurChoisie)) {
                        // Si oui, la valeur est ajoutée au panneau de description
                        panelDescription.ajoutDomaineThematique(valeurChoisie);

                        // Vérifie si la valeur est présente dans les données pour région
                    } else if (donnees.getRegions().contains(valeurChoisie)) {
                        // Si oui, la valeur est ajoutée au panneau de description
                        panelDescription.ajoutRegion(valeurChoisie);

                        // Vérifie si la valeur est présente dans les données pour département
                    } else if (donnees.getDepartements().contains(valeurChoisie)) {
                        // Si oui, la valeur est ajoutée au panneau de description
                        panelDescription.ajoutDepartement(valeurChoisie);

                        // Vérifie si la valeur est présente dans les données pour ville
                    } else if (donnees.getVilles().contains(valeurChoisie)) {
                        // Si oui, la valeur est ajoutée au panneau de description
                        panelDescription.ajoutVille(valeurChoisie);

                        // Vérifie si la valeur est présente dans les données pour nom
                    } else if (donnees.getNoms().contains(valeurChoisie)) {
                        // Si oui, la valeur est ajoutée au panneau de description
                        panelDescription.ajoutNom(valeurChoisie);
                    }
                }
            }
        });

        // Crée un panneau de défilement pour la table
        JPanel panel = new JPanel(new BorderLayout());
        // Ajoute un label au panneau
        panel.add(new JLabel("Entrez un critère: "), BorderLayout.WEST);
        panel.add(zoneSaisiTexte, BorderLayout.CENTER); // Ajoute le champ de texte au panneau
        // Définit la couleur de fond du panneau
        panel.setBackground(UIManagerConfigurateur.getCouleurBackground3());

        // Définit la couleur de fond du champ de texte
        zoneSaisiTexte.setBackground(UIManagerConfigurateur.getCouleurBackground1());
        zoneSaisiTexte.setBorder(BorderFactory.createLineBorder(UIManagerConfigurateur.getCouleurBackground3()));

        Scrollpane scrollpane = new Scrollpane(tableVisualisationRecherche); // Crée un panneau de défilement pour la
                                                                             // table

        setLayout(new BorderLayout()); // Définit le layout du panneau principal
        add(panel, BorderLayout.NORTH); // Ajoute le panneau de filtre au panneau principal
        add(scrollpane, BorderLayout.CENTER); // Ajoute le panneau de défilement au panneau principal

        tableVisualisationRecherche.setTableHeader(new JTableHeader()); // Crée un en-tête de table

        // Filtre les résultats de la table en fonction du texte saisi dans le champ de
        // filtre
        // Ajoute un écouteur de document au champ de texte
        zoneSaisiTexte.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent texteSaisi) {
                // Vérifie si le texte saisi est vide
                String text = zoneSaisiTexte.getText();
                if (text.trim().isEmpty()) { // Si oui, le filtre est supprimé
                    listeDynamiqueFiltrer.setRowFilter(null);
                } else { // Sinon, le filtre est appliqué
                    listeDynamiqueFiltrer.setRowFilter(RowFilter.regexFilter("(?i)" + text));
                }
            }

            @Override
            public void removeUpdate(DocumentEvent texteSupprime) {
                // Vérifie si le texte saisi est vide
                String text = zoneSaisiTexte.getText();
                if (text.trim().isEmpty()) { // Si oui, le filtre est supprimé
                    listeDynamiqueFiltrer.setRowFilter(null);
                } else { // Sinon, le filtre est appliqué
                    listeDynamiqueFiltrer.setRowFilter(RowFilter.regexFilter("(?i)" + text));
                }
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                throw new ErreurCritique(
                        "Erreur de code lors de la mise à jour de la liste dynamique",
                        PanelBarreRecherche.class,
                        new IOException("Erreur de mise à jour du document"));
            }
        });
    }
}