package src.fr.univrennes.istic.l2gen.musee;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * Classe {@code Importation}.
 * Cette classe permet de télécharger un fichier JSON depuis une URL prédéfinie
 * et de l'enregistrer localement. Elle utilise les fonctionnalités de Java pour
 * effectuer des requêtes HTTP et gérer les fichiers.
 */
public class Importation {

    //URL du fichier JSON à télécharger.
    
    private static final String URL_JSON = "https://data.culture.gouv.fr/api/explore/v2.1/catalog/datasets/musees-de-france-base-museofile/exports/json";

    
    //Nom du fichier JSON enregistré localement.
    
    private static final String FICHIER_JSON = "musees.json";

    /**
     * Télécharge un fichier JSON depuis une URL prédéfinie et l'enregistre localement.
     * Cette méthode prépare un client HTTP pour télécharger le fichier JSON, crée
     * une requête HTTP, envoie la requête et récupère la réponse, puis écrit le
     * contenu de la réponse dans un fichier local.
     *
     * @throws IOException Si une erreur d'entrée/sortie se produit lors de l'écriture du fichier.
     * @throws InterruptedException Si le thread est interrompu pendant le téléchargement.
     */
    public static void telechargerJSON(String url, String fichier) {
        try {

            HttpClient client = HttpClient.newHttpClient(); // Crée un client HTTP.
            HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).build(); // Crée une requête HTTP.
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString()); // Envoie la requête et récupère la réponse.

            Files.write(Paths.get(fichier), response.body().getBytes()); // Écrit le contenu de la réponse dans un fichier local.
            System.out.println("Fichier JSON téléchargé !");
        } catch (IOException e) {           // Gère les exceptions d'entrée/sortie.
            System.out.println("Erreur lors du téléchargement du JSON.");
            e.printStackTrace();
        } catch (InterruptedException e) { // Gère les exceptions d'interruption.
            Thread.currentThread().interrupt(); // Ordonne l'interruption du thread car l'exception est levée par un thread.
            System.out.println("Le téléchargement du JSON a été interrompu.");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        telechargerJSON(URL_JSON, FICHIER_JSON);
    }


}
