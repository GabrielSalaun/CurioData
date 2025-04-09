package src.fr.univrennes.istic.l2gen.musee;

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

    public void run() {
        // Création d'une instance de l'interface utilisateur
        InterfaceUtilisateur interfaceUtilisateur = new InterfaceUtilisateur();
        interfaceUtilisateur.initialisation();
    }
}