package src.fr.univrennes.istic.l2gen.musee;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import javax.swing.JOptionPane;

public class GestionErreur {

    public static void main(String[] args) {
        GestionErreur gestionErreur = new GestionErreur();
    }

    /**
     * Constructeur privé pour empêcher l'instanciation de la classe.
     * <p>
     * Cette classe est une classe utilitaire et ne doit pas être instanciée. Dans
     * le cas ou elle est instancier une Exception sera lever de la forme
     * {@code UnsupportedOperationException}.
     * </p>
     * 
     * @throws UnsupportedOperationException si la classe est instanciée
     */
    private GestionErreur() {
        try {
            throw new UnsupportedOperationException("Cette classe utilitaire ne peut être instancier");
        } catch (UnsupportedOperationException e) {
            logException("Classe utilitaire instanciée " + getClass(), e);
        }
    }

    /**
     * Affiche un message d'erreur et écrit l'erreur dans un fichier de log.
     * <p>
     * Cette méthode est utilisée pour les erreurs non fatales. Elle affiche un
     * message d'erreur à l'utilisateur et écrit l'erreur dans un fichier de log.
     * </p>
     * 
     * @param message {@code String} le message d'erreur à afficher
     * @param erreur  {@code Exception} l'exception à logguer
     * 
     * @see #ecritureException(String, Exception)
     */
    public static void logException(String message, Exception erreur) {
        ecritureException(message, erreur); // Ecriture de l'erreur dans le fichier de log

        // Affichage du message d'erreur
        JOptionPane.showMessageDialog(null, message + " voir " + Propriete.getCheminFichierErreur(), "Erreur",
                JOptionPane.ERROR_MESSAGE);
    }

    /**
     * Ecrit une exception dans un fichier de log.
     * <p>
     * Cette méthode écrit une exception dans un fichier de log.
     * </p>
     * 
     * @param message {@code String} le message d'erreur à afficher
     * @param erreur  {@code Exception} l'exception à logguer
     */
    private static void ecritureException(String message, Exception erreur) {
        String cheminFichierErreur = Propriete.getCheminFichierErreur(); // Récupère le chemin du fichier

        // Mode append = ne pas écraser le fichier
        try (PrintWriter writer = new PrintWriter(new FileWriter(cheminFichierErreur, true))) {
            writer.println("--------------------------------------------------");
            writer.println("Type d'erreur : " + message); // Ecriture du message d'erreur qui résument l'erreur
            writer.println("[" + LocalDateTime.now() + "] " + erreur.toString()); // Ecriture de l'erreur avec la date
            for (StackTraceElement element : erreur.getStackTrace()) { // Ecriture de la pile d'exécution
                writer.println("\tat " + element); // Ecriture de la ligne de la pile d'exécution
            }
            writer.println("--------------------------------------------------");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Erreur lors de l'écriture de l'erreur dans le fichier de log", "Erreur Critique",
                    JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
}