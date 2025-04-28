package src.fr.univrennes.istic.l2gen.service.importation;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Paths;
import src.fr.univrennes.istic.l2gen.constants.Propriete;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurCritique;

/**
 * Classe {@code Importation}.
 * <p>
 * Cette classe permet de télécharger un fichier JSON depuis une URL prédéfinie
 * et de l'enregistrer localement. Elle utilise les fonctionnalités de Java pour
 * effectuer des requêtes HTTP et gérer les fichiers.
 * </p>
 * 
 * @author Groupe A
 */
public class Importation {

    /**
     * Constructeur privé pour empêcher l'instanciation de la classe.
     * <p>
     * Cette classe est une classe utilitaire et ne doit pas être instanciée.
     * </p>
     */
    private Importation() {
        throw new UnsupportedOperationException("Cette classe utilitaire ne peut être instancier");
    }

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
     * @param cheminFichierJson Le chemin du fichier JSON local où le contenu
     * 
     * @throws IllegalArgumentException Si l'URL du fichier JSON est invalide.
     * @throws InterruptedException     Si une interruption a été ordonnée
     * @throws IOException              Si il y a une erreure d'entrée/sortie
     * @throws Exception                Si il y a une erreure inattendue
     * 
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
            throw new ErreurCritique(
                    "Vérifiez que l'URL du JSON est correcte et que le fichier n'est pas déjà ouvert.",
                    Importation.class,
                    new IOException("Erreur lors de l'écriture du fichier JSON."));

        } catch (InterruptedException e) { // Gère les exceptions d'interruption.
            // Ordonne l'interruption du thread car l'exception est levée par un thread.
            Thread.currentThread().interrupt();
            throw new ErreurCritique(
                    "Veuillez réessayer plus tard.",
                    Importation.class,
                    new InterruptedException("Téléchargement du JSON interrompu."));

        } catch (IllegalArgumentException e) { // Gère les exceptions d'argument illégal.
            throw new ErreurCritique(
                    "Vérifiez que l'URL du JSON est correcte.",
                    Importation.class,
                    new IllegalArgumentException("L'URL du JSON est incorrecte."));

        } catch (Exception e) { // Gère les exceptions inattendues.
            throw new ErreurCritique(
                    "Vérifiez que l'URL du JSON est correcte.",
                    Importation.class, 
                    new Exception("Erreur inattendue lors du téléchargement du JSON."));
        }
    }
}