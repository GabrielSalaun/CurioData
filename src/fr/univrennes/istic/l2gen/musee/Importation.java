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
 * <p>
 * Cette classe permet de télécharger un fichier JSON depuis une URL prédéfinie
 * et de l'enregistrer localement. Elle utilise les fonctionnalités de Java pour
 * effectuer des requêtes HTTP et gérer les fichiers.
 * </p>
 * 
 * @autor Groupe A
 */
public class Importation {

    /**
     * Télécharge un fichier JSON.
     * <p>
     * Cette méthode télécharge un fichier JSON * depuis une URL prédéfinie et
     * l'enregistre dans le package. Pour cela la méthode prépare un client HTTP
     * pour télécharger le fichier JSON, crée une requête HTTP, envoie la requête et
     * récupère la réponse, puis écrit le contenu de la réponse dans un fichier
     * local.
     * </p>
     * 
     * @throws IOException          Si une erreur d'entrée/sortie se produit lors de
     *                              l'écriture du fichier.
     * @throws InterruptedException Si le thread est interrompu pendant le
     *                              téléchargement.
     */
    public static void telechargerJSON(String cheminFichierJson) {
        try {
            HttpClient client = HttpClient.newHttpClient(); // Crée un client HTTP.
            // Crée une requête HTTP.
            HttpRequest request = HttpRequest.newBuilder().uri(URI.create(Propriete.getUrlJson())).build(); 
            // Envoie la requête et récupère la réponse.
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            // Écrit le contenu de la réponse dans un fichier local.
            Files.write(Paths.get(cheminFichierJson), response.body().getBytes());
            System.out.println("Fichier JSON téléchargé !");
        } catch (IOException e) { // Gère les exceptions d'entrée/sortie.
            System.out.println("Erreur lors du téléchargement du JSON.");
            e.printStackTrace();
        } catch (InterruptedException e) { // Gère les exceptions d'interruption.
            // Ordonne l'interruption du thread car l'exception est levée par un thread.
            Thread.currentThread().interrupt();
            System.out.println("Le téléchargement du JSON a été interrompu.");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) { // TODO : à supprimer
        telechargerJSON(Propriete.getCheminFichierJson());
    }
}