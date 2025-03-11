package ressource;

import java.awt.*;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import fr.univrennes.istic.l2gen.visustats.*;

public class InterfaceR extends JPanel{

    private PanelRecherche panelRecherche;
    private PanelTypeGraphique panelTypeGraphique;

    /**
     * Regrouper les Panels pour créer un application
     */
    public InterfaceR() {
        Color resultBackground = new Color(107, 114, 142);
        Color background = new Color(80, 87, 122);
        Color components = new Color(71, 78, 104);

        JFrame frame = new JFrame("Application Musée");
        frame.setLayout(null);

        // Créer les panneaux

        JPanel panelG = new JPanel();
        JPanel panelD = new JPanel();
        JPanel panelRapport = new JPanel();

        // Faire en sorte que les elements du panel gauche se supperposent
        //panelG.setLayout();

        //Spécifier la position et la taille du JPanel

        panelG.setBounds(0,0,360,720);  
        panelD.setBounds(360,0,720,720);

        //Spécifier la couleur d'arrière-plan du JPanel

        panelG.setBackground(background);
        panelD.setBackground(resultBackground);

        panelRecherche = new PanelRecherche();
        panelG.add(panelRecherche);

        // Composants panel type graphique 

        panelTypeGraphique = new PanelTypeGraphique();

        panelG.add(panelTypeGraphique);

        //panelG.add(Box.createVerticalStrut(10));

        // Composants panel rapport 

        panelRapport = new Rapport();
        panelG.add(panelRapport);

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

    /**
     * Lancement de l'application  
     * */ 
    public static void main(String[] args) {
        new InterfaceR();
    }
    
}
