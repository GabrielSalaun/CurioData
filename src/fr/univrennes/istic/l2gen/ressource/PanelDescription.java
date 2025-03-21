package src.fr.univrennes.istic.l2gen.ressource;

import java.util.ArrayList;
import java.util.List;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import javax.swing.*;

import fr.univrennes.istic.l2gen.visustats.DiagType;

public class PanelDescription extends JPanel{
    private List<String> domaineThematiques;
    private List<String> regions;
    private List<String> departements;
    private List<String> typeGraphique;
    private JLabel descriptionDT;
    private JLabel descriptionDepart;
    private JLabel descriptionReg;
    private JLabel descriptionTypeGraphique;

    public PanelDescription(){
        setLayout(new GridLayout(5,1,0,0));
        setPreferredSize(new Dimension(360, 250));

        setBackground(new Color(71, 78, 104));
        JLabel titre = new JLabel( "Description : ", JLabel.CENTER);
        titre.setForeground(Color.WHITE);
        add(titre);
        setBackground(new Color(71, 78, 104));
       
        add(titre);
        contenuPanelDescription();
    }


    public void contenuPanelDescription(){
        domaineThematiques = new ArrayList<>();
        departements = new ArrayList<>();
        regions = new ArrayList<>();
        typeGraphique = new ArrayList<>();
        reset();
        
        descriptionDT = new JLabel();
        descriptionDT.setForeground(Color.WHITE); // Couleur du texte
        actualiseDT();

        descriptionDepart = new JLabel();
        descriptionDepart.setForeground(Color.WHITE); // Couleur du texte
        actualiseDepart();

        descriptionReg = new JLabel();
        descriptionReg.setForeground(Color.WHITE); // Couleur du texte
        actualiseRegion();

        descriptionTypeGraphique = new JLabel();
        descriptionTypeGraphique.setForeground(Color.WHITE); // Couleur du texte
        actualiseTypeGraphique();

        add(descriptionDT);
        add(descriptionDepart);
        add(descriptionReg);
        add(descriptionTypeGraphique);


    }

    public void reset(){
        domaineThematiques.clear();
        domaineThematiques.add("Domaine thématique : ");

        departements.clear();
        departements.add("Département : ");

        regions.clear();
        regions.add("Région : ");

        typeGraphique.clear();
        typeGraphique.add("Type graphique : ");
    }

    public void changeTypeGraphique(String s){
        typeGraphique.clear();
        typeGraphique.add("Type graphique : ");
        typeGraphique.add(s);
        actualiseTypeGraphique();
    }

    public void actualiseDT(){
        StringBuilder line = new StringBuilder("");
        line.append(domaineThematiques.get(0));
        for(int i = 1; i < domaineThematiques.size(); i++){
            if(i == domaineThematiques.size()-1){
                line.append(domaineThematiques.get(i));
            }else{
                line.append(domaineThematiques.get(i) + " , ");
            }
            
        }
        descriptionDT.setText(line.toString());
    }

    public void actualiseDepart(){
        StringBuilder line = new StringBuilder();
        line.append(departements.get(0));
        for(int i = 1; i < departements.size(); i++){
            if(i == departements.size()-1){
                line.append(departements.get(i));
            }else{
                line.append(departements.get(i) + " , ");
            }
            
        }
        descriptionDepart.setText(line.toString());
    }

    public void actualiseRegion(){
        StringBuilder line = new StringBuilder();
        line.append(regions.get(0));
        for(int i = 1; i < regions.size(); i++){
            if(i == regions.size()-1){
                line.append(regions.get(i));
            }else{
                line.append(regions.get(i) + " , ");    
            }
            
        }
        descriptionReg.setText(line.toString());
    }

    public void actualiseTypeGraphique(){
        StringBuilder line = new StringBuilder();
        for(int i = 0; i < typeGraphique.size(); i++){
            line.append(typeGraphique.get(i));
        }
        descriptionTypeGraphique.setText(line.toString());
    }
    /**
     * Verifier qu'un élément a ajout dans la description n'est pas déja présent
     * 
     * @param l une {@code List<String>} qui correspond aux données
     * @param s une {@code String} qui doit être comparé a la liste l
     * @return revoit {@code boolean}, true si l'élément n'est pas dans la liste, sinon false
     */
    public boolean verificationDupli(List<String> l, String s){
        for(int i = 0; i < l.size(); i++){
            if(l.get(i).equals(s)){
                return false;
            }
        }
        return true;
    }

    /**
     * Ajouter des éléments de type graphique a la description
     */
    public void ajoutTypeGraphique(){

        DiagType tGraphique = PanelTypeGraphique.typeDiagramme;
        if(tGraphique.equals(DiagType.DIAGCAMEMBERTS)){
            changeTypeGraphique("Diagramme Cammembert");
        }else if(tGraphique.equals(DiagType.DIAGBARRES)){
            changeTypeGraphique("Diagramme Horizontal");
        }else if(tGraphique.equals(DiagType.DIAGCOLONNES)) {
            changeTypeGraphique("Diagramme Vertical");
        }
    }

    /**
     * Ajout des domaines de thematique selectionnés par l'utilisateur a la description
     * @param s
     */
    public void ajoutDomaineThematique(String s){
        boolean b = verificationDupli(domaineThematiques, s);

        if(b){
            domaineThematiques.add(s);
            actualiseDT();
        }
    }

    /**
     * Ajout des Départements  selectionnées par l'utilisateur a la description
     * @param s
     */
    public void ajoutDepartement(String s){
        boolean b = verificationDupli(departements, s);

        if(b){
            departements.add(s);
            actualiseDepart();
        }
    }

    /**
     * Ajout des Regions selectionnées par l'utilisateur a la description
     * @param s
     */
    public void ajoutRegion(String s){
        boolean b = verificationDupli(regions, s);

        if(b){
            regions.add(s);
            actualiseRegion();
        }
    }

}
