package ressource;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;

public class PanelRecherche extends JPanel{
    private List<String> listThem;
    private List<String> listDepartements;
    private List<String> listRegions;
    private JComboBox<String> domaineThematique;
    private JComboBox<String> departements;
    private JComboBox<String> regions;
    private JButton basculerGraphiqueButton;
    private JButton inspecterButton;
    private JButton retraiterButton;

    /**
     * Création du panel de recherche 
     */
    public PanelRecherche(){

        //Initialisation du tableau de thématiques
        listThem = new ArrayList<>();
        listDepartements = new ArrayList<>();
        listRegions = new ArrayList<>();

        domaineThematique = new JComboBox<>();
        departements = new JComboBox<>();
        regions = new JComboBox<>();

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
        add(departements);

        JLabel region = new JLabel("Région", JLabel.CENTER);
        region.setForeground(Color.WHITE);
        add(region);
        add(regions);
        add(basculerGraphiqueButton);
        add(inspecterButton);
        add(retraiterButton);
    }

    /**
     * Actualisation des éléments de la Jcombox de domaine thématique
     * 
     */
    public void initialiseJcomboxThematiques(){
        
        for(int i = 0; i < listThem.size(); i++){
            domaineThematique.addItem(listThem.get(i));
        }
    }

    /**
     * Actualisation des éléments de la Jcombox departements avec les données 
     * 
     */
    public void initialiseJcomboxDepartements(){

        for(int i = 0 ; i< listDepartements.size(); i++){
            departements.addItem(listDepartements.get(i));
        }

    }

    /**
     * Actualisation des éléments de la JCombox regions avec les données 
     * 
     */
    public void initialiseJcomboxRegions(){

        for(int i = 0; i < listRegions.size(); i++){
            regions.addItem(listRegions.get(i));
        }
    }

    public void actualiseJcombobox(){
        initialiseJcomboxThematiques();
        initialiseJcomboxDepartements();
        initialiseJcomboxRegions();
    }

    public void setThem(List<String> d){
        listThem = d;
    }

    public void setDepartements(List<String> d){
        listDepartements = d;
    }

    public void setRegions(List<String> d){
        listRegions = d;
    }
}
