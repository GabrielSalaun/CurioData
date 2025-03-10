package ressource;

import java.awt.*;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.JLabel;
import javax.swing.JPanel;

import fr.univrennes.istic.l2gen.visustats.*;

public class interfaceR {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Application Musée");

        // Set data in the drop-down list
        String[] langs = {"Musée1", "Musée2", "Musée3", "Musée4", "Musée5"};
        // Créer une liste déroulante
        JComboBox<String> cb = new JComboBox<>(langs);

        // Créer les autres composants
        JComboBox<String> departementsComboBox = new JComboBox<>(new String[]{"Département1", "Département2"});
        JComboBox<String> regionsComboBox = new JComboBox<>(new String[]{"Région1", "Région2"});
        JComboBox<String> typeGraphiqueComboBox = new JComboBox<>(new String[]{"Type1", "Type2"});
        JButton basculerGraphiqueButton = new JButton("Basculer en type de graphique");
        JButton inspecterButton = new JButton("Inspecter");
        JButton retraiterButton = new JButton("Retraitement");

        // Configurer le layout
        frame.setLayout(new GridLayout(12, 1)); // Ajusté pour accueillir tous les composants

        // Ajouter les composants au frame
        frame.add(new JLabel("Recherche musée (Saisi de mot ou JComboBox)"));
        frame.add(cb);
        frame.add(new JLabel("Départements"));
        frame.add(departementsComboBox);
        frame.add(new JLabel("Région"));
        frame.add(regionsComboBox);
        frame.add(new JLabel("Type de graphique"));
        frame.add(typeGraphiqueComboBox);
        frame.add(basculerGraphiqueButton);
        frame.add(inspecterButton);
        frame.add(retraiterButton);

        // Boite type graphique 

        

        // Ajouter un panneau central pour le résultat
        JPanel panneauCentral = new JPanel();
        panneauCentral.setLayout(new BorderLayout());
        panneauCentral.add(new JLabel("Résultat"), BorderLayout.CENTER);
        frame.add(panneauCentral);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1080, 720);
        frame.setVisible(true);
    }

    
}
