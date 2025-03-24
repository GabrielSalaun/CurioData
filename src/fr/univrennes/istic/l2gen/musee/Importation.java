package src.fr.univrennes.istic.l2gen.musee;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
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
     * @throws IOException              Si une erreur d'entrée/sortie se produit
     *                                  lors de l'écriture du fichier.
     * @throws InterruptedException     Si le thread est interrompu pendant le
     *                                  téléchargement.
     * @throws IllegalArgumentException Si l'URL du fichier JSON est invalide.
     * @throws Exception                Si une erreur inattendue se produit.
     */
    public static void telechargerJSON(String cheminFichierJson) {
        try {
            String url = Propriete.getUrlJson();
            if (url == null || url.isBlank()) { // vérifie si l'URL est vide ou nulle.
                throw new IllegalArgumentException("L'URL du fichier JSON est invalide.");
            }

            HttpClient client = HttpClient.newHttpClient(); // Crée un client HTTP.
            // Crée une requête HTTP.
            HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).build();
            // Envoie la requête et récupère la réponse.
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            // Écrit le contenu de la réponse dans un fichier local.

            if (response.statusCode() != 200) { // Vérifie si le code de statut de la réponse est différent de 200 (code
                                                // 200 = OK).
                throw new IOException(
                        "Erreur HTTP : " + response.statusCode() + " - Impossible de télécharger le fichier JSON.");
            }

            Files.write(Paths.get(cheminFichierJson), response.body().getBytes());
            System.out.println("Fichier JSON téléchargé !");

        } catch (IOException e) { // Gère les exceptions d'entrée/sortie.
            GestionErreur.logException("Erreur lors du téléchargement du JSON.", Importation.class, e);

        } catch (InterruptedException e) { // Gère les exceptions d'interruption.
            // Ordonne l'interruption du thread car l'exception est levée par un thread.
            Thread.currentThread().interrupt();
            GestionErreur.logException("Le téléchargement du JSON a été interrompu.", Importation.class, e);

        } catch (IllegalArgumentException e) { // Gère les exceptions d'argument illégal.
            GestionErreur.logException("L'URL du JSON est incorrecte.", Importation.class, e);

        } catch (Exception e) { // Gère les exceptions inattendues.
            GestionErreur.logException("Une erreur inattendue est survenue.", Importation.class, e);
        }
    }

    public static void main(String[] args) { // TODO : à supprimer
        telechargerJSON(Propriete.getCheminFichierJson());
    }
}