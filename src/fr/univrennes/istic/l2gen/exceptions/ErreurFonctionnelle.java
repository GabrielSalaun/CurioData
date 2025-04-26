package src.fr.univrennes.istic.l2gen.exceptions;

/**
 * Classe d'exception pour les erreurs fonctionnelles.
 * <p>
 * L'utilisateur a fait une erreur de manipulation.
 * </p>
 */
public class ErreurFonctionnelle extends RuntimeException {

    /**
     * Constructeur de l'exception {@code ErreurFonctionnelle}.
     *
     * @param message le message pour résoudre l'erreur.
     * @param origine la classe d'origine de l'erreur.
     * @param cause   l'exception d'origine.
     */
    public ErreurFonctionnelle(String message, Class<?> origine, Exception cause) {
        super(message, cause);

        TraitementsExceptions.afficheException(message, origine, "ERREUR FONCTIONNELLE");
    }
}
