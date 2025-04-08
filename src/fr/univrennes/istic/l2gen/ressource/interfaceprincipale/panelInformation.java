package src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.GridLayout;
import java.awt.Dimension;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class panelInformation extends JPanel{

    private JButton region;
    private JButton departement;
    





    public panelInformation() {
        setLayout(new GridLayout(3,1)); // Création d'une grille de 5 lignes avec 2 colonne
        setPreferredSize(new Dimension(360, 100)); // Dimensions du panneau
        setBackground(InterfaceUtilisateur.couleurBackground2); // Couleur de fond

        JLabel titre = new JLabel("informations  : ", JLabel.CENTER); // JLabel titre au centre
        titre.setForeground(Color.BLACK);
        titre.setFont(InterfaceUtilisateur.titresFonts);

        region = new JButton( "Region");
        departement = new JButton( "Departement");

        //granularité(region); // la granularité par défaut est la région



        add(titre); // Ajout du titre à la ligne 1
        add( region); // Ajout du bouton "Region" à la ligne 2
        add(departement); // Ajout du bouton "Departement" à la ligne 3
    }

    public void actionListenerRegion() {
        // Détection d'un clic sur le bouton
        region.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Action à effectuer lors du clic sur le bouton "Region"
                granularité(region);                
               
                }
            });
        }

    public void actionListenerDepartement() {
        // Détection d'un clic sur le bouton
        departement.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                granularité(departement);
                }
            });
        }



    public void granularité(){

    }
    

    
}
