package ressource;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;

import src.fr.univrennes.istic.l2gen.musee.Traitements;

public class PanelRecherche extends JPanel{
    private List<String> listThem;
    private List<String> departements;
    private List<String> regions;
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
        listThem = new ArrayList<>();
        departements = new ArrayList<>();
        regions = new ArrayList<>();

        recuperationDonnees();

        //Initialisations des composants de recheche
        domaineThematique = initialiseTableauThematiques();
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

    public JComboBox<String> initialiseTableauThematiques(){
        domaineThematique = new JComboBox<>();
        
        for(int i = 0; i < listThem.size(); i++){
            domaineThematique.addItem(listThem.get(i));
        }

        return domaineThematique;
    }

    /**
     * Recuperation des données du fichier csv pour les afficher sur l'application
     * 
     */
    public void recuperationDonnees(){
        //Utilisation de la classe traitement ppour recuperer le chamin absolue du fichier csv
        String cheminAbs = Traitements.getCheminAbsolue("data/musees.csv");

        try (BufferedReader reader = new BufferedReader(new FileReader(cheminAbs))){
            String line;

            //Passer la premiere ligne
            reader.readLine();

            while (((line = reader.readLine())) != null) {
                String[] elements = line.split(";");

                listThem.add(elements[0]);
                departements.add(elements[1]);
                regions.add(elements[2]);
            }

        }catch(IOException e){
            e.printStackTrace();
        }
    }

}
