package src.fr.univrennes.istic.l2gen.exceptions;

/**
 * Exception personnalisée représentant une erreur critique survenue au sein de
 * l'application.
 *
 * <p>
 * Une {@code ErreurCritique} est utilisée pour signaler un problème interne
 * grave, généralement lié à un dysfonctionnement du système ou une mauvaise
 * configuration. Contrairement aux erreurs fonctionnelles, celles-ci ne sont
 * pas dues à une mauvaise utilisation par l'utilisateur
 * final.
 * </p>
 *
 * <p>
 * Lorsqu'une {@link #ErreurCritique(String, Class, Exception)} est levée :
 * <ul>
 * <li>Un message d'alerte est affiché à l'utilisateur via
 * {@link TraitementsExceptions}.</li>
 * <li>Le problème est automatiquement consigné dans les logs pour analyse.</li>
 * <li>L'application peut tenter de poursuivre son exécution ou appliquer des
 * mécanismes de récupération.</li>
 * </ul>
 * </p>
 *
 * <h3>Usage typique :</h3>
 * 
 * <pre>{@code
 * if (conditionCritique) {
 *     throw new ErreurCritique(
 *           "Message de résolution pour le développeur.", 
 *           MaClasse.class, 
 *           new Exception("Message d'erreur détaillé"));
 *     );
 * }
 * }</pre>
 *
 * @see TraitementsExceptions
 * @see ErreurFatale
 * @see ErreurFonctionnelle
 * @author CurioData
 * @version 1.0
 */
public class ErreurCritique extends RuntimeException {

    /**
     * Représente une erreur critique nécessitant une attention immédiate,
     * sans pour autant entraîner l'arrêt total de l'application.
     *
     * <p>
     * Lorsqu'une {@code ErreurCritique} est levée :
     * <ul>
     * <li>Un message d'erreur est affiché à l'utilisateur via une boîte de
     * dialogue.</li>
     * <li>L'erreur est enregistrée dans un fichier de log pour faciliter le
     * diagnostic.</li>
     * </ul>
     * </p>
     *
     * <h3>Comportement :</h3>
     * <p>
     * Contrairement à {@link ErreurFatale}, cette erreur n'interrompt pas
     * immédiatement l'exécution du programme, permettant à l'application de tenter
     * une récupération ou d'informer l'utilisateur de manière plus douce.
     * </p>
     *
     * <h3>Exemple d'utilisation :</h3>
     *
     * <pre>{@code
     * try {
     *     // Code pouvant provoquer une erreur critique
     * } catch (IOException e) {
     *     throw new ErreurCritique(
     *             "Veuillez vérifier le fichier de configuration.",
     *             MaClasse.class,
     *             new IOException("Fichier introuvable"));
     * }
     * }</pre>
     *
     * @param message {@code String} Le message explicatif destiné à l'utilisateur.
     * @param origine {@code Class} La classe ayant déclenché l'exception.
     * @param cause   {@code Exception} L'exception d'origine ayant provoqué cette
     *                erreur critique.
     * 
     * @see TraitementsExceptions
     * @see ErreurFatale
     * @see ErreurFonctionnelle
     */
    public ErreurCritique(String message, Class<?> origine, Exception cause) {
        super(message, cause); // Appel du constructeur de la classe parente avec le message et la cause
        // Affichage de l'erreur dans une fenêtre d'alerte
        TraitementsExceptions.afficheException(message, origine, "CRITIQUE");
        // Écriture de l'erreur dans un fichier de log
        TraitementsExceptions.ecritureException(message, origine, cause, "CRITIQUE");
    }
}
