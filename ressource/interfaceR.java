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
        frame.setLayout(null);

        //Créer le JPanel
        JPanel panelG = new JPanel();
        JPanel panelD = new JPanel();

        //Spécifier la position et la taille du JPanel
        panelD.setBounds(0,0,360,720);  
        panelG.setBounds(360,0,720,720);

        //Spécifier la couleur d'arrière-plan du JPanel
        panelG.setBackground(Color.lightGray);
        panelD.setBackground(Color.PINK);

        // Créer les composants
        JComboBox<String> cb = new JComboBox<>(new String[] {"Musée1", "Musée2", "Musée3", "Musée4", "Musée5"});
        JComboBox<String> departementsComboBox = new JComboBox<>(new String[]{"Département1", "Département2"});
        JComboBox<String> regionsComboBox = new JComboBox<>(new String[]{"Région1", "Région2"});
        JComboBox<String> typeGraphiqueComboBox = new JComboBox<>(new String[]{"Type1", "Type2"});
        JButton basculerGraphiqueButton = new JButton("Basculer en type de graphique");
        JButton inspecterButton = new JButton("Inspecter");
        JButton retraiterButton = new JButton("Retraitement");

        // Panel Top gauche 
        JPanel panelTopGauche = new JPanel();

        // Panel type graphique 
        JPanel panelTypeGraphique = new JPanel();

        // Panel Rapport 
        Jpanel panelRapport = new JPanel();

        // Ajouter les composants au frame
        frame.add(panelD);
        frame.add(panelG);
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
