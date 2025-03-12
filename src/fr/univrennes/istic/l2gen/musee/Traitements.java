package src.fr.univrennes.istic.l2gen.musee;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;

public class Traitements {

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
        while (elements.hasNext()){
            JsonNode museeNode = elements.next();
            Musee musee = new Musee();

            musee.identifiant = museeNode.get("identifiant").asText();
            musee.nomOfficiel = museeNode.get("nom_officiel").asText();
            musee.adresse = museeNode.get("adresse").asText();
            musee.ville = museeNode.get("ville").asText();
            musee.departement = museeNode.get("departement").asText();
            musee.region = museeNode.get("region").asText();
            musee.codePostal = museeNode.get("code_postal").asText();
            musee.url = museeNode.get("url").asText();
            musee.telephone = museeNode.get("telephone").asText();

            // Domaine thématique : concaténer les valeurs de la liste en une seule chaîne
            musee.domaineThematique = String.join(",",
            (Iterable<String>) () -> museeNode.get("domaine_thematique").elements()
            .forEachRemaining(node -> node.asText())
            );  

            musee.histoire = museeNode.get("histoire").asText();
            musee.atout = museeNode.get("atout").asText();
            musee.themes = museeNode.get("themes").asText();
            musee.interet = museeNode.get("interet").asText();

            JsonNode coordonneesNode = museeNode.get("coordonnees");
            musee.longitude = coordonneesNode.get("lon").asDouble();
            musee.latitude = coordonneesNode.get("lat").asDouble();

            musees.add(musee);
        }

        return musees;
    }
}