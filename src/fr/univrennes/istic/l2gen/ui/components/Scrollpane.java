package src.fr.univrennes.istic.l2gen.ui.components;

import java.awt.Component;
import javax.swing.BorderFactory;
import javax.swing.JScrollPane;
import src.fr.univrennes.istic.l2gen.ui.custom.CustomScrollBarUI;

/**
 * La classe {@code Scrollpane} étend {@code JScrollPane} pour créer des panneaux de défilement personnalisés.
 * <p>
 * Cette classe permet de créer des panneaux de défilement avec une interface utilisateur personnalisée,
 * en appliquant un style spécifique aux barres de défilement verticale et horizontale.
 * </p>
 */
public class Scrollpane extends JScrollPane {

    /**
     * Constructeur sans paramètre.
     * <p>
     * Initialise un panneau de défilement avec le style personnalisé.
     * </p>
     */
    public Scrollpane() {
        super();
        // Appliquer le style personnalisé aux barres de défilement
        setUIStyle();
    }

    /**
     * Constructeur avec un paramètre.
     * <p>
     * Initialise un panneau de défilement avec un composant spécifié et le style personnalisé.
     * </p>
     *
     * @param component Composant {@code Component} à ajouter dans le panneau de défilement (peut être un JPanel, JLabel, etc.).
     */
    public Scrollpane(Component component) {
        super(component);
        // Appliquer le style personnalisé aux barres de défilement
        setUIStyle();
    }

    /**
     * Constructeur avec trois paramètres.
     * <p>
     * Initialise un panneau de défilement avec un composant spécifié et des paramètres de précision pour le comportement des barres de défilement.
     * </p>
     *
     * @param component Composant {@code Component} à ajouter dans le panneau de défilement.
     * @param scrollPaneVertical Paramètre de précision du comportement de la barre de défilement verticale.
     * @param scrollPaneHorizontal Paramètre de précision du comportement de la barre de défilement horizontale.
     */
    public Scrollpane(Component component, int scrollPaneVertical, int scrollPaneHorizontal) {
        super(component, scrollPaneVertical, scrollPaneHorizontal);
        // Appliquer le style personnalisé aux barres de défilement
        setUIStyle();
    }

    /**
     * Méthode pour appliquer le style personnalisé aux barres de défilement.
     * <p>
     * Applique un style spécifique aux barres de défilement verticale et horizontale,
     * et définit une bordure vide pour le panneau de défilement.
     * </p>
     */
    private void setUIStyle() {
        // Appliquer le style personnalisé à la barre de défilement verticale
        getVerticalScrollBar().setUI(new CustomScrollBarUI(getVerticalScrollBar(), 4));
        // Appliquer le style personnalisé à la barre de défilement horizontale
        getHorizontalScrollBar().setUI(new CustomScrollBarUI(getHorizontalScrollBar(), 4));
        // Définir une bordure vide pour le panneau de défilement
        setBorder(BorderFactory.createEmptyBorder());
    }
}
