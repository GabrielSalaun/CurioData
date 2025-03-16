package src.fr.univrennes.istic.l2gen.musee;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * Classe permettant de télécharger un fichier JSON depuis une URL predéfinie.
 * Le fichier est ensuite enregistré localement.
 */
public class Importation {

    /**
     * URL du fichier JSON à télécharger
     * Nom du fichier JSON enregistré localement
     */
    private static final String URL_JSON = "https://www.data.gouv.fr/fr/datasets/r/a5c5d76e-979a-4073-ba0d-0844bb3c1398";
    private static final String FICHIER_JSON = "musees.json";

    /**
     * prepare un client HTTP pour télécharger le fichier JSON
     * crée une requête HTTP 
     * envoie la requête et récupère la réponse
     * ecrit le contenu de la réponse dans un fichier local
     * 
     */
    public static void telechargerJSON() {
        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder().uri(URI.create(URL_JSON)).build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            Files.write(Paths.get(FICHIER_JSON), response.body().getBytes());
            System.out.println("Fichier JSON téléchargé !");
        } catch (IOException e) {
            System.out.println("Erreur lors du téléchargement du JSON.");
            e.printStackTrace();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // ordonne l'interruption du thread car l'exception est levée par un thread
            System.out.println("Le téléchargement du JSON a été interrompu.");
            e.printStackTrace();
        }
    }


}

    

