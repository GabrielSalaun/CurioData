package src.fr.univrennes.istic.l2gen.utilis;

import java.awt.Color;
import java.awt.Font;
import javax.swing.UIManager;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurFatale;

/**
 * La classe {@code UIManagerConfigurateur} est responsable de la configuration
 * de l'interface utilisateur.
 * <p>
 * Elle permet de configurer les différents composants de l'interface
 * utilisateur.
 * </p>
 *
 * @author Groupe A
 */
public class UIManagerConfigurateur {

    /**
     * Constructeur privé pour empêcher l'instanciation de la classe.
     * <p>
     * Cette classe ne doit pas être instanciée car elle ne contient que des
     * méthodes statiques.
     * </p>
     */
    private UIManagerConfigurateur() {
        throw new UnsupportedOperationException("Cette classe ne peut pas être instanciée.");
    }

    private static final String NOM_APPLICATION = "CurioData";

    private static final int WIDTH = 1189;

    private static final int HEIGHT = 760;

    /**
     * Font pour les titres
     */
    private static final Font TITRE_FONT = new Font("Arial", Font.PLAIN, 20);

    /**
     * Font pour le corps de texte
     */
    private static final Font CORPS_FONT = new Font("Arial", Font.PLAIN, 12);

    /**
     * Couleur de fond 1 pour le panneau de droite (couleur bleue clair).
     */
    private static final Color COULEUR_BACKGROUND_1 = new Color(184, 216, 216);

    /**
     * Couleur de fond 2 pour le panneau de gauche et la carte d'identité (couleur
     * bleue foncé).
     */
    private static final Color COULEUR_BACKGROUND_2 = new Color(122, 158, 159);

    /**
     * Couleur de fond 3 pour le panneau de gauche (couleur bleue très foncé) pour
     * l'animation des boutons lors de la sélection d'un critère de recherche ou
     * d'un survolage de la souris.
     */
    private static final Color COULEUR_BACKGROUND_3 = new Color(106, 133, 138);

    /**
     * Couleur des éléments de l'interface utilisateur (couleur gris foncé) par
     * defaut
     * pour les boutons de JCombobox, de JButton.
     */
    private static final Color COULEUR_ELEMENTS = new Color(79, 99, 103);

    /**
     * Couleur rouge allant avec la palette de couleur
     */
    private static final Color COULEUR_ROUGE = new Color(254, 95, 85);

    private static final String CHEMIN_ICONE = "ressources\\image\\icone.png";

    public static String getNomApplication() {
        return NOM_APPLICATION;
    }

    public static Font getTitreFont() {
        return TITRE_FONT;
    }

    private static Font getCorpsFont() {
        return CORPS_FONT;
    }

    public static Color getCouleurBackground1() {
        return COULEUR_BACKGROUND_1;
    }

    public static Color getCouleurBackground2() {
        return COULEUR_BACKGROUND_2;
    }

    public static Color getCouleurBackground3() {
        return COULEUR_BACKGROUND_3;
    }

    public static Color getCouleurElements() {
        return COULEUR_ELEMENTS;
    }

    public static Color getCouleurRouge() {
        return COULEUR_ROUGE;
    }

    public static int getWidth() {
        return WIDTH;
    }

    public static int getHeight() {
        return HEIGHT;
    }

    public static String getCheminIcone() {
        return CHEMIN_ICONE;
    }

    /**
     * Méthode statique pour configurer l'interface utilisateur.
     * <p>
     * Cette méthode est utilisée pour configurer les différents composants de
     * l'interface utilisateur.
     * </p>
     */
    public static void configurerUI() {
        try {
            // Configuration de l'interface utilisateur avec le look and feel du
            // système d'exploitation
            javax.swing.UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            gestionFonts();
            gestionCouleur();

        } catch (Exception e) {
            throw new ErreurFatale("Erreur lors de la configuration de l'interface utilisateur",
                    UIManagerConfigurateur.class, e);
        }
    }

    /**
     * Méthode statique pour gérer les polices de l'interface utilisateur.
     * <p>
     * Cette méthode est utilisée pour configurer les polices des composants de
     * l'interface utilisateur.
     * </p>
     */
    public static void gestionFonts() {
        UIManager.put("Label.font", getCorpsFont());
        UIManager.put("Button.font", getCorpsFont());
    }

    /**
     * Méthode statique pour gérer les couleurs de l'interface utilisateur.
     * <p>
     * Cette méthode est utilisée pour configurer les couleurs de fond et de texte
     * des composants de l'interface utilisateur.
     * </p>
     */
    public static void gestionCouleur() {
        UIManager.put("Panel.background", getCouleurBackground2());
        UIManager.put("Label.foreground", Color.black);
    }
}