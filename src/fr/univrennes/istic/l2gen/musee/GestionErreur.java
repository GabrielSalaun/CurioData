package src.fr.univrennes.istic.l2gen.musee;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import javax.swing.JOptionPane;

/**
 * La classe {@code GestionErreur} est une classe utilitaire qui gère les
 * erreurs dans l'application.
 * <p>
 * Elle fournit des méthodes pour afficher des messages d'erreur et écrire des
 * exceptions dans un fichier de log.
 * </p>
 * 
 * @author Groupe A
 */
public class GestionErreur {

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
            logException("Classe utilitaire instanciée", getClass(), e);
        }
    }

    /**
     * Affiche un message d'erreur et écrit l'erreur dans un fichier de log.
     * <p>
     * Cette méthode est utilisée pour les erreurs non fatales. Elle affiche un
     * message d'erreur à l'utilisateur et écrit l'erreur dans un fichier de log.
     * </p>
     * 
     * @param message  {@code String} le message d'erreur à afficher
     * @param nomClass {@code Class<?>} le nom de la classe où l'erreur est survenue
     * @param erreur   {@code Exception} l'exception à logguer
     * 
     */
    public static void logException(String message, Class<?> nomClass, Exception erreur) {
        ecritureException(message, nomClass, erreur); // Ecriture de l'erreur dans le fichier de log
        // Affichage du message d'erreur
        JOptionPane.showMessageDialog(null,
                message + " dans " + nomClass + ", \nplus d'information : " + getNomFichierErreur(),
                "Erreur",
                JOptionPane.ERROR_MESSAGE);
    }

    /**
     * Ecrit une exception dans un fichier de log.
     * <p>
     * Cette méthode écrit une exception dans un fichier de log.
     * </p>
     * 
     * @param message  {@code String} le message d'erreur à afficher
     * @param nomClass {@code Class<?>} le nom de la classe où l'erreur est survenue
     * @param erreur   {@code Exception} l'exception à logguer
     */
    private static void ecritureException(String message, Class<?> nomClass, Exception erreur) {
        // Mode append = ne pas écraser le fichier existant
        try (PrintWriter writer = new PrintWriter(new FileWriter(getNomFichierErreur(), true))) {
            writer.println("--------------------------------------------------");
            writer.println("Type d'erreur : " + message + " dans " + nomClass); // Ecriture du message d'erreur qui
                                                                                // résument l'erreur
            writer.println("[" + LocalDateTime.now() + "] " + erreur.toString()); // Ecriture de l'erreur avec la date
            for (StackTraceElement element : erreur.getStackTrace()) { // Ecriture de la pile d'exécution
                writer.println("\tat " + element); // Ecriture de la ligne de la pile d'exécution
            }
            writer.println("--------------------------------------------------");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Erreur lors de l'écriture de l'erreur dans le fichier de log",
                    "Erreur Critique",
                    JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    /**
     * Retourne le nom du fichier de log d'erreur du jour.
     * 
     * @return {@code String} le nom du fichier de log d'erreur du jour
     */
    private static String getNomFichierErreur() {
        return Propriete.getCheminFichierErreur() + getDateMoisJour() + ".log";
    }

    /**
     * Retourne la date du jour sous la forme "mois_jour".
     * 
     * @return {@code String} la date du jour sous la forme "mois_jour"
     */
    private static String getDateMoisJour() {
        return LocalDateTime.now().getMonthValue() + "_" + LocalDateTime.now().getDayOfMonth();
    }
}