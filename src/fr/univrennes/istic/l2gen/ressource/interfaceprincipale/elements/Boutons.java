package src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.elements;

import javax.swing.JButton;

import src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.InterfaceUtilisateur;

public class Boutons extends JButton{
    
    public Boutons(String name){
        super(name);

        setBackground(InterfaceUtilisateur.couleurElements);
        setForeground(InterfaceUtilisateur.couleurBackground1);
    }
}
