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

        // Créer les panneaux

        JPanel panelG = new JPanel(new GridLayout(9, 1, 5, 5)); // GridLayout pour organiser les composants
        JPanel panelD = new JPanel(new BorderLayout());

        // Spécifier la position et la taille des JPanels

        panelG.setPreferredSize(new Dimension(300, 720));
        panelD.setPreferredSize(new Dimension(780, 720));

        // Spécifier la couleur d'arrière-plan des JPanels

        panelG.setBackground(Color.LIGHT_GRAY);
        panelD.setBackground(Color.PINK);

        // Créer les composants

        JComboBox<String> musees = new JComboBox<>(new String[]{"Musée1", "Musée2", "Musée3", "Musée4", "Musée5"});
        JComboBox<String> departementsComboBox = new JComboBox<>(new String[]{"Département1", "Département2"});
        JComboBox<String> regionsComboBox = new JComboBox<>(new String[]{"Région1", "Région2"});
        JComboBox<String> typeGraphiqueComboBox = new JComboBox<>(new String[]{"Type1", "Type2"});
        JButton basculerGraphiqueButton = new JButton("Basculer en type de graphique");
        JButton inspecterButton = new JButton("Inspecter");
        JButton retraiterButton = new JButton("Retraitement");

        // Ajouter les composants au panelG

        panelG.add(new JLabel("Recherche musée"));
        panelG.add(musees);
        panelG.add(new JLabel("Départements"));
        panelG.add(departementsComboBox);
        panelG.add(new JLabel("Région"));
        panelG.add(regionsComboBox);
        panelG.add(new JLabel("Type de graphique"));
        panelG.add(typeGraphiqueComboBox);
        panelG.add(basculerGraphiqueButton);
        panelG.add(inspecterButton);
        panelG.add(retraiterButton);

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
