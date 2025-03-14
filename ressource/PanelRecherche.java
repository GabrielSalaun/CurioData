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

        recuperationDonnees();
        supprimerMultiplesThematiques();
        listThem = suppressionDoublons(listThem);
        listDepartements = suppressionDoublons(listDepartements);
        listRegions = suppressionDoublons(listRegions);

        //Initialisations des composants de recheche
        domaineThematique = initialiseJcomboxThematiques();
        domaineThematique.setEditable(true);
        departements = initialiseJcomboxDepartements();
        regions = initialiseJcomboxRegions();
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
     * Création de la Jcombox de domaine thématique et ajout des élements de la base de donnée
     * 
     * @return {@code Jcombobox} avec les données 
     */
    public JComboBox<String> initialiseJcomboxThematiques(){
        domaineThematique = new JComboBox<>();
        
        for(int i = 0; i < listThem.size(); i++){
            domaineThematique.addItem(listThem.get(i));
        }

        return domaineThematique;
    }

    /**
     * Initialisation de la Jcombox departements avec les données 
     * 
     * @return {@code JCombobox} avec les données
     */
    public JComboBox<String> initialiseJcomboxDepartements(){
        departements = new JComboBox<>();

        for(int i = 0 ; i< listDepartements.size(); i++){
            departements.addItem(listDepartements.get(i));
        }

        return departements;
    }

    /**
     * Initialisation de la JCombox regions avec les données 
     * 
     * @return {@code JCombobox} avec les données
     */
    public JComboBox<String> initialiseJcomboxRegions(){
        regions = new JComboBox<>();

        for(int i = 0; i < listRegions.size(); i++){
            regions.addItem(listRegions.get(i));
        }

        return regions;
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
                listDepartements.add(elements[1]);
                listRegions.add(elements[2]);
            }

        }catch(IOException e){
            e.printStackTrace();
        }
    }

    /**
     * Suppression de doublons dans une liste de {@code String}
     * 
     * @param list Liste de string avec doublons
     * @return Liste de String sans doublons
     */
    public List<String> suppressionDoublons(List<String> list){
        List<String> listSansDoublons = new ArrayList<>();
        listSansDoublons.add(list.get(0));
        boolean dejaDansLaListe;

        for(int i = 0; i < list.size(); i++){
            dejaDansLaListe = false;
            for(int j = 0 ; j < listSansDoublons.size(); j++){
                if (list.get(i).equals(listSansDoublons.get(j))) {
                    dejaDansLaListe = true;
                }
            }

            if (!dejaDansLaListe) {
                listSansDoublons.add(list.get(i));
            }
        }

        return listSansDoublons;
    }

    /**
     * Supprimer les multiples thématiques
     * (Cette méthode fonctionne seule, si elle ne correspond pas aux attentes ils suffit de la supprimer ainsi que son appel)
     */
    public void supprimerMultiplesThematiques(){
        List<String> listSansMltTh = new ArrayList<>();
        String t;
        String[] tabThem;
        int size = listThem.size();
        for(int i = 0; i < size; i++){
            t = listThem.get(i);
            tabThem = t.split(",");
            if(tabThem.length != 0){
                for(int j = 0 ; j < tabThem.length; j++){
                    listSansMltTh.add(tabThem[j]);
                }
            }
        }
        listThem = listSansMltTh;
    }


}
