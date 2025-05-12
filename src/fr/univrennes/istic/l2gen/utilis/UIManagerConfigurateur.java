package src.fr.univrennes.istic.l2gen.utilis;

import java.awt.Color;
import java.awt.Font;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurFatale;

/**
 * La classe {@code UIManagerConfigurateur} est responsable de la configuration
 * centralisée de l'interface utilisateur de l'application.
 * <p>
 * Cette classe contient des paramètres statiques définissant les
 * caractéristiques visuelles de l'interface, telles que les couleurs, les
 * polices de texte, les dimensions des composants de l'application, ainsi que
 * le chemin de l'icône de l'application. Ces paramètres sont utilisés de
 * manière cohérente et uniforme à travers toute l'application pour garantir une
 * interface graphique homogène.
 * </p>
 * <p>
 * L'objectif principal de cette classe est de centraliser et d'uniformiser les
 * paramètres visuels de l'interface utilisateur pour que les développeurs
 * puissent facilement ajuster les paramètres de style sans avoir à modifier
 * chaque composant individuellement.
 * </p>
 * <p>
 * Cette classe est uniquement destinée à être utilisée pour sa configuration
 * statique et ne doit pas être instanciée. Elle contient des méthodes statiques
 * permettant de récupérer les configurations définies.
 * </p>
 *
 * <p>
 * Exemple d'utilisation :
 * 
 * <pre>
 * // Configurer la couleur de fond de l'application
 * UIManagerConfigurateur.setBackgroundColor(Color.WHITE);
 * </pre>
 * </p>
 *
 * @author CurioData
 * @version 1.0
 * @see UIManager
 * @see javax.swing.UIManager
 */
public class UIManagerConfigurateur {

    /**
     * Constructeur privé pour empêcher l'instanciation de la classe.
     * <p>
     * Cette classe ne doit pas être instanciée, car elle ne contient que des
     * méthodes statiques. Le constructeur lance une exception s'il est appelé.
     * </p>
     */
    private UIManagerConfigurateur() {
        // Empêche l'instanciation de la classe
        throw new UnsupportedOperationException("Cette classe ne peut pas être instanciée.");
    }

    /**
     * Nom de l'application.
     * <p>
     * Cette valeur est utilisée pour afficher le titre de l'application dans
     * l'interface
     * et pour les autres paramètres de personnalisation liés au nom de
     * l'application.
     * </p>
     */
    private static final String APPLICATION_NOM = "CurioData";

    /**
     * Largeur de l'application.
     * <p>
     * Détermine la largeur par défaut de la fenêtre principale de l'application.
     * </p>
     */
    private static final int APPLICATION_WIDTH = 1180;

    /**
     * Hauteur de l'application.
     * <p>
     * Détermine la hauteur par défaut de la fenêtre principale de l'application.
     * </p>
     */
    private static final int APPLICATION_HEIGHT = 760;

    /**
     * Largeur de la carte d'identité.
     * <p>
     * Définit la largeur de la carte d'identité dans l'interface utilisateur.
     * </p>
     */
    private static final int CARTE_ID_WIDTH = 1600;

    /**
     * Police utilisée pour les titres dans l'interface.
     * <p>
     * Cette police est utilisée pour les titres de sections, les en-têtes de
     * tableaux, etc.
     * </p>
     */
    private static final Font TITRE_FONT = new Font("Arial", Font.PLAIN, 20);

    /**
     * Police utilisée pour le corps du texte.
     * <p>
     * Cette police est utilisée pour le texte principal dans l'application, comme
     * les descriptions, les labels, et autres éléments textuels.
     * </p>
     */
    private static final Font CORPS_FONT = new Font("Arial", Font.PLAIN, 12);

    /**
     * Couleur de fond 1 pour le panneau de droite.
     * <p>
     * Utilisée pour les éléments de l'interface se trouvant sur le côté droit de
     * l'application. C'est une couleur bleue claire.
     * </p>
     */

    private static final Color COULEUR_BACKGROUND_1 = new Color(184, 216, 216);

    /**
     * Couleur de fond 2 pour le panneau de gauche et la carte d'identité.
     * <p>
     * Utilisée pour les éléments se trouvant sur le côté gauche de l'application
     * et pour la carte d'identité. C'est une couleur bleue foncée.
     * </p>
     */
    private static final Color COULEUR_BACKGROUND_2 = new Color(122, 158, 159);

    /**
     * Couleur de fond 3 pour le panneau de gauche, utilisée lors de l'animation
     * des boutons lors de la sélection d'un critère de recherche ou d'un survolage
     * de la souris.
     * <p>
     * Utilisée spécifiquement pour les boutons interactifs et les zones
     * sélectionnées.
     * </p>
     */
    private static final Color COULEUR_BACKGROUND_3 = new Color(106, 133, 138);

    /**
     * Couleur des éléments de l'interface utilisateur (couleur gris foncé).
     * <p>
     * Cette couleur est utilisée par défaut pour les éléments interactifs comme
     * les boutons de {@code JComboBox}, {@code JButton}, et autres composants UI
     * similaires.
     * </p>
     */
    private static final Color COULEUR_ELEMENTS = new Color(79, 99, 103);

    /**
     * Couleur rouge pour les éléments nécessitant une attention particulière.
     * <p>
     * Utilisée pour des messages d'erreur, des alertes ou tout autre élément
     * nécessitant de mettre l'accent visuellement avec une couleur rouge.
     * </p>
     */
    private static final Color COULEUR_ROUGE = new Color(254, 95, 85);

    /**
     * Chemin de l'icône de l'application.
     * <p>
     * Ce chemin pointe vers l'icône utilisée dans la fenêtre de l'application.
     * </p>
     */
    private static final String CHEMIN_ICONE = "ressources\\image\\icone.png";

    /**
     * Méthode pour obtenir le nom de l'application.
     * <p>
     * Cette méthode est utilisée pour récupérer le nom de l'application.
     * </p>
     *
     * @return le nom de l'application
     */
    public static String getApplicationNom() {
        return APPLICATION_NOM;
    }

    /**
     * Méthode pour obtenir la largeur de l'application.
     * <p>
     * Cette méthode est utilisée pour récupérer la largeur de l'application.
     * </p>
     *
     * @return la largeur de l'application
     */
    public static int getApplicationWidth() {
        return APPLICATION_WIDTH;
    }

    /**
     * Méthode pour obtenir la hauteur de l'application.
     * <p>
     * Cette méthode est utilisée pour récupérer la hauteur de l'application.
     * </p>
     *
     * @return la hauteur de l'application
     */
    public static int getApplicationHeight() {
        return APPLICATION_HEIGHT;
    }

    /**
     * Méthode pour obtenir la largeur de la carte d'identité.
     * <p>
     * Cette méthode est utilisée pour récupérer la largeur de la carte
     * d'identité.
     * </p>
     *
     * @return la largeur de la carte d'identité
     */
    public static int getCarteIdWidth() {
        return CARTE_ID_WIDTH;
    }

    /**
     * Méthode pour obtenir la police de titre.
     * <p>
     * Cette méthode est utilisée pour récupérer la police de titre.
     * </p>
     *
     * @return la police de titre
     */
    public static Font getTitreFont() {
        return TITRE_FONT;
    }

    /**
     * Méthode pour obtenir la police de corps.
     * <p>
     * Cette méthode est utilisée pour récupérer la police de corps.
     * </p>
     *
     * @return la police de corps
     */
    private static Font getCorpsFont() {
        return CORPS_FONT;
    }

    /**
     * Méthode pour obtenir la couleur de fond 1.
     * <p>
     * Cette méthode est utilisée pour récupérer la couleur de fond 1 (couleur bleue
     * clair).
     * </p>
     *
     * @return la couleur de fond 1
     */
    public static Color getCouleurBackground1() {
        return COULEUR_BACKGROUND_1;
    }

    /**
     * Méthode pour obtenir la couleur de fond 2.
     * <p>
     * Cette méthode est utilisée pour récupérer la couleur de fond 2 (couleur bleue
     * foncé).
     * </p>
     *
     * @return la couleur de fond 2
     */
    public static Color getCouleurBackground2() {
        return COULEUR_BACKGROUND_2;
    }

    /**
     * Méthode pour obtenir la couleur de fond 3.
     * <p>
     * Cette méthode est utilisée pour récupérer la couleur de fond 3 (couleur bleue
     * très foncé).
     * </p>
     *
     * @return la couleur de fond 3
     */
    public static Color getCouleurBackground3() {
        return COULEUR_BACKGROUND_3;
    }

    /**
     * Méthode pour obtenir la couleur des éléments de l'interface utilisateur.
     * <p>
     * Cette méthode est utilisée pour récupérer la couleur des éléments de
     * l'interface utilisateur (couleur gris foncé).
     * </p>
     *
     * @return la couleur des éléments de l'interface utilisateur
     */
    public static Color getCouleurElements() {
        return COULEUR_ELEMENTS;
    }

    /**
     * Méthode pour obtenir la couleur rouge.
     * <p>
     * Cette méthode est utilisée pour récupérer la couleur rouge.
     * </p>
     *
     * @return la couleur rouge
     */
    public static Color getCouleurRouge() {
        return COULEUR_ROUGE;
    }

    /**
     * Méthode pour obtenir le chemin de l'icône de l'application.
     * <p>
     * Cette méthode est utilisée pour récupérer le chemin de l'icône de
     * l'application.
     * </p>
     *
     * @return le chemin de l'icône de l'application
     */
    public static String getCheminIcone() {
        return CHEMIN_ICONE;
    }

    /**
     * Initialise l'apparence graphique de l'interface utilisateur Swing.
     * <p>
     * Cette méthode applique un look and feel multiplateforme à l'interface, puis
     * configure les polices et les couleurs des composants via
     * {@link #gestionFonts()} et {@link #gestionCouleur()}.
     * </p>
     * <p>
     * En cas d'échec (classe introuvable, instanciation, accès illégal, etc.), une
     * {@link ErreurFatale} est levée pour signaler une erreur de configuration
     * critique.
     * </p>
     *
     * @throws ErreurFatale si la configuration du look and feel échoue pour l'une
     *                      des raisons suivantes :
     *                      <ul>
     *                      <li>Classe introuvable
     *                      ({@code ClassNotFoundException})</li>
     *                      <li>Instanciation impossible
     *                      ({@code InstantiationException})</li>
     *                      <li>Accès illégal ({@code IllegalAccessException})</li>
     *                      <li>Argument invalide
     *                      ({@code IllegalArgumentException})</li>
     *                      <li>Look and Feel non supporté
     *                      ({@code UnsupportedLookAndFeelException})</li>
     *                      <li>Erreur de conversion de type
     *                      ({@code ClassCastException})</li>
     *                      <li>Autre erreur inattendue</li>
     *                      </ul>
     * @see UIManager
     * @see ErreurFatale
     * @see #gestionFonts()
     * @see #gestionCouleur()
     */
    public static void configurerUI() {
        try {
            // Configuration de l'interface utilisateur avec le look and feel du
            // système d'exploitation
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            gestionFonts(); // Configuration des polices
            gestionCouleur(); // Configuration des couleurs

        } catch (ClassNotFoundException ex) {
            throw new ErreurFatale( // Exception levée si la classe du LookAndFeel spécifié est introuvable
                    "Vérifiez que le nom du LookAndFeel est correct.",
                    UIManagerConfigurateur.class,
                    new ClassNotFoundException("La classe du LookAndFeel spécifié est introuvable."));

        } catch (InstantiationException ex) {
            throw new ErreurFatale( // Exception levée si la classe du LookAndFeel spécifié ne peut pas être
                                    // instanciée
                    "Assurez-vous que le LookAndFeel est correctement implémenté.",
                    UIManagerConfigurateur.class,
                    new InstantiationException("Impossible d'instancier le LookAndFeel spécifié."));

        } catch (IllegalAccessException ex) {
            throw new ErreurFatale( // Exception levée si l'accès à la classe du LookAndFeel spécifié est illégal
                    "Vérifiez les permissions d'accès.",
                    UIManagerConfigurateur.class,
                    new IllegalAccessException("Accès illégal à la classe du LookAndFeel."));

        } catch (IllegalArgumentException ex) {
            throw new ErreurFatale( // Exception levée si les arguments passés au LookAndFeel
                    "Vérifiez les paramètres passés.",
                    UIManagerConfigurateur.class,
                    new IllegalArgumentException("Argument invalide pour la configuration des couleurs."));

        } catch (UnsupportedLookAndFeelException ex) {
            throw new ErreurFatale( // Exception levée si le LookAndFeel spécifié n'est pas pris en charge par la
                                    // plateforme
                    "Essayez un autre LookAndFeel.",
                    UIManagerConfigurateur.class,
                    new UnsupportedLookAndFeelException(
                            "Le LookAndFeel spécifié n'est pas pris en charge par la plateforme."));

        } catch (ClassCastException ex) {
            throw new ErreurFatale( // Exception levée si la classe du LookAndFeel spécifié ne peut pas être
                                    // convertie
                    "Vérifiez les types utilisés.",
                    UIManagerConfigurateur.class,
                    new ClassCastException(
                            "Erreur de conversion de classe lors de la configuration de l'interface utilisateur."));

        } catch (Exception ex) {
            throw new ErreurFatale( // Exception levée pour toute autre erreur inattendue
                    "Consultez les détails de l'exception.",
                    UIManagerConfigurateur.class,
                    new Exception("Erreur inattendue lors de la configuration de l'interface utilisateur."));
        }
    }

    /**
     * Configure les polices par défaut de l'interface utilisateur Swing.
     * <p>
     * Cette méthode définit la police utilisée par défaut pour certains composants
     * graphiques tels que {@code JLabel} et {@code JButton} en utilisant une police
     * personnalisée retournée par {@link #getCorpsFont()}.
     * </p>
     * <p>
     * Elle utilise {@code UIManager} pour appliquer ces polices à l'ensemble de
     * l'application.
     * </p>
     * 
     * @see UIManager
     * @see #getCorpsFont()
     */
    public static void gestionFonts() {
        UIManager.put("Label.font", getCorpsFont()); // Police pour les labels par défaut
        UIManager.put("Button.font", getCorpsFont()); // Police pour les boutons par défaut
    }

    /**
     * Configure les couleurs par défaut de l'interface utilisateur Swing.
     * <p>
     * Cette méthode définit les couleurs de fond et de texte utilisées par défaut
     * pour certains composants graphiques tels que {@code JPanel} et
     * {@code JLabel}.
     * </p>
     * <p>
     * Les couleurs sont appliquées via {@code UIManager} afin d'assurer une
     * cohérence visuelle sur l'ensemble de l'application.
     * </p>
     * 
     * @see UIManager
     * @see #getCouleurBackground2()
     */
    public static void gestionCouleur() {
        UIManager.put("Panel.background", getCouleurBackground2()); // Couleur de fond pour les panneaux par défaut
        UIManager.put("Label.foreground", Color.black); // Couleur de texte pour les labels par défaut
    }
}