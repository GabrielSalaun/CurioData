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

        // Créer les panneaux

        JPanel panelG = new JPanel();
        JPanel panelD = new JPanel();
        JPanel panelTopGauche = new JPanel(new GridLayout(5, 3, 0, 0)); 

        // Panel type graphique 

         // Panel Rapport 

        JPanel panelRapport = new JPanel();

        
        JPanel panelTypeGraphique = new JPanel();

        //Spécifier la position et la taille du JPanel

        panelG.setBounds(0,0,360,720);  
        panelD.setBounds(360,0,720,720);
        panelTopGauche.setBounds(0,0,360,360);

        //Spécifier la couleur d'arrière-plan du JPanel

        panelG.setBackground(Color.lightGray);
        panelD.setBackground(Color.PINK);

        // Créer les composants

        JComboBox<String> musees = new JComboBox<>(new String[]{"Musée1", "Musée2"});
        JComboBox<String> departementsComboBox = new JComboBox<>(new String[]{"Département1", "Département2"});
        JComboBox<String> regionsComboBox = new JComboBox<>(new String[]{"Région1", "Région2"});
        JComboBox<String> typeGraphiqueComboBox = new JComboBox<>(new String[]{"Type1", "Type2"});
        JButton basculerGraphiqueButton = new JButton("Basculer");
        JButton inspecterButton = new JButton("Inspecter");
        JButton retraiterButton = new JButton("Retraitement");

        // Panel Top gauche 

        panelTopGauche.add(new JLabel("Recherche musée"));
        panelTopGauche.add(musees);
        panelTopGauche.add(new JLabel("Départements"));
        panelTopGauche.add(departementsComboBox);
        panelTopGauche.add(new JLabel("Région"));
        panelTopGauche.add(regionsComboBox);
        panelTopGauche.add(basculerGraphiqueButton);
        panelTopGauche.add(inspecterButton);
        panelTopGauche.add(retraiterButton);

        panelG.add(panelTopGauche);

        // Composants panel type graphique 
        // Camembert / faisseau horizontal / faisseau vertical 
        JButton camembert = new JButton();
        JButton fHorizontal = new JButton();
        JButton fVertical = new JButton();

        panelTypeGraphique.add(new JLabel("Type graphique :"));
        panelTypeGraphique.add(camembert);
        panelTypeGraphique.add(fHorizontal);
        panelTypeGraphique.add(fVertical);

        panelG.add(panelTypeGraphique);

        // Ajouter les composants au frame

        frame.add(panelD);
        frame.add(panelG);

        // Ajouter un panneau central pour le résultat

        panelD.add(new JLabel("Résultat"), BorderLayout.CENTER);

        // Ajouter les panneaux au frame

        frame.add(panelG, BorderLayout.WEST);
        frame.add(panelD, BorderLayout.CENTER);

        // Configurer et afficher le frame

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1080, 720);
        frame.setVisible(true);
    }

    
}
