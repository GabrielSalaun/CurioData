package ressource;

import java.util.ArrayList;
import java.util.List;
import java.awt.GridLayout;
import javax.swing.*;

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
        domaineThematiques = new ArrayList<>();
        departements = new ArrayList<>();
        regions = new ArrayList<>();
        typeGraphique = new ArrayList<>();

        reset();

        setLayout(new GridLayout(4,1,0,0));

        descriptionDT = new JLabel();
        actualiseDT();

        descriptionDepart = new JLabel();
        actualiseDepart();

        descriptionReg = new JLabel();
        actualiseRegion();

        descriptionTypeGraphique = new JLabel();
        actualiseTypeGraphique();

        add(descriptionDT);
        add(descriptionDepart);
        add(descriptionReg);
        add(descriptionTypeGraphique);

    }

    public void reset(){
        domaineThematiques.clear();
        domaineThematiques.add("Domaines thématiques : ");

        departements.clear();
        departements.add("Départements : ");

        regions.clear();
        regions.add("Régions : ");

        typeGraphique.clear();
        typeGraphique.add("Type graphique");
    }

    public void actualiseDT(){
        StringBuilder line = new StringBuilder("");
        for(int i = 0; i < domaineThematiques.size(); i++){
            line.append(domaineThematiques.get(i));
        }
        descriptionDT.setText(line.toString());
    }

    public void actualiseDepart(){
        StringBuilder line = new StringBuilder();
        for(int i = 0; i < departements.size(); i++){
            line.append(departements.get(i));
        }
        descriptionDepart.setText(line.toString());
    }

    public void actualiseRegion(){
        StringBuilder line = new StringBuilder();
        for(int i = 0; i < regions.size(); i++){
            line.append(regions.get(i));
        }
        descriptionDepart.setText(line.toString());
    }

    public void actualiseTypeGraphique(){
        StringBuilder line = new StringBuilder();
        for(int i = 0; i < typeGraphique.size(); i++){
            line.append(typeGraphique.get(i));
        }
        descriptionTypeGraphique.setText(line.toString());
    }

}
