package src.fr.univrennes.istic.l2gen.exceptions;

import java.awt.AWTEvent;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import javax.swing.ImageIcon;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import src.fr.univrennes.istic.l2gen.ui.components.Boutons;
import src.fr.univrennes.istic.l2gen.constants.Propriete;
import src.fr.univrennes.istic.l2gen.utilis.UIManagerConfigurateur;

/**
 * La classe {@code TraitementsExceptions} est une classe utilitaire qui gère
 * les erreurs dans l'application.
 * <p>
 * Cette classe est utilisée pour afficher les erreurs dans une boîte de
 * dialogue, écrire les erreurs dans un fichier de log et gérer les exceptions
 * dans la boucle d'événements de Swing. Elle utilise la classe
 * {@code LocalDateTime} pour récupérer la date du jour et la formater sous la
 * forme "mois_jour.log".
 * </p>
 * 
 * @see ErreurFonctionnelle
 * @see ErreurCritique
 * @see ErreurFatale
 * @author CurioData
 * @version 1.0
 */
public class TraitementsExceptions {

    /**
     * Constructeur privé pour empêcher l'instanciation de la classe.
     * <p>
     * Cette classe est une classe utilitaire qui ne doit pas être instanciée.
     * </p>
     */
    private TraitementsExceptions() {
        // Lever une exception si la classe est instanciée
        throw new UnsupportedOperationException("Cette classe ne peut pas être instanciée");
    }

    /**
     * Affiche une boîte de dialogue décrivant une exception survenue dans
     * l'application.
     *
     * <p>
     * Cette méthode est utilisée pour informer l'utilisateur ou le développeur
     * d'une erreur, en fonction du type d'exception survenu :
     * </p>
     *
     * <ul>
     * <li><b>Erreur Fonctionnelle</b> : affiche uniquement le message utilisateur
     * pour expliquer l'erreur et proposer une solution, sans informations
     * techniques.</li>
     * <li><b>Erreur Critique / Fatale</b> : affiche le message d'erreur détaillé
     * incluant la classe d'origine et un lien vers le fichier de log pour analyse
     * technique.</li>
     * </ul>
     *
     * <p>
     * La boîte de dialogue utilise une personnalisation de l'interface utilisateur,
     * comme une couleur de fond spécifique définie via
     * {@link UIManagerConfigurateur}.
     * </p>
     *
     * <h3>Comportement :</h3>
     * <p>
     * Si l'exception est fonctionnelle, seul le message est affiché.
     * Dans les autres cas, le message contient aussi la classe d'origine et le
     * chemin du fichier de log.
     * </p>
     *
     * @param message       {@code String} le message décrivant l'erreur ou
     *                      comment la résoudre.
     * @param nomClass      {@code Class} a classe où l'erreur est
     *                      survenue
     * @param typeException {@code String} le type d'exception ("ERREUR
     *                      FONCTIONNELLE", "ERREUR CRITIQUE" ou "ERREUR FATALE").
     * 
     * @see UIManagerConfigurateur#getCouleurBackground2()
     */
    public static void afficheException(String message, Class<?> nomClass, String typeException) {
        String messageErreur = message + " dans " + nomClass + ", \nplus d'information dans : " + getNomFichierErreur();

        // Si l'exception est une erreur fonctionnelle, on affiche le message d'erreur
        // sans le nom de la classe et le type d'exception
        if ("ERREUR FONCTIONNELLE".equals(typeException)) {
            messageErreur = message;
        }
        
        ImageIcon iconErreur = null; // Icône d'erreur par défaut
        try {
            iconErreur = new ImageIcon(Propriete.getCheminFichierCroix()); // Icône d'erreur
        } catch (Exception e) {
            iconErreur = new ImageIcon(); // Icône d'erreur par défaut
        }

        Boutons boutonOk = new Boutons("OK"); // Création du bouton OK

        JOptionPane panel = new JOptionPane(
                messageErreur,
                JOptionPane.ERROR_MESSAGE, // Type de message d'erreur
                JOptionPane.DEFAULT_OPTION, // Type de bouton par défaut
                iconErreur, // Icône d'erreur
                new Object[] { boutonOk }); // Options pour personnaliser le bouton

        // Couleur de fond de la boîte de dialogue
        panel.setBackground(UIManagerConfigurateur.getCouleurBackground2());
        // Création et affichage de la boîte de dialogue
        JDialog dialogue = panel.createDialog(null, typeException); // titre de la fenêtre
        boutonOk.addActionListener(e -> dialogue.dispose()); // Action du bouton OK pour fermer la boîte de dialogue
        dialogue.setLocationRelativeTo(null); // Centrer la boîte de dialogue sur l'écran
        dialogue.setVisible(true); // Affichage de la boîte de dialogue
    }

    /**
     * Écrit les détails d'une exception dans un fichier de log.
     *
     * <p>
     * Cette méthode enregistre une exception avec son message d'explication, le nom
     * de la classe d'origine et le type d'exception, dans un fichier de log. Chaque
     * enregistrement inclut également la date et l'heure de l'erreur, ainsi que la
     * pile d'exécution complète.
     * </p>
     *
     * <p>
     * Le fichier de log est créé dans le répertoire défini par
     * {@link Propriete#getCheminFichierErreur()}, et son nom est formaté sous la
     * forme {@code mois_jour.log} (ex. {@code 04_27.log}). Si le fichier existe
     * déjà, les nouvelles erreurs sont ajoutées sans écraser le contenu existant.
     * </p>
     *
     * <h3>Comportement en cas d'erreur d'écriture :</h3>
     * <p>
     * Si une erreur d'écriture survient (ex : problème d'accès disque), une boîte
     * de dialogue est affichée à l'utilisateur, et l'erreur est également affichée
     * dans la console.
     * </p>
     *
     * @param message       {@code String} : description de l'erreur ou de la
     *                      solution proposée.
     * @param nomClass      {@code Class<?>} : classe où l'exception est
     *                      survenue.
     * @param erreur        {@code Exception} : l'exception levée contenant la pile
     *                      d'exécution.
     * @param typeException {@code String} le type d'exception ("ERREUR
     *                      FONCTIONNELLE", "ERREUR CRITIQUE" ou "ERREUR FATALE").
     * 
     * @see Propriete#getCheminFichierErreur()
     * @see DateTimeFormatter
     * @see LocalDateTime
     */
    public static void ecritureException(String message, Class<?> nomClass, Exception erreur, String typeException) {
        // Mode append = ne pas écraser le fichier existant
        try (PrintWriter writer = new PrintWriter( // Création d'un writer pour écrire dans le fichier de log
                new OutputStreamWriter(
                        new FileOutputStream(getNomFichierErreur(), true),
                        // Utilisation de l'encodage UTF-8 pour le fichier de log
                        StandardCharsets.UTF_8),
                true)) {
            // Séparateur entre les erreurs
            writer.println("--------------------------------------------------");

            // Ecriture du message d'erreur qui résument l'erreur
            writer.println(typeException + " : " + message + " dans " + nomClass);
            // Ecriture de la date et de l'heure de l'erreur, exemple : 2023-10-12 14:30:00
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            writer.println("[" + LocalDateTime.now().format(formatter) + "] " + erreur.toString());

            for (StackTraceElement element : erreur.getStackTrace()) { // Ecriture de la pile d'exécution
                // "\t" pour indiquer que c'est une ligne de la pile d'exécution
                writer.println("\tat " + element); // Ecriture de la ligne de la pile d'exécution
            }
            // Séparateur entre les erreurs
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
     * Génère et retourne le chemin complet du fichier de log d'erreur pour la date
     * courante.
     * <p>
     * Cette méthode combine le chemin d'erreur défini dans {@code Propriete} avec
     * la date actuelle, formatée sous la forme {@code "mois_jour.log"}. Le chemin
     * résultant permet de journaliser les erreurs dans un fichier spécifique à
     * chaque jour.
     * </p>
     * <p>
     * Par exemple, pour le 12 octobre, la méthode retournera :
     * {@code "data/erreur/log_erreur_10_12.log"}.
     * </p>
     *
     * @return le chemin complet du fichier de log d'erreur pour la date du jour.
     * 
     * @see Propriete#getCheminFichierErreur()
     * @see #getDateMoisJour()
     */
    private static String getNomFichierErreur() {
        return Propriete.getCheminFichierErreur() + getDateMoisJour() + ".log";
    }

    /**
     * Retourne la date courante formatée sous la forme {@code "mois_jour"}.
     * <p>
     * Cette méthode utilise {@link LocalDateTime} pour obtenir la date actuelle,
     * et la formate en concaténant le numéro du mois et du jour séparés par un
     * underscore ({@code _}).
     * </p>
     * <p>
     * Exemple : pour le 12 octobre, la méthode retourne {@code "10_12"}.
     * </p>
     *
     * @return la date du jour au format {@code "mois_jour"}.
     * 
     * @see LocalDateTime
     */
    private static String getDateMoisJour() {
        // Récupération de la date du jour au format "mois_jour"
        return LocalDateTime.now().getMonthValue() + "_" + LocalDateTime.now().getDayOfMonth();
    }

    /**
     * Classe interne {@code SafeEventQueue} qui étend {@link EventQueue} pour
     * capturer silencieusement les exceptions dans la boucle d'événements Swing.
     * <p>
     * Cette classe permet d'éviter que les exceptions non critiques soient
     * affichées dans la console lors du traitement des événements de l'interface
     * graphique. Elle intercepte les exceptions telles que
     * {@link ErreurFonctionnelle} et {@link Throwable} sans interrompre l'exécution
     * de l'application.
     * </p>
     * <p>
     * Note : Cette implémentation est volontairement vide dans les blocs
     * {@code catch}, car la gestion des erreurs est réalisée ailleurs dans
     * l'application.
     * </p>
     * 
     * @see EventQueue
     * @see ErreurFonctionnelle
     */
    public static class SafeEventQueue extends EventQueue {
        @Override
        protected void dispatchEvent(AWTEvent event) {
            try {
                // Appel de la méthode de la classe parente pour traiter l'événement
                // et gérer les exceptions
                super.dispatchEvent(event);
            } catch (ErreurFonctionnelle e) {
                // Rien à faire ici, l'erreur fonctionnelle est gérée dans la classe
            } catch (Throwable ex) {
                // Rien à faire ici, l'erreur est gérée dans la classe
            }
        }
    }
}