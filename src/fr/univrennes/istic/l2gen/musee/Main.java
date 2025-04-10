package src.fr.univrennes.istic.l2gen.musee;

import src.fr.univrennes.istic.l2gen.exception.ErreurCritique;
import src.fr.univrennes.istic.l2gen.exception.ErreurFatale;
import src.fr.univrennes.istic.l2gen.exception.ErreurFonctionnelle;
import src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.InterfaceUtilisateur;

/**
 * La classe {@code Main} est le point d'entrée de l'application.
 * <p>
 * Elle initialise l'interface utilisateur de l'application.
 * </p>
 *
 * @author Groupe A
 */
public class Main {

    public static void main(String[] args) {
        Main main = new Main();
        main.run();
    }

    public void run() {
        try {
            // Création d'une instance de l'interface utilisateur
            Traitements donnees = new Traitements();
            donnees.initialisation();

            InterfaceUtilisateur interfaceUtilisateur = new InterfaceUtilisateur();
            interfaceUtilisateur.setTraitement(donnees);
            interfaceUtilisateur.initialisation();

        } catch (ErreurFatale | ErreurCritique | ErreurFonctionnelle e) {
            // Rien à faire ici, les exceptions sont gérées dans les classes respectives
            // le catch est là pour éviter que l'application montre une erreur de compilation
        }
    }
}