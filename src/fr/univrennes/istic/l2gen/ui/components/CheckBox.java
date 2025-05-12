package src.fr.univrennes.istic.l2gen.ui.components;

import java.awt.Color;
import javax.swing.JCheckBox;
import src.fr.univrennes.istic.l2gen.ui.custom.CustomCheckBoxUI;
import src.fr.univrennes.istic.l2gen.utilis.UIManagerConfigurateur;

/**
 * La classe {@code CheckBox} étend {@code JCheckBox} pour créer des cases à
 * cocher personnalisées.
 * <p>
 * Cette classe permet de personnaliser l'apparence des cases à cocher en
 * définissant des couleurs, des tailles et des comportements spécifiques, tout
 * en utilisant l'interface utilisateur personnalisée {@code CustomCheckBoxUI}.
 * </p>
 * <p>
 * Elle permet de créer des cases à cocher ayant une apparence et un
 * comportement plus flexibles et adaptés aux besoins spécifiques de
 * l'application.
 * </p>
 *
 * @see JCheckBox
 * @see CustomCheckBoxUI
 * @author CurioData
 * @version 1.0
 */
public class CheckBox extends JCheckBox {

    /**
     * Constructeur par défaut de la classe {@code CheckBox}.
     * <p>
     * Initialise une case à cocher avec les couleurs de l'interface utilisateur par
     * défaut et une taille de check de 20 pixels.
     * </p>
     */
    public CheckBox() {
        // Définir l'interface utilisateur personnalisée pour la case à cocher
        setUI(new CustomCheckBoxUI(this));
    }

    /**
     * Constructeur de la classe {@code CheckBox} avec une taille de check
     * personnalisée.
     * <p>
     * Initialise une case à cocher avec les couleurs de l'interface utilisateur par
     * défaut et une taille de check spécifiée.
     * </p>
     *
     * @param checkSize La taille de la case à cocher en pixels.
     */
    public CheckBox(int checkSize) {
        // Définir l'interface utilisateur personnalisée pour la case à cocher avec une
        // taille de check spécifiée
        setUI(new CustomCheckBoxUI(this, checkSize, UIManagerConfigurateur.getCouleurBackground3(),
                UIManagerConfigurateur.getCouleurBackground2(),
                UIManagerConfigurateur.getCouleurBackground1()));
    }

    /**
     * Constructeur de la classe {@code CheckBox} avec des couleurs et une taille de
     * check personnalisées.
     * <p>
     * Initialise une case à cocher avec des couleurs personnalisées et une taille
     * de check spécifiée.
     * </p>
     *
     * @param checkSize  La taille de la case à cocher en pixels.
     * @param bgColor    La couleur de fond de la case à cocher.
     * @param focusColor La couleur de focus de la case à cocher.
     * @param checkColor La couleur de la coche de la case à cocher.
     */
    public CheckBox(int checkSize, Color bgColor, Color focusColor, Color checkColor) {
        // Définir l'interface utilisateur personnalisée pour la case à cocher avec des
        // couleurs et une taille de check personnalisées
        setUI(new CustomCheckBoxUI(this, checkSize, bgColor, focusColor, checkColor));
    }
}
