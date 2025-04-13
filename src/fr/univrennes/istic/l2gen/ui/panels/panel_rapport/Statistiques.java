package src.fr.univrennes.istic.l2gen.ui.panels.panel_rapport;

import src.fr.univrennes.istic.l2gen.service.gestion.Traitements;
import java.util.List;
import java.util.ArrayList;
import java.time.Year;
import java.util.stream.Collectors;

public class Statistiques {

    private Traitements donnees ;

    public Statistiques(Traitements donnees) {
        this.donnees = donnees;
    }

    public Statistiques() {
        System.out.println(
            "Statistiques" + "\n" +
            "Nombre de musées : " + nbMusees() + "\n" +
            "Nombre de musées par domaine : " + nbMuseesParDomaine() + "\n" +
            "Musées par région : " + museesParRegion() + "\n" +
            "Musées par département : " + museesParDepartement() + "\n" +
            "Age moyen des musées : " + ageMoyenMusees()
        );
    }

    public int nbMusees(){
        return donnees.getMuseesSelectionnes().size();
    }

    public int nbMuseesParDomaine(){
        if(donnees.getMuseesSelectionnes().size() < 0 ) {
            return 0;
        }
        List<String> nbMusees = new ArrayList<>();
        for (String domaine : donnees.getDomaineThematique()) {
            long i = donnees.getMuseesSelectionnes().stream().filter(x -> x.getDomainesThematiques().contains(domaine)).count();
            if (i > 0) {
                nbMusees.add(domaine + " : " + i);
            }
        }
        return nbMusees.size();
    }

    public String  museesParRegion(){
        if(donnees.getMuseesSelectionnes().size() < 0 ) {
            return "Aucun musée sélectionné";
        }
        List<String> nbMusees = new ArrayList<>();
        for (String region : donnees.getRegions()) {
            long i = donnees.getMuseesSelectionnes().stream().filter(x -> x.getRegion().equals(region)).count();
            if (i > 0) {
                nbMusees.add(region + " : " + i);
            }
        }
        return nbMusees.toString();
    }

    public String museesParDepartement(){
        if(donnees.getMuseesSelectionnes().size() < 0 ) {
            return "Aucun musée sélectionné";
        }
        List<String> nbMusees = new ArrayList<>();
        for (String departement : donnees.getDepartements()) {
            long i = donnees.getMuseesSelectionnes().stream().filter(x -> x.getDepartement().equals(departement)).count();
            if (i > 0) {
                nbMusees.add(departement + " : " + i);
            }
        }
        return nbMusees.toString();
    }

    public int ageMoyenMusees(){
        int ageMoyen = 0;
        int anneActuelle = Year.now().getValue();
        for (String age : donnees.getMuseesSelectionnes().stream().map(x -> x.getAnneeDeCreation()).collect(Collectors.toSet())) {
            if (!age.equals("N/A"))
                ageMoyen += (anneActuelle - Integer.valueOf(age));
        }
        return (donnees.getMuseesSelectionnes().size() > 0 ? ageMoyen / donnees.getMuseesSelectionnes().size() : 0);
    }

}




