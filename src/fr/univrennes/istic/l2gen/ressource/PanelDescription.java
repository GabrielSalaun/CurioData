package src.fr.univrennes.istic.l2gen.ressource;

import java.util.ArrayList;
import java.util.List;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import javax.swing.*;

import fr.univrennes.istic.l2gen.visustats.DiagType;

public class PanelDescription extends JPanel{
    private List<String> domaineThematiques; //Liste contenant les domaines thematiques selectionnés par l'utilisateur
    private List<String> regions; // Liste contenant les regions selectionnées
    private List<String> departements; //Liste contenant les départements selectionnées 
    private List<String> typeGraphique; // Liste contenant le type Graphique selectionné
    private JLabel descriptionDT; // JLabel affichant la liste domaine thematique
    private JLabel descriptionDepart; // Jlabel affichant la liste departements
    private JLabel descriptionReg; // JLabel affichant la liste regions 
    private JLabel descriptionTypeGraphique; // Jlabel affichant les types graphique 

    /**
     * Création de l'object PanelDescription, avec es attributs primaire 
     */
    public PanelDescription(){
        setLayout(new GridLayout(5,1,0,0)); //Création d'une grille de 5 lignes avec 1 colonne 
        setPreferredSize(new Dimension(360, 250)); //Dimensions de l'objet PanelDescription

        setBackground(new Color(71, 78, 104)); //Couleur de fond 
        JLabel titre = new JLabel( "Description : ", JLabel.CENTER); //JLabel titre au centre 
        titre.setForeground(Color.WHITE);
        add(titre); // Ajout du titre a la ligne 1 
       
        contenuPanelDescription(); // Lancement de la méthode d'initialisation des listes de stockages des données selectionnées par l'utilisateur
    }


    /**
     * Création des listes contenant les données 
     */
    public void contenuPanelDescription(){
        //Initialisation des listes
        domaineThematiques = new ArrayList<>();
        departements = new ArrayList<>();
        regions = new ArrayList<>();
        typeGraphique = new ArrayList<>();
        //Reset des listes pour ajouter le titre de chaque liste en élément 0
        reset();
        
        //Initialisation des JLabel
        //Actualisation des JLabel pour afficher l'éléments 0 des listes, qui sont les titres de celles-ci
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

        //Ajouter les JLabel au PanelDescription
        add(descriptionDT); // Ligne 2
        add(descriptionDepart); // Ligne 3
        add(descriptionReg); // Ligne 4
        add(descriptionTypeGraphique); // Ligne 5


    }

    /**
     * Remise a 0 des éléments selectionnés, en gardant les titres 
     * 
     */
    public void reset(){
        domaineThematiques.clear(); // Enlever tous les élements de la liste 
        domaineThematiques.add("Domaine thématique : "); // Ajout du titre de celle-ci en tant que premier élément

        departements.clear(); // Enlever tous les élements de la liste 
        departements.add("Département : "); // Ajout du titre de celle-ci en tant que premier element

        regions.clear();// Enlever tous les élements de la liste 
        regions.add("Région : ");// Ajout du titre de celle-ci en tant que premier element

        typeGraphique.clear();// Enlever tous les élements de la liste 
        typeGraphique.add("Type graphique : ");// Ajout du titre de celle-ci en tant que premier element
    }

    /**
     * Changer le type graphique selectionné
     * @param s Une {@code String} qui correspond au nouveau type graphique selectionné
     */
    public void changeTypeGraphique(String s){
        typeGraphique.clear(); // Enlever tous les éléments de la lite
        typeGraphique.add("Type graphique : "); // Ajout du titre de celle-ci
        typeGraphique.add(s); // Ajouter le nouveau choix utilisateur en scond élément
        actualiseTypeGraphique(); // Actualiser le type graphique, pour afficher le changement 
    }

    /**
     * Actualiser le Domaine thématique
     */
    public void actualiseDT(){
        StringBuilder line = new StringBuilder(""); // Création d'un String Builder, dans le but de stocker tous les éléments de la liste domaineThematique
        line.append(domaineThematiques.get(0)); // Ajout de la liste domaine thématique du titre
        for(int i = 1; i < domaineThematiques.size(); i++){
            if(i == domaineThematiques.size()-1){
                line.append(domaineThematiques.get(i)); // Si dernier element, l'ajouter sans virgule
            }else{
                line.append(domaineThematiques.get(i) + " , "); // sinon, ajouter avec une virgule
            }
            
        }
        descriptionDT.setText(line.toString()); // Ajout de l'attribut line, dans le JLabel Domaine thématique 
    }

    /**
     * Actualiser la le departement
     */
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
                return false; // Si l'élément est présent dans la liste, alors renvoyer faux 
            }
        }
        return true; // Sinon vrai
    }

    /**
     * Ajouter des éléments de type graphique a la description
     */
    public void ajoutTypeGraphique(){

        DiagType tGraphique = PanelTypeGraphique.typeDiagramme; // Recuperation attribut statique, enum TypeDiagrame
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
     * @param s Element a ajouter
     */
    public void ajoutDomaineThematique(String s){
        boolean b = verificationDupli(domaineThematiques, s); // Verification Duplication

        if(b){
            domaineThematiques.add(s); // Ajouter element a la liste domaine thématique
            actualiseDT(); // Synchroniser la liste avec le JLabel
        }
    }

    /**
     * Ajout des Départements  selectionnées par l'utilisateur a la description
     * @param s Element a ajouter
     */
    public void ajoutDepartement(String s){
        boolean b = verificationDupli(departements, s); //Verification duplication d'élément 

        if(b){
            departements.add(s); // Ajouter element a la liste departements
            actualiseDepart(); // Synchroniser la liste avec le JLabel
        }
    }

    /**
     * Ajout des Regions selectionnées par l'utilisateur a la description
     * @param s
     */
    public void ajoutRegion(String s){
        boolean b = verificationDupli(regions, s); //Verification duplication d'élément 

        if(b){
            regions.add(s); // Ajouter element a la liste departements
            actualiseRegion(); // Synchroniser la liste avec le JLabel
        }
    }

}
