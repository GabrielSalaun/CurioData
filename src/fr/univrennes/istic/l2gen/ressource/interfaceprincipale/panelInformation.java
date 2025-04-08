package src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;

import src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.elements.Combobox;

import java.awt.GridLayout;
import java.awt.Dimension;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;


public class panelInformation extends JPanel {

    private Combobox<String> zoom;

    public panelInformation() {
        setLayout(new GridLayout(3, 1)); // Création d'une grille de 3 lignes avec 1 colonne
        setPreferredSize(new Dimension(360, 100)); // Dimensions du panneau
        setBackground(InterfaceUtilisateur.couleurBackground2); // Couleur de fond

        JLabel titre = new JLabel("informations  : ", JLabel.CENTER); // JLabel titre au centre
        titre.setForeground(Color.BLACK);
        titre.setFont(InterfaceUtilisateur.titresFonts);

        zoom = new Combobox<>();
        zoom.addItem("Region");
        zoom.addItem("Departement");
        zoom.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selected = (String) zoom.getSelectedItem();
                if ("region".equals(selected)) {
                    granularitéRegion();
                } else if ("departement".equals(selected)) {
                    granularitéDepartement();
                }
            }
        });

        add(titre); // Ajout du titre à la ligne 1
        add(zoom); // Ajout du JComboBox à la ligne 2
    }

    public void granularitéRegion() {
        // Action à effectuer pour la granularité "region"
        System.out.println("Granularité définie sur région");
    }

    public void granularitéDepartement() {
        // Action à effectuer pour la granularité "departement"
        System.out.println("Granularité définie sur département");
    }
}
