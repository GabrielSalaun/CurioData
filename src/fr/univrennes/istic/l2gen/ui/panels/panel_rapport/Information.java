package src.fr.univrennes.istic.l2gen.ui.panels.panel_rapport;

import src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelDescription;

public class Information{

    public String information(){
        StringBuilder sb = new StringBuilder();
        sb.append("Date de création : " + date());
        sb.append("\n");
        sb.append("Granularité : "+ granularitée());
        sb.append("\n");
        sb.append("critères : " + critères());
        return sb.toString();
     
    }



    public static String date(){
        return java.time.LocalDateTime.now().toString();
    }

    public static String granularitée(){
        if(PanelDescription.getDepartementsSelectionnees() == null && PanelDescription.getRegionsSelectionnees()== null){
            return "aucune granularitée choisie";
        }
        else if(PanelDescription.getDepartementsSelectionnees() != null){
            return " departement";
        }
        else{
            return "region ";
        }
        
    }

    public static String critères(){
        StringBuilder sb = new StringBuilder();
        sb.append(PanelDescription.getRegionsSelectionnees());
        sb.append("\n");
        sb.append(PanelDescription.getDomainesSelectionnees());
        sb.append("\n");
        sb.append(PanelDescription.getDepartementsSelectionnees());

        return sb.toString();
    }

}
