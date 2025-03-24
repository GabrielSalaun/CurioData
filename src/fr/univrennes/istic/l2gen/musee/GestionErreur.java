package src.fr.univrennes.istic.l2gen.musee;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import javax.swing.JOptionPane;

public class GestionErreur {

    /**
     * Constructeur privé pour empêcher l'instanciation de la classe.
     * <p>
     * Cette classe est une classe utilitaire et ne doit pas être instanciée. Dans
     * le cas ou elle est instancier une Exception sera lever de la forme
     * {@code UnsupportedOperationException}.
     * </p>
     */
    private GestionErreur() {
        throw new UnsupportedOperationException("Cette classe utilitaire ne peut être instancier");
    }

    /**
     * Affiche un message d'erreur et écrit l'erreur dans un fichier de log.
     * <p>
     * Cette méthode est utilisée pour les erreurs non fatales. Elle affiche un
     * message d'erreur à l'utilisateur et écrit l'erreur dans un fichier de log.
     * </p>
     * 
     * @param erreur {@code String} le message d'erreur à afficher
     * @param e      {@code Exception} l'exception à logguer
     * 
     * @see #ecritureException(String, Exception)
     */
    public static void logException(String erreur, Exception e) {
        ecritureException(erreur, e); // Ecriture de l'erreur dans le fichier de log

        // Affichage du message d'erreur
        JOptionPane.showMessageDialog(null, erreur + " voir erreur.log", "Erreur", JOptionPane.ERROR_MESSAGE);
    }

    /**
     * Ecrit une exception dans un fichier de log.
     * <p>
     * Cette méthode écrit une exception dans un fichier de log.
     * </p>
     * 
     * @param erreur {@code String} le message d'erreur à afficher
     * @param e      {@code Exception} l'exception à logguer
     */
    private static void ecritureException(String erreur, Exception e) {
        try (PrintWriter writer = new PrintWriter(Propriete.getCheminFichierErreur())) {

            writer.println("--------------------------------------------------");
            writer.println("Type d'erreur : " + erreur);
            writer.println("[" + LocalDateTime.now() + "] " + e.toString());
            for (StackTraceElement element : e.getStackTrace()) {
                writer.println("\tat " + element);
            }
            writer.println("--------------------------------------------------");

        } catch (IOException es) {
            System.out.println("Erreur lors de l'écriture du fichier de log.");
            es.printStackTrace();
        }
    }
}