package src.fr.univrennes.istic.l2gen.exceptions;

/**
 * Classe d'exception pour les erreurs critiques.
 * <p>
 * Problème de fonctionnement de l'application.
 * </p>
 */
public class ErreurCritique extends RuntimeException {

    /**
     * Constructeur de la classe {@code ErreurCritique}.
     * <p>
     * Initialise une nouvelle instance de l'exception avec le message spécifié,
     * la classe d'origine et la cause de l'exception.
     * </p>
     *
     * @param message  Le message pour résoudre l'erreur.
     * @param origine  La classe d'origine de l'erreur.
     * @param cause    La cause de l'erreur.
     */
    public ErreurCritique(String message, Class<?> origine, Exception cause) {
        super(message, cause);

        TraitementsExceptions.afficheException(message, origine, "CRITIQUE");
        TraitementsExceptions.ecritureException(message, origine, cause, "CRITIQUE");
    }
}
