package src.fr.univrennes.istic.l2gen;

import java.awt.Toolkit;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurCritique;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurFatale;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurFonctionnelle;
import src.fr.univrennes.istic.l2gen.exceptions.TraitementsExceptions;
import src.fr.univrennes.istic.l2gen.service.gestion.Traitements;
import src.fr.univrennes.istic.l2gen.ui.windows.InterfaceUtilisateur;

/**
 * La classe {@code Main} est le point d'entrée principal de l'application.
 * <p>
 * Elle est responsable de l'initialisation de l'interface utilisateur et de
 * la gestion des processus de démarrage de l'application. Elle crée une
 * instance de {@code Main}, configure l'environnement de l'application,
 * et lance l'interface graphique.
 * </p>
 *
 * @author CurioData
 * @version 1.0
 */
public class Main {

    /**
     * Point d'entrée principal de l'application.
     * <p>
     * Ce méthode est exécutée au démarrage de l'application. Elle crée une
     * instance de {@code Main} et lance la méthode {@code run()} pour
     * initialiser l'interface utilisateur et les processus associés.
     * </p>
     *
     * @param args Les arguments passés en ligne de commande (non utilisés dans
     *             cette application).
     */
    public static void main(String[] args) {
        Main main = new Main();
        main.run();
    }

    /**
     * Méthode principale pour exécuter l'application.
     * <p>
     * Cette méthode configure l'environnement d'exécution, notamment en
     * initialisant un gestionnaire d'événements sécurisé pour l'interface
     * graphique, en préparant les données nécessaires à l'application (via des
     * fichiers CSV), et en instanciant l'interface utilisateur.
     * </p>
     * <p>
     * Elle prend également en charge les exceptions critiques qui peuvent survenir
     * lors de l'initialisation de l'application, en les capturant et en les gérant
     * de manière appropriée.
     * </p>
     */
    public void run() {
        try {
            // Configuration de SafeEventQueue pour gérer les exceptions dans l'interface
            // graphique et éviter l'affichage des erreurs de compilation dans la console.
            Toolkit.getDefaultToolkit().getSystemEventQueue().push(new TraitementsExceptions.SafeEventQueue());

            // Initialisation des données CSV
            Traitements donnees = new Traitements();
            donnees.initialisation();

            // Création et initialisation de l'interface utilisateur
            InterfaceUtilisateur interfaceUtilisateur = new InterfaceUtilisateur();
            interfaceUtilisateur.setTraitement(donnees);
            interfaceUtilisateur.initialisation();

        } catch (ErreurFatale | ErreurCritique | ErreurFonctionnelle e) {
            // Gérer les exceptions critiques ou fatales sans les afficher dans la console.
            // Les erreurs sont gérées par les classes respectives pour offrir un retour
            // d'information plus précis dans l'interface utilisateur.
        }
    }
}
