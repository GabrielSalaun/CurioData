package src.fr.univrennes.istic.l2gen.ui.components;

import java.awt.Color;
import javax.swing.JCheckBox;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurFatale;
import src.fr.univrennes.istic.l2gen.ui.custom.CustomCheckBoxUI;
import src.fr.univrennes.istic.l2gen.utilis.UIManagerConfigurateur;

public class CheckBox extends JCheckBox {

    // Crer un checkBox par défaut avec les couleurs de l'interface utilisateur et
    // un check de 20 px.
    public CheckBox() {
        setUI(new CustomCheckBoxUI(this));
    }

    // Crer un checkBox avec les couleurs de l'interface utilisateur et
    // un check de "checkSize" px.
    public CheckBox(int checkSize) {
        try {
            setUI(new CustomCheckBoxUI(this, checkSize, UIManagerConfigurateur.getCouleurBackground3(),
                    UIManagerConfigurateur.getCouleurBackground2(),
                    UIManagerConfigurateur.getCouleurBackground1()));
        } catch (Exception e) {
            throw new ErreurFatale(
                    "Verifiez que le fichier de configuration est bien présent",
                    CheckBox.class,
                    new Exception("Erreur lors de la sélection de la couleur"));
        }
    }

    // Crer un checkBox avec les couleurs et un check custom.
    public CheckBox(int checkSize, Color bgColor, Color focusColor, Color checkColor) {
        setUI(new CustomCheckBoxUI(this, checkSize, bgColor, focusColor, checkColor));
    }

}
