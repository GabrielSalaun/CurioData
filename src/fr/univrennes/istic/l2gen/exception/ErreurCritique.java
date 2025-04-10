package src.fr.univrennes.istic.l2gen.exception;

public class ErreurCritique extends RuntimeException {

    public ErreurCritique(String message, Class<?> origine, Exception cause) {
        super(message, cause);

        TraitementsExceptions.afficheException(message, origine, cause, "CRITIQUE");
        TraitementsExceptions.ecritureException(message, origine, cause);
    }
}
