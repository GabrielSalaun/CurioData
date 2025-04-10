package src.fr.univrennes.istic.l2gen.exceptions;

/**
 * Classe d'exception pour les erreurs critiques.
 * <p>
 * Problème de fonctionnement de l'application.
 * </p>
 */
public class ErreurCritique extends RuntimeException {

    public ErreurCritique(String message, Class<?> origine, Exception cause) {
        super(message, cause);

        TraitementsExceptions.afficheException(message, origine, cause, "CRITIQUE");
        TraitementsExceptions.ecritureException(message, origine, cause);
    }
}
