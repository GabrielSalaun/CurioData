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

    public ErreurFatale(String message, Class<?> origine, Exception cause) {
        super(message, cause);
        
        TraitementsExceptions.afficheException(message, origine, cause, "FATALE");
        TraitementsExceptions.ecritureException(message, origine, cause);
        System.exit(1); // Arrêt de l'application
    }
}
