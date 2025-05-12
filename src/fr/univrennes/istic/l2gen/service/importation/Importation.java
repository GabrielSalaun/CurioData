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
 * Classe utilitaire responsable de l'importation de données au format JSON.
 * <p>
 * La classe {@code Importation} centralise les fonctionnalités nécessaires à la
 * récupération de données JSON à partir d'une URL définie dans les propriétés
 * de configuration. Elle permet de télécharger le contenu distant et de
 * l'enregistrer localement pour un traitement ultérieur.
 * </p>
 *
 * <p>
 * L'importation repose sur les API HTTP natives de Java pour effectuer les
 * requêtes réseau, et délègue l’analyse des données récupérées à la classe
 * {@link Traitements}. Les paramètres tels que l’URL source sont fournis via la
 * classe {@link Propriete}.
 * </p>
 *
 * <p>
 * Cette classe est conçue pour être utilisée dans le cadre de processus
 * automatisés de synchronisation de données ou lors de l’initialisation de
 * l’application.
 * </p>
 *
 * @author CurioData
 * @version 1.0
 * @see Importation#telechargerJSON(String)
 * @see Propriete
 * @see Traitements
 */
public class Importation {

    /**
     * Constructeur privé pour empêcher l'instanciation de la classe.
     * <p>
     * Cette classe est une classe utilitaire et ne doit pas être instanciée.
     * </p>
     * 
     * @throws UnsupportedOperationException Si une tentative d'instanciation est
     *                                       effectuée.
     * 
     * @see Importation#telechargerJSON(String cheminFichierJson)
     */
    private Importation() {
        throw new UnsupportedOperationException("Cette classe utilitaire ne peut être instancier");
    }

    /**
     * Télécharge un fichier JSON à partir d'une URL définie dans les propriétés de
     * configuration.
     * <p>
     * Cette méthode établit une connexion HTTP avec l'URL du fichier JSON spécifiée
     * dans la configuration, télécharge le contenu, puis l'enregistre dans un
     * fichier local au chemin spécifié. Elle effectue des vérifications sur l'URL
     * et gère plusieurs types d'exceptions pour assurer une robustesse maximale du
     * processus de téléchargement.
     * </p>
     *
     * @param cheminFichierJson {@code String} chemin local du fichier dans lequel
     *                          le contenu JSON sera enregistré.
     *
     * @throws IllegalArgumentException si l'URL définie dans les propriétés est
     *                                  vide ou invalide.
     * @throws InterruptedException     si l'opération de téléchargement est
     *                                  interrompue.
     * @throws IOException              si une erreur d'entrée/sortie survient lors
     *                                  de l'écriture du fichier.
     * @throws RuntimeException         si une erreur inattendue survient pendant le
     *                                  téléchargement.
     *
     * @see Propriete#getUrlJson()
     */
    public static void telechargerJSON(String cheminFichierJson) {
        try {
            String url = Propriete.getUrlJson(); // Récupère l'URL du JSON depuis les propriétés.
            if (url == null || url.isBlank()) { // vérifie si l'URL est vide ou nulle.
                throw new ErreurCritique(
                        "Vérifiez que l'URL du JSON est correcte.",
                        Importation.class,
                        new IllegalArgumentException("L'URL du JSON est incorrecte."));
            }

            HttpClient client = HttpClient.newHttpClient(); // Crée un client HTTP.
            // Crée une requête HTTP.
            HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).build();
            // Envoie la requête et récupère la réponse.
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) { // Vérifie si le code de statut de la réponse est différent de 200 (code
                throw new ErreurCritique(
                        "Vérifiez que l'URL du JSON est correcte et que le fichier n'est pas déjà ouvert.",
                        Importation.class,
                        new IOException("Erreur lors de l'écriture du fichier JSON."));
            }
            // Écrit le contenu de la réponse dans un fichier local.
            Files.write(Paths.get(cheminFichierJson), response.body().getBytes());

        } catch (InterruptedException e) { // Gère les exceptions d'interruption.
            // Ordonne l'interruption du thread car l'exception est levée par un thread.
            Thread.currentThread().interrupt();
            throw new ErreurCritique(
                    "Veuillez réessayer plus tard.",
                    Importation.class,
                    new InterruptedException("Téléchargement du JSON interrompu."));

        } catch (Exception e) { // Gère les exceptions inattendues.
            throw new ErreurCritique(
                    "Vérifiez que l'URL du JSON est correcte.",
                    Importation.class,
                    new Exception("Erreur inattendue lors du téléchargement du JSON."));
        }
    }
}