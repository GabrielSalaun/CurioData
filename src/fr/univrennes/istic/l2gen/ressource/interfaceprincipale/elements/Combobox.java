package src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.elements;

import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicComboBoxUI;

import src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.InterfaceUtilisateur;

public class Combobox<T> extends JComboBox<T>{

    public Combobox(){
        super();

        setBorder(new EmptyBorder(0,0,0,0));
        setFont(InterfaceUtilisateur.corpsFonts);

        setUI(new BasicComboBoxUI() {
            @Override
            public void installDefaults() {
                super.installDefaults();
                // pas de bordures sur le Jcombobox
                comboBox.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
            }
        });

        
        setBackground(InterfaceUtilisateur.couleurBackground3);
    }

    
}