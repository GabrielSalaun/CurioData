package src.fr.univrennes.istic.l2gen.exceptions;

/**
 * Exception personnalisée représentant une erreur fatale empêchant la poursuite
 * de l'exécution de l'application.
 *
 * <p>
 * L' {@code ErreurFatale} est levée lorsqu'un événement critique survient, tel
 * qu'une corruption de données,
 * une perte irrémédiable d'informations, ou une erreur bloquante lors de
 * l'initialisation.
 * </p>
 *
 * <p>
 * Lorsqu'une {@link #ErreurFatale(String, Class, Exception)} est déclenchée :
 * <ul>
 * <li>Un message d'alerte est affiché à l'utilisateur via
 * {@link TraitementsExceptions}.</li>
 * <li>L'erreur est enregistrée dans un fichier de log pour analyse
 * ultérieure.</li>
 * <li>Le programme est arrêté immédiatement après le traitement de
 * l'erreur.</li>
 * </ul>
 * </p>
 *
 * <h3>Exemple d'utilisation :</h3>
 * 
 * <pre>{@code
 * try {
 *     initialiserApplication();
 * } catch (Exception e) {
 *     throw new ErreurFatale(
 *           "Veuillez vérifier la configuration de l'application.", 
 *           InitialisationService.class, 
 *           new Exception("Erreur d'initialisation"));
 * *     );     
 * }
 * }</pre>
 *
 * @see TraitementsExceptions
 * @see ErreurCritique
 * @see ErreurFonctionnelle
 * @author CurioData
 * @version 1.0
 */
public class ErreurFatale extends RuntimeException {

    /**
     * Etat de l'application : mode test ou mode normal.
     * <p>
     * Cette variable indique si l'application est en mode test ou non.
     * Elle est utilisée pour déterminer le comportement de l'application
     * lorsqu'une erreur fatale se produit.
     * </p>
     */
    private static boolean modeTest = false; // Indicateur de mode test

    /**
     * Définit le mode de test de l'application.
     * <p>
     * Cette méthode permet de configurer l'application pour fonctionner en mode
     * test. Cela permet de simuler des erreurs fatales sans arrêter l'application.
     * En mode test, l'application ne se ferme pas après le traitement de l'erreur
     * fatale.
     * </p>
     *
     * @param modeTest {@code true} pour activer le mode test, {@code false} pour
     *                 désactiver.
     */
    public static void setModeTest(boolean modeTest) {
        ErreurFatale.modeTest = modeTest; // Mise à jour de l'état du mode test
    }

    /**
     * Représente une erreur fatale nécessitant l'arrêt immédiat de l'application.
     *
     * <p>
     * Cette exception est utilisée lorsqu'une situation critique empêche
     * l'application de continuer à fonctionner normalement.
     * </p>
     *
     * <p>
     * Lorsqu'une {@code ErreurFatale} est levée :
     * <ul>
     * <li>Un message d'erreur est affiché à l'utilisateur via une boîte de
     * dialogue.</li>
     * <li>L'erreur est enregistrée dans un fichier de log.</li>
     * <li>L'application est arrêtée via {@code System.exit(1)}.</li>
     * </ul>
     * </p>
     *
     * <h3>Exemples d'utilisation :</h3>
     *
     * <pre>{@code
     * try {
     *     // Code susceptible de provoquer une erreur critique
     * } catch (Exception e) {
     *     throw new ErreurFatale(
     *             "Veuillez vérifier la configuration de l'application.",
     *             MaClasse.class,
     *             new Exception("Erreur de configuration"));
     * }
     * }</pre>
     *
     * <pre>{@code
     * if (configuration == null) {
     *     throw new ErreurFatale(
     *             "Configuration introuvable.",
     *             ConfigurationLoader.class,
     *             new NullPointerException("Configuration est null"));
     * }
     * }</pre>
     *
     * @param message Le message destiné à l'utilisateur pour expliquer l'erreur.
     * @param origine La classe où l'erreur a été détectée.
     * @param cause   L'exception sous-jacente ayant causé cette erreur fatale (peut
     *                être {@code null}).
     * 
     * @see TraitementsExceptions
     * @see ErreurCritique
     * @see ErreurFonctionnelle
     */
    public ErreurFatale(String message, Class<?> origine, Exception cause) {
        super(message, cause); // Appel du constructeur de la classe parente avec le message et la cause
        // Affichage de l'erreur dans une fenêtre d'alerte
        TraitementsExceptions.afficheException(message, origine, "FATALE");
        // Écriture de l'erreur dans un fichier de log
        TraitementsExceptions.ecritureException(message, origine, cause, "FATALE");

        if (!modeTest) {
            // Si le mode test n'est pas activé, on arrête l'application
            System.exit(1); // Arrêt de l'application
        }
    }
}
