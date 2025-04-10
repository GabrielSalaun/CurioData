package src.fr.univrennes.istic.l2gen.exception;

public class ErreurFatale extends RuntimeException {

    public ErreurFatale(String message, Class<?> origine, Exception cause) {
        super(message, cause);
        
        TraitementsExceptions.afficheException(message, origine, cause, "FATALE");
        TraitementsExceptions.ecritureException(message, origine, cause);
        System.exit(1); // Arrêt de l'application
    }
}
