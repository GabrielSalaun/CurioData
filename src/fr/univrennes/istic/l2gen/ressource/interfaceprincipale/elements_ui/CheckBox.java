package src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.elements_ui;

import java.awt.Color;
import javax.swing.JCheckBox;
import src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.InterfaceUtilisateur;
import src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.custom_ui.CustomCheckBoxUI;

public class CheckBox extends JCheckBox {

    // Crer un checkBox par défaut avec les couleurs de l'interface utilisateur et
    // un check de 20 px.
    public CheckBox() {
        setUI(new CustomCheckBoxUI(this));
    }

    // Crer un checkBox avec les couleurs de l'interface utilisateur et
    // un check de "checkSize" px.
    public CheckBox(int checkSize) {
        setUI(new CustomCheckBoxUI(this, checkSize, InterfaceUtilisateur.couleurBackground3,
                InterfaceUtilisateur.couleurBackground2,
                InterfaceUtilisateur.couleurBackground1));
    }

    // Crer un checkBox avec les couleurs et un check custom.
    public CheckBox(int checkSize, Color bgColor, Color focusColor, Color checkColor) {
        setUI(new CustomCheckBoxUI(this, checkSize, bgColor, focusColor, checkColor));
    }

}
