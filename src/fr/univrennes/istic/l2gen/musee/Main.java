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

    private Main() {
        try {
            throw new UnsupportedOperationException("Cette classe utilitaire ne peut être instancier");
        } catch (UnsupportedOperationException e) {
            GestionErreur.logException("Classe utilitaire instanciée", getClass(), e);
        }
    }

    /**
     * Méthode principale qui sert de point d'entrée à l'application.
     * <p>
     * Elle crée une instance de {@code InterfaceUtilisateur} pour démarrer
     * l'application.
     * </p>
     *
     * @param args Arguments de la ligne de commande (non utilisés).
     */
    public static void main(String[] args) {
        // Création d'une instance de l'interface utilisateur
        InterfaceUtilisateur interfaceUtilisateur = new InterfaceUtilisateur();
    }
}