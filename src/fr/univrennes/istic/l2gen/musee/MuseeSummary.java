package musee;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;

public class MuseeSummary {

    public static class Musee {
        public String identifiant;
        public String nomOfficiel;
        public String adresse;
        public String ville;
        public String departement;
        public String region;
        public String codePostal;
        public String url;
        public String telephone;
        public String domaineThematique;
        public String histoire;
        public String atout;
        public String themes;
        public String interet;
        public double longitude;
        public double latitude;

        @Override
        public String toString(){
            return "Identifiant: " + identifiant + "\n" +
                    "Nom officiel: " + nomOfficiel + "\n" +
                    "Adresse: " + adresse + "\n" +
                    "Ville: " + ville + "\n" +
                    "Département: " + departement + "\n" +
                    "Région: " + region + "\n" +
                    "Code postal: " + codePostal + "\n" +
                    "URL: " + url + "\n" +
                    "Téléphone: " + telephone + "\n" +
                    "Domaine thématique: " + domaineThematique + "\n" +
                    "Histoire: " + histoire + "\n" +
                    "Atout: " + atout + "\n" +
                    "Thèmes: " + themes + "\n" +
                    "Intérêt: " + interet + "\n" +
                    "Coordonnées: [" + longitude + ", " + latitude + "]";   
        }
    }

    public static List<Musee> resumerInformations (String jsonData) throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        JsonNode rootNode = objectMapper.readTree(jsonData);

        List<Musee> musees = new ArrayList<>();

        Iterator<JsonNode> elements = rootNode.elements();
        while (elements.hasNext())
    }
}