package ressource;

import java.awt.Dimension;
import java.awt.GridLayout;

import javax.swing.*;

public class PanelRecherche extends JPanel{
    private JComboBox<String> musees;
    private JComboBox<String> departementsComboBox;
    private JComboBox<String> regionsComboBox;
    private JButton basculerGraphiqueButton;
    private JButton inspecterButton;
    private JButton retraiterButton;

    /**
     * Création du panel de recherche 
     */
    public PanelRecherche(){
        musees = new JComboBox<>(new String[]{"Musée1", "Musée2"});
        departementsComboBox = new JComboBox<>(new String[]{"Département1", "Département2"});
        regionsComboBox = new JComboBox<>(new String[]{"Région1", "Région2"});
        basculerGraphiqueButton = new JButton("Basculer");
        inspecterButton = new JButton("Inspecter");
        retraiterButton = new JButton("Retraitement");

        setLayout(new GridLayout(5, 3, 0, 0));
        setPreferredSize(new Dimension(360,150));

        add(new JLabel("Recherche musée"));
        add(musees);
        add(new JLabel("Départements"));
        add(departementsComboBox);
        add(new JLabel("Région"));
        add(regionsComboBox);
        add(basculerGraphiqueButton);
        add(inspecterButton);
        add(retraiterButton);
    }

}
