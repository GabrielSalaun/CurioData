package src.fr.univrennes.istic.l2gen.exceptions;

/**
 * Classe d'exception pour les erreurs fonctionnelles.
 * <p>
 * L'utilisateur a fait une erreur de manipulation.
 * </p>
 */
public class ErreurFonctionnelle extends RuntimeException {

    public ErreurFonctionnelle(String message, Class<?> origine, Exception cause) {
        super(message, cause);

        TraitementsExceptions.afficheException(message, origine, cause, "ERREUR FONCTIONNELLE");
    }
}
