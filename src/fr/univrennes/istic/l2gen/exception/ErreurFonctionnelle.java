package src.fr.univrennes.istic.l2gen.exception;

public class ErreurFonctionnelle extends RuntimeException {

    public ErreurFonctionnelle(String message, Class<?> origine, Exception cause) {
        super(message, cause);

        TraitementsExceptions.afficheException(message, origine, cause, "ERREUR FONCTIONNELLE");
    }
}
