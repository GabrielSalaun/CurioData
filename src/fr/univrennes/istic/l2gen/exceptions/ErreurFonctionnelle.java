package src.fr.univrennes.istic.l2gen.exceptions;

/**
 * Exception représentant une erreur fonctionnelle récupérable par
 * l'utilisateur.
 *
 * <p>
 * Une {@code ErreurFonctionnelle} signale qu'une action effectuée par
 * l'utilisateur
 * ou une règle métier n'a pas pu aboutir correctement, sans entraîner d'arrêt
 * brutal
 * de l'application.
 * </p>
 *
 * <p>
 * Lorsqu'une {@code ErreurFonctionnelle} est levée :
 * <ul>
 * <li>Un message d'alerte est affiché à l'utilisateur via une boîte de
 * dialogue.</li>
 * <li>Un log d'erreur est potentiellement généré (via
 * {@link TraitementsExceptions}).</li>
 * </ul>
 * </p>
 *
 * <h3>Constructeurs disponibles :</h3>
 * <ul>
 * <li>
 * {@link #ErreurFonctionnelle(String, Class, Exception)} :
 * Utilisé lorsqu'on dispose d'une cause sous-jacente identifiable (par ex. une
 * autre exception métier).
 * </li>
 * <li>
 * {@link #ErreurFonctionnelle(String, Class)} :
 * Utilisé lorsqu'on souhaite simplement notifier une erreur sans cause précise.
 * </li>
 * </ul>
 *
 * <h3>Paramètres :</h3>
 * <ul>
 * <li><b>message</b> : Le message d'aide destiné à l'utilisateur pour
 * comprendre l'erreur.</li>
 * <li><b>origine</b> : La classe depuis laquelle l'exception est levée, utile
 * pour le suivi dans les logs.</li>
 * <li><b>cause</b> : L'exception à l'origine du problème (facultative).</li>
 * </ul>
 *
 * @see TraitementsExceptions
 * @see ErreurCritique
 * @see ErreurFatale
 * @author CurioData
 * @version 1.0
 */
public class ErreurFonctionnelle extends RuntimeException {

    /**
     * Exception personnalisée représentant une erreur fonctionnelle au sein de
     * l'application.
     *
     * <p>
     * Une {@code ErreurFonctionnelle} est utilisée pour signaler un problème lié à
     * une règle métier
     * ou à une action utilisateur incorrecte, sans interrompre brutalement
     * l'exécution de l'application.
     * </p>
     *
     * <p>
     * Lorsqu'une {@code ErreurFonctionnelle} est levée :
     * <ul>
     * <li>Un message d'alerte est affiché à l'utilisateur via
     * {@link TraitementsExceptions}.</li>
     * <li>Le problème est consigné dans les logs de l'application.</li>
     * </ul>
     * </p>
     *
     * <h3>Paramètres :</h3>
     * <ul>
     * <li><b>message</b> : Le message explicatif destiné à aider l'utilisateur ou
     * le développeur à comprendre l'erreur.</li>
     * <li><b>origine</b> : La classe à partir de laquelle l'erreur est levée, pour
     * faciliter le traçage dans les logs.</li>
     * <li><b>cause</b> : L'exception d'origine ayant causé cette erreur
     * fonctionnelle, si disponible.</li>
     * </ul>
     *
     * @param message {@code String} le message décrivant l'erreur fonctionnelle
     * @param origine {@code Class} la classe source de l'erreur
     * @param cause   {@code Exception} l'exception initiale ayant provoqué cette
     *
     * @see TraitementsExceptions
     * @see ErreurCritique
     * @see ErreurFatale
     */
    public ErreurFonctionnelle(String message, Class<?> origine, Exception cause) {
        super(message, cause); // Appel du constructeur de la classe parente avec le message et la cause
        // Affichage de l'erreur dans une fenêtre d'alerte
        TraitementsExceptions.afficheException(message, origine, "ERREUR FONCTIONNELLE");
    }

    /**
     * Exception personnalisée représentant une erreur fonctionnelle au sein de
     * l'application.
     *
     * <p>
     * Une {@code ErreurFonctionnelle} est utilisée pour signaler un problème lié à
     * une règle métier
     * ou à une action utilisateur incorrecte, sans interrompre brutalement
     * l'exécution de l'application.
     * </p>
     *
     * <p>
     * Lorsqu'une {@code ErreurFonctionnelle} est levée :
     * <ul>
     * <li>Un message d'alerte est affiché à l'utilisateur via
     * {@link TraitementsExceptions}.</li>
     * <li>Le problème est consigné dans les logs de l'application.</li>
     * </ul>
     * </p>
     *
     * <pre>{@code
     * if (configuration == null) {
     *     throw new ErreurFonctionnelle(
     *             "Mauvaise saisi.",
     *             InterfaceUtilisateur.class,
     * }
     * }</pre>
     *
     * @param message {@code String} Le message explicatif destiné à aider
     *                l'utilisateur ou le développeur à comprendre l'erreur.
     * @param origine {@code Class} La classe à partir de laquelle l'erreur est
     *                levée, pour faciliter le traçage dans les logs
     *
     * @see TraitementsExceptions
     * @see ErreurCritique
     * @see ErreurFatale
     */
    public ErreurFonctionnelle(String message, Class<?> origine) {
        super(message, null); // Appel du constructeur de la classe parente avec le message et la cause
        // Affichage de l'erreur dans une fenêtre d'alerte
        TraitementsExceptions.afficheException(message, origine, "ERREUR FONCTIONNELLE");
    }
}
