package ressource;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;

public class PanelRecherche extends JPanel{
    private String[] tabThem;
    private JComboBox<String> domaineThematique;
    private JComboBox<String> departementsComboBox;
    private JComboBox<String> regionsComboBox;
    private JButton basculerGraphiqueButton;
    private JButton inspecterButton;
    private JButton retraiterButton;

    /**
     * Création du panel de recherche 
     */
    public PanelRecherche(){
        //Initialisation du tableau de thématiques
        initialiseTableauThématiques();

        //Initialisations des composants de recheche
        domaineThematique = new JComboBox<>(tabThem);
        domaineThematique.setEditable(true);
        departementsComboBox = new JComboBox<>(new String[]{"Département1", "Département2"});
        regionsComboBox = new JComboBox<>(new String[]{"Région1", "Région2"});
        basculerGraphiqueButton = new JButton("Basculer");
        inspecterButton = new JButton("Inspecter");
        retraiterButton = new JButton("Retraitement");

        setLayout(new GridLayout(5, 3, 0, 0));
        setPreferredSize(new Dimension(360,150));
        setBackground(new Color(71, 78, 104));

        JLabel rechercheMusee = new JLabel("Domaine Thématique", JLabel.CENTER);
        rechercheMusee.setForeground(Color.WHITE);
        add(rechercheMusee);
        add(domaineThematique);

        JLabel departement = new JLabel("Departements", JLabel.CENTER);
        departement.setForeground(Color.WHITE);
        add(departement);
        add(departementsComboBox);

        JLabel region = new JLabel("Région", JLabel.CENTER);
        region.setForeground(Color.WHITE);
        add(region);
        add(regionsComboBox);
        add(basculerGraphiqueButton);
        add(inspecterButton);
        add(retraiterButton);
    }

    public void initialiseTableauThématiques(){
        tabThem = new String[10];
        tabThem[0] = "Test";
        tabThem[1] = "test2";
    }

}
