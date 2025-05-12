package src.fr.univrennes.istic.l2gen.ui.custom;

import java.awt.Color;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;
import javax.swing.SwingConstants;
import javax.swing.plaf.basic.BasicArrowButton;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicComboPopup;
import javax.swing.plaf.basic.ComboPopup;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurCritique;
import src.fr.univrennes.istic.l2gen.utilis.UIManagerConfigurateur;

/**
 * Classe personnalisée pour l'interface utilisateur des combobox.
 * <p>
 * La classe {@code CustomComboBoxUI} étend {@link BasicComboBoxUI} afin de
 * fournir une interface utilisateur personnalisée pour les composants
 * {@code JComboBox}.
 * </p>
 * <p>
 * Cette personnalisation inclut des styles spécifiques pour les éléments
 * suivants :
 * <ul>
 * <li>Barres de défilement : personnalisation de l'apparence et du comportement
 * des barres de défilement dans la liste déroulante.</li>
 * <li>Boutons de flèche : personnalisation des boutons de navigation dans la
 * combobox (flèches de sélection).</li>
 * </ul>
 * </p>
 * <p>
 * L'objectif de cette classe est d'améliorer l'expérience utilisateur en
 * offrant des contrôles de style avancés pour les combobox, tout en conservant
 * la fonctionnalité standard de ces composants.
 * </p>
 *
 * @see BasicComboBoxUI
 * @see JComboBox
 * @author CurioData
 * @version 1.0
 */
public class CustomComboBoxUI extends BasicComboBoxUI {

    /**
     * Largeur de la barre de défilement.
     */
    private int scrollLargeur;

    /**
     * Constructeur de la classe {@code CustomComboBoxUI}.
     * <p>
     * Initialise la largeur de la barre de défilement.
     * </p>
     *
     * @param scrollWidth La largeur de la barre de défilement.
     * @throws IllegalArgumentException Si la largeur de défilement est inférieure
     *                                  ou égale à 0.
     * @throws ErreurCritique           En cas d'erreur critique lors de
     *                                  l'initialisation.
     */
    public CustomComboBoxUI(int scrollWidth) {
        try {
            // Vérifier que la largeur de défilement est valide
            if (scrollWidth <= 0) {
                throw new IllegalArgumentException("scrollWidth doit être supérieur à 0");
            }
            // Initialiser la largeur de défilement
            this.scrollLargeur = scrollWidth;
        } catch (IllegalArgumentException e) {
            // Gérer les erreurs d'argument invalide
            throw new ErreurCritique("Erreur dans CustomComboBoxUI", CustomComboBoxUI.class, e);
        } catch (Exception e) {
            // Gérer les autres exceptions inattendues
            throw new ErreurCritique("Erreur inattendue dans CustomComboBoxUI", CustomComboBoxUI.class, e);
        }
    }

    /**
     * Crée et retourne le popup personnalisé pour la combobox.
     * <p>
     * Cette méthode redéfinit la création du popup pour appliquer un style
     * personnalisé à la barre de défilement verticale.
     * </p>
     *
     * @return Le popup personnalisé pour la combobox.
     * @throws ErreurCritique Si le comboBox ou le scrollBar n'est pas initialisé.
     */
    @Override
    protected ComboPopup createPopup() {
        try {
            // Vérifier que le comboBox est initialisé
            if (comboBox == null) {
                throw new ErreurCritique(
                        "Veuillez instancier le comboBox avant d'utiliser CustomComboBoxUI",
                        CustomComboBoxUI.class,
                        new NullPointerException("Le comboBox est null"));
            }
            // Créer un nouveau popup personnalisé
            return new BasicComboPopup(comboBox) {
                /**
                 * Crée et retourne le composant de défilement personnalisé pour le popup.
                 * <p>
                 * Cette méthode applique un style personnalisé à la barre de défilement
                 * verticale.
                 * </p>
                 *
                 * @return Le composant de défilement personnalisé.
                 * @throws ErreurCritique Si le scrollBar n'est pas initialisé.
                 */
                @Override
                protected JScrollPane createScroller() {
                    // Créer un JScrollPane avec une barre de défilement verticale
                    JScrollPane scroller = new JScrollPane(list, ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED,
                            ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

                    // Obtenir la barre de défilement verticale
                    JScrollBar scrollBar = scroller.getVerticalScrollBar();

                    // Vérifier que la barre de défilement est initialisée
                    if (scrollBar == null) {
                        throw new ErreurCritique(
                                "Veuillez instancier le scrollBar avant d'utiliser CustomComboBoxUI",
                                CustomComboBoxUI.class,
                                new NullPointerException("Le scrollBar est null"));
                    }

                    // Appliquer l'interface utilisateur personnalisée à la barre de défilement
                    scrollBar.setUI(new CustomScrollBarUI(scrollBar, scrollLargeur));

                    // Retourner le composant de défilement personnalisé
                    return scroller;
                }
            };
        } catch (Exception e) {
            // Gérer les exceptions lors de la création du popup
            throw new ErreurCritique(
                    "Veuillez instancier le comboBox avant d'utiliser CustomComboBoxUI",
                    CustomComboBoxUI.class,
                    new Exception("Erreur lors de la création du popup"));
        }
    }

    /**
     * Crée et retourne le bouton de flèche personnalisé pour la combobox.
     * <p>
     * Cette méthode redéfinit la création du bouton de flèche pour appliquer un
     * style personnalisé.
     * </p>
     *
     * @return Le bouton de flèche personnalisé.
     */
    @Override
    protected JButton createArrowButton() {
        // Créer un bouton de flèche personnalisé avec des couleurs spécifiques
        JButton arrowButton = new BasicArrowButton(SwingConstants.SOUTH,
                UIManagerConfigurateur.getCouleurElements(),
                Color.red, UIManagerConfigurateur.getCouleurBackground2(), Color.green);

        // Définir une bordure vide pour le bouton de flèche
        arrowButton.setBorder(BorderFactory.createEmptyBorder());

        // Retourner le bouton de flèche personnalisé
        return arrowButton;
    }
}
