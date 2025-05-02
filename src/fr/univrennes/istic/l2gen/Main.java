package src.fr.univrennes.istic.l2gen;

import java.awt.Toolkit;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurCritique;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurFatale;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurFonctionnelle;
import src.fr.univrennes.istic.l2gen.exceptions.TraitementsExceptions;
import src.fr.univrennes.istic.l2gen.service.gestion.Traitements;
import src.fr.univrennes.istic.l2gen.ui.windows.InterfaceUtilisateur;

/**
 * La classe {@code Main} est le point d'entrée de l'application.
 * <p>
 * Elle initialise l'interface utilisateur de l'application.
 * </p>
 *
 * @author CurioData
 */
public class Main {

    /**
     * Point d'entrée principal de l'application.
     * <p>
     * Crée une instance de {@code Main} et lance la méthode {@code run()}.
     * </p>
     *
     * @param args Les arguments de la ligne de commande (non utilisés).
     */
    public static void main(String[] args) {
        Main main = new Main();
        main.run();
    }

    /**
     * Méthode principale pour exécuter l'application.
     * <p>
     * Initialise l'interface utilisateur et les données nécessaires.
     * </p>
     */
    public void run() {
        try {
            // Configuration de SafeEventQueue pour gérer les exceptions dans l'interface graphique
            // et éviter l'affichage des erreurs de compilation dans la console.
            Toolkit.getDefaultToolkit().getSystemEventQueue().push(new TraitementsExceptions.SafeEventQueue());

            // Initialisation des données CSV
            Traitements donnees = new Traitements();
            donnees.initialisation();

            // Création et initialisation de l'interface utilisateur
            InterfaceUtilisateur interfaceUtilisateur = new InterfaceUtilisateur();
            interfaceUtilisateur.setTraitement(donnees);
            interfaceUtilisateur.initialisation();

        } catch (ErreurFatale | ErreurCritique | ErreurFonctionnelle e) {
            // Rien à faire ici, les exceptions sont gérées dans les classes respectives
            // le catch est là pour éviter que l'application montre une erreur de compilation
        }
    }
}
