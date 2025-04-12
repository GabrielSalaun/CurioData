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

    private UIManagerConfigurateur() {
        throw new UnsupportedOperationException("Cette classe ne peut pas être instanciée.");
    }

    private static final String NOM_APPLICATION = "Application Musée";

    /**
     * Font pour les titres
     */
    private static final Font TITRE_FONT = new Font("Arial", Font.PLAIN, 20);

    /**
     * Font pour le corps de texte
     */
    private static final Font CORPS_FONT = new Font("Arial", Font.PLAIN, 12);

    /**
     * Couleur de fond 1 pour le panneau de droite.
     */
    private static final Color COULEUR_BACKGROUND_1 = new Color(184, 216, 216);

    /**
     * Couleur de fond 2 pour le panneau de gauche.
     */
    private static final Color COULEUR_BACKGROUND_2 = new Color(122, 158, 159);

    /**
     * Couleur de fond 3 pour le panneau de gauche.
     */
    private static final Color COULEUR_BACKGROUND_3 = new Color(106, 133, 138);

    /**
     * Couleur des éléments de l'interface utilisateur.
     */
    private static final Color COULEUR_ELEMENTS = new Color(79, 99, 103);

    /**
     * Couleur rouge allant avec la palette de couleur
     */
    private static final Color COULEUR_ROUGE = new Color(254, 95, 85);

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

    /**
     * Méthode statique pour configurer l'interface utilisateur.
     * <p>
     * Cette méthode est utilisée pour configurer les différents composants de
     * l'interface utilisateur.
     * </p>
     */
    public static void configurerUI() {
        try {
            // Configuration de l'interface utilisateur
            javax.swing.UIManager.setLookAndFeel(javax.swing.UIManager.getSystemLookAndFeelClassName());
            gestionFonts();
            gestionCouleur();

        } catch (Exception e) {
            throw new ErreurFatale("Erreur lors de la configuration de l'interface utilisateur",
                    UIManagerConfigurateur.class, e);
        }
    }

    public static void gestionFonts() {
        // Configuration des polices de l'interface utilisateur
        UIManager.put("Label.font", getCorpsFont());
        UIManager.put("Button.font", getCorpsFont());
    }

    public static void gestionCouleur() {
        // Configuration des couleurs de l'interface utilisateur
        // UIManager.put("Panel.background", new java.awt.Color(255, 255, 255));
        // UIManager.put("Button.background", new java.awt.Color(240, 240, 240));
        UIManager.put("Label.foreground", Color.black);
    }
}