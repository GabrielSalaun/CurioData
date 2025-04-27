package src.fr.univrennes.istic.l2gen.exceptions;

import java.awt.AWTEvent;
import java.awt.EventQueue;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import src.fr.univrennes.istic.l2gen.ui.components.Boutons;
import src.fr.univrennes.istic.l2gen.constants.Propriete;
import src.fr.univrennes.istic.l2gen.utilis.UIManagerConfigurateur;

/**
 * La classe {@code TraitementsExceptions} est une classe utilitaire qui gère
 * les erreurs dans l'application.
 * <p>
 * Elle fournit des méthodes pour afficher des messages d'erreur et écrire des
 * exceptions dans un fichier de log.
 * </p>
 * 
 * @author CurioData
 */
public class TraitementsExceptions {

    /**
     * Affiche une exception dans une boîte de dialogue.
     * <p>
     * Cette méthode affiche une exception dans une boîte de dialogue avec le
     * message d'erreur, le nom de la classe et le type d'exception.
     * </p>
     * 
     * @param message       {@code String} le message pour résoudre l'erreur.
     * @param nomClass      {@code Class<?>} le nom de la classe où l'erreur est
     *                      survenue.
     * @param erreur        {@code Exception} l'exception à afficher.
     * @param typeException {@code String} le type d'exception à afficher.
     */
    public static void afficheException(String message, Class<?> nomClass, String typeException) {
        String messageErreur = message + " dans " + nomClass + ", \nplus d'information dans : " + getNomFichierErreur();

        // Si l'exception est une erreur fonctionnelle, on affiche le message d'erreur
        // sans le nom de la classe et le type d'exception
        if ("ERREUR FONCTIONNELLE".equals(typeException)) {
            messageErreur = message;
        }
        Boutons boutonOk = new Boutons("OK"); // Création du bouton OK

        JOptionPane panel = new JOptionPane(
                messageErreur,
                JOptionPane.ERROR_MESSAGE, // Type de message d'erreur
                JOptionPane.DEFAULT_OPTION, // Type de bouton par défaut
                null, // Icône par défaut
                new Object[] {boutonOk}); // Options pour personnaliser le bouton

        // Couleur de fond de la boîte de dialogue
        panel.setBackground(UIManagerConfigurateur.getCouleurBackground2());
        // Création et affichage de la boîte de dialogue
        JDialog dialogue = panel.createDialog(null, typeException); // titre de la fenêtre
        boutonOk.addActionListener(e -> dialogue.dispose()); // Action du bouton OK pour fermer la boîte de dialogue
        dialogue.setVisible(true);
    }

    /**
     * Ecrit une exception dans un fichier de log.
     * <p>
     * Cette méthode écrit une exception dans un fichier de log.
     * </p>
     * 
     * @param message       {@code String} le message pour résoudre l'erreur.
     * @param nomClass      {@code Class<?>} le nom de la classe où l'erreur est
     *                      survenue.
     * @param erreur        {@code Exception} l'exception à logguer.
     * @param typeException {@code String} le type d'exception à afficher.
     */
    public static void ecritureException(String message, Class<?> nomClass, Exception erreur, String typeException) {
        // Mode append = ne pas écraser le fichier existant
        try (PrintWriter writer = new PrintWriter( // Création d'un writer pour écrire dans le fichier de log
                new OutputStreamWriter(
                        new FileOutputStream(getNomFichierErreur(), true),
                        // Utilisation de l'encodage UTF-8 pour le fichier de log
                        StandardCharsets.UTF_8),
                true)) {

            writer.println("--------------------------------------------------");

            // Ecriture du message d'erreur qui résument l'erreur
            writer.println(typeException + " : " + message + " dans " + nomClass);
            writer.println("[" + LocalDateTime.now() + "] " + erreur.toString()); // Ecriture de l'erreur avec la date

            for (StackTraceElement element : erreur.getStackTrace()) { // Ecriture de la pile d'exécution
                writer.println("\tat " + element); // Ecriture de la ligne de la pile d'exécution
            }

            writer.println("--------------------------------------------------");
        } catch (IOException e) {

            JOptionPane.showMessageDialog(null, "Erreur lors de l'écriture de l'erreur dans le fichier de log",
                    "Erreur de log", // Erreur Exceptionnelle de log
                    JOptionPane.ERROR_MESSAGE);
            // Affichage de l'erreur dans la console uniquement pour ce type d'erreur
            // exceptionnelle car cela ne devrait pas arriver
            e.printStackTrace();
        }
    }

    /**
     * Retourne le nom du fichier de log d'erreur du jour.
     * <p>
     * Cette méthode utilise la classe {@code LocalDateTime} pour récupérer la date
     * du jour et la formater sous la forme "mois_jour.log" et ajoute le chemin
     * de fichier d'erreur défini dans {@code Propriete}.
     * Exemple : "data/erreur/log_erreur_10_12.log" pour le 12 octobre.
     * </p>
     * 
     * @return {@code String} le nom du fichier de log d'erreur du jour.
     */
    private static String getNomFichierErreur() {
        return Propriete.getCheminFichierErreur() + getDateMoisJour() + ".log";
    }

    /**
     * Retourne la date du jour sous la forme "mois_jour".
     * <p>
     * Cette méthode utilise la classe {@code LocalDateTime} pour récupérer la date
     * du jour et la formater sous la forme "mois_jour".
     * Exemple : 10_12 pour le 12 octobre.
     * </p>
     * 
     * @return {@code String} la date du jour sous la forme "mois_jour".
     */
    private static String getDateMoisJour() {
        // Récupération de la date du jour au format "mois_jour"
        return LocalDateTime.now().getMonthValue() + "_" + LocalDateTime.now().getDayOfMonth();
    }

    /**
     * Classe interne {@code SafeEventQueue} qui étend {@code EventQueue} pour
     * gérer les exceptions dans la boucle d'événements de Swing.
     * <p>
     * Cette classe est utilisée pour éviter que les exceptions apparaissent dans la
     * console. Cette classe est vide et ne fait rien, elle est juste là pour éviter
     * que
     * les exceptions apparaissent dans la console.
     * </p>
     */
    public static class SafeEventQueue extends EventQueue {
        @Override
        protected void dispatchEvent(AWTEvent event) {
            try {
                super.dispatchEvent(event);
            } catch (ErreurFonctionnelle ef) {
                // Rien à faire ici, l'erreur fonctionnelle est gérée dans la classe
            } catch (Throwable t) {
                // Rien à faire ici, l'erreur est gérée dans la classe
            }
        }
    }
}