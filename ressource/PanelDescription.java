package ressource;

import java.util.ArrayList;
import java.util.List;

import javax.swing.*;

public class PanelDescription extends JPanel{
    private List<String> domaineThematiques;
    private List<String> regions;
    private List<String> departements;
    private List<String> typeGraphique;

    public PanelDescription(){
        domaineThematiques = new ArrayList<>();
        departements = new ArrayList<>();
        regions = new ArrayList<>();
        typeGraphique = new ArrayList<>();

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
}
