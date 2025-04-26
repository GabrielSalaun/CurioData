package src.fr.univrennes.istic.l2gen.exceptions;

/**
 * Classe d'exception pour les erreurs fatales.
 * <p>
 * Problème de corruption de données ou de perte de données.
 * Classes manquantes, fichiers manquants, etc.
 * Initialisation de l'application impossible.
 * </p>
 */
public class ErreurFatale extends RuntimeException {

    /**
     * Constructeur de la classe {@code ErreurFatale}.
     * <p>
     * Initialise une nouvelle instance de l'exception avec le message spécifié,
     * la classe d'origine et la cause de l'exception.
     * </p>
     *
     * @param message  Le message pour résoudre l'erreur.
     * @param origine  La classe d'origine de l'erreur.
     * @param cause    La cause de l'erreur.
     */
    public ErreurFatale(String message, Class<?> origine, Exception cause) {
        super(message, cause);
        
        TraitementsExceptions.afficheException(message, origine, "FATALE");
        TraitementsExceptions.ecritureException(message, origine, cause, "FATALE");
        System.exit(1); // Arrêt de l'application
    }
}
