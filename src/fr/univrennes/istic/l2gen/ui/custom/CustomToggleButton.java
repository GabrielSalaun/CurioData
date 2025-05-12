package src.fr.univrennes.istic.l2gen.ui.custom;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurCritique;

/**
 * La classe {@code CustomToggleButton} représente un composant graphique
 * personnalisé simulant un bouton à bascule (toggle).
 * <p>
 * Cette classe hérite de {@link JPanel} et offre une représentation visuelle
 * intuitive d’un bouton activé/désactivé avec une animation fluide d’un curseur
 * circulaire qui glisse horizontalement selon l’état du bouton. Elle permet
 * également d’afficher un libellé associé à l’état et de notifier les auditeurs
 * via un {@code ActionListener}.
 * </p>
 *
 * <h3>Fonctionnalités :</h3>
 * <ul>
 * <li>Affichage personnalisé (cercle glissant, texte, couleurs
 * configurables).</li>
 * <li>Changement d'état à chaque clic de souris (actif/inactif).</li>
 * <li>Écouteurs d'action supportés pour capturer les changements d’état.</li>
 * <li>Conçu pour une intégration facile dans des interfaces graphiques
 * Swing.</li>
 * </ul>
 *
 * <h3>Exemple d'utilisation :</h3>
 * 
 * <pre>{@code
 * CustomToggleButton toggle = new CustomToggleButton();
 * toggle.addActionListener(e -> System.out.println("État changé : " + toggle.isSelected()));
 * panel.add(toggle);
 * }</pre>
 *
 * @author CurioData
 * @version 1.0
 * @see javax.swing.JPanel
 * @see java.awt.event.ActionListener
 */
public class CustomToggleButton extends JPanel {

    /**
     * Booléen indiquant si le bouton est activé ou non.
     */
    private boolean isActive = false;

    /**
     * Position du cercle du bouton sur l'axe X.
     */
    private int rondX = 5;

    /**
     * Couleur actuelle du bouton (par défaut rouge).
     */
    private Color couleurActuelle = new Color(200, 50, 50);

    /**
     * Texte affiché sur le bouton (par défaut désactivé).
     */
    private String texte = "DÉSACTIVÉ";

    /**
     * Couleurs utilisées pour l'animation de changement de couleur.
     */
    private static Color colorOff = new Color(200, 50, 50); // Rouge

    /**
     * Couleur utilisée lorsque le bouton est activé (vert).
     */
    private static Color colorON = new Color(76, 175, 80); // Vert

    /**
     * Constructeur du bouton personnalisé.
     * <p>
     * Crée un bouton personnalisé avec un texte et un effet de bascule.
     * </p>
     */
    public CustomToggleButton() {
        setPreferredSize(new Dimension(80, 30)); // Taille du toggle Button
        setOpaque(false); // Permet de voir l'arrière-plan

        // Gestion du clic pour basculer l'état
        addMouseListener(new MouseAdapter() { // Ajout d'un écouteur de clic
            @Override
            public void mouseClicked(MouseEvent e) {
                isActive = !isActive; // Inversion de l'état
                if (isActive) { // Changement du texte
                    texte = "ACTIVÉ";
                } else {
                    texte = "DÉSACTIVÉ";
                }

                animationBascule(); // Animation du basculement
                animationChangementCouleur(); // Animation du changement de couleur
                repaint(); // Redessine le bouton
            }
        });
    }

    /**
     * Animation du basculement du bouton.
     * <p>
     * Cette méthode permet de réaliser l'animation du basculement du bouton. Elle*
     * est appelée lors d'un clic sur le bouton.
     * </p>
     * 
     * @throws InterruptedException si le thread est interrompu pendant l'attente de
     *                              l'animation.
     */
    private void animationBascule() {
        new Thread(() -> { // Création d'un nouveau thread pour l'animation (évite de bloquer l'interface)
            int depart = getDepart(); // Position de départ du cercle
            int fin = getFin(); // Position de fin du cercle
            int etape = getEtape(depart, fin); // Étape du cercle (sens de déplacement)

            for (int AxeX = depart; (etape > 0 ? AxeX <= fin : AxeX >= fin); AxeX += etape) {
                rondX = AxeX; // Coordonnée X du cercle à un instant t
                repaint(); // Redessine le bouton
                try {
                    Thread.sleep(5); // Attente de 5 ms pour l'animation
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt(); // Arrêt du thread en cas d'interruption
                    throw new ErreurCritique(
                            "Veuillez vérifier la configuration ou les paramètres fournis.",
                            CustomToggleButton.class,
                            new InterruptedException("Le thread a été interrompu"));

                } catch (Exception e) {
                    throw new ErreurCritique(
                            "Veuillez vérifier la configuration ou les paramètres fournis.",
                            CustomToggleButton.class,
                            new Exception("Erreur inattendue lors de l'animation du basculement"));
                }
            }
        }).start(); // Démarre le thread
    }

    /**
     * Calcul de la position de départ du cercle.
     * <p>
     * Cette méthode permet de calculer la position de départ du cercle en
     * fonction de l'état du bouton.
     * </p>
     * 
     * @return la position de départ du cercle.
     */
    private int getDepart() {
        if (isActive) {
            return 0;
        } else {
            // Si le bouton est désactivé, on le place à la fin du bouton
            // getWidth() retourne la largeur du bouton
            return getWidth() - 30;
        }
    }

    /**
     * Calcul de la position de fin du cercle.
     * <p>
     * Cette méthode permet de calculer la position de fin du cercle en fonction de
     * l'état du bouton.
     * </p>
     * 
     * @return la position de fin du cercle.
     */
    private int getFin() {
        if (isActive) {
            // Si le bouton est activé, on le place au début du bouton
            // getWidth() retourne la largeur du bouton
            return getWidth() - 25;
        } else {
            return 5;
        }
    }

    /**
     * Calcul de l'étape du cercle.
     * <p>
     * Cette méthode permet de calculer l'étape du cercle en fonction de la
     * position de départ et de fin.
     * </p>
     * 
     * @param depart la position de départ du cercle.
     * @param fin    la position de fin du cercle.
     * @return l'étape du cercle.
     */
    private int getEtape(int depart, int fin) {
        if (fin > depart) {
            return 2;
        } else {
            return -2;
        }
    }

    /**
     * Animation du changement de couleur du bouton.
     * <p>
     * Cette méthode permet de réaliser l'animation du changement de couleur du
     * bouton. Elle est appelée lors d'un clic sur le bouton.
     * </p>
     * 
     * @throws InterruptedException si le thread est interrompu pendant l'attente de
     *                              l'animation.
     */
    private void animationChangementCouleur() {
        new Thread(() -> { // Création d'un nouveau thread pour l'animation (évite de bloquer l'interface)
            int etape = 30; // Nombre d'étapes pour le dégradé
            Color couleurDepart;
            if (isActive) { // Si le bouton est activé
                couleurDepart = colorOff; // Si le bouton est activé, la couleur de départ est rouge
            } else {
                couleurDepart = colorON; // Sinon, la couleur de départ est verte
            }
            Color couleurFin;
            if (isActive) { // Si le bouton est activé
                couleurFin = colorON; // Si le bouton est activé, la couleur de fin est verte
            } else {
                couleurFin = colorOff; // Sinon, la couleur de fin est rouge
            }

            for (int i = 0; i <= etape; i++) { // Pour chaque étape du dégradé
                float ratio = (float) i / etape; // Calcul du ratio pour le dégradé

                // Calcul de la couleur actuelle en fonction du ratio en utilisant la formule de
                // la moyenne pondérée
                int red = (int) (couleurDepart.getRed() * (1 - ratio) + couleurFin.getRed() * ratio);
                int green = (int) (couleurDepart.getGreen() * (1 - ratio) + couleurFin.getGreen() * ratio);
                int blue = (int) (couleurDepart.getBlue() * (1 - ratio) + couleurFin.getBlue() * ratio);

                couleurActuelle = new Color(red, green, blue); // Actualisation de la couleur
                repaint(); // Redessine le bouton
                try {
                    Thread.sleep(20); // Attente de 20 ms pour l'animation
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt(); // Arrêt du thread en cas d'interruption
                    throw new ErreurCritique(
                            "Veuillez vérifier la configuration ou les paramètres fournis.",
                            CustomToggleButton.class,
                            new InterruptedException("Le thread a été interrompu"));

                } catch (Exception e) {
                    throw new ErreurCritique(
                            "Veuillez vérifier la configuration ou les paramètres fournis.",
                            CustomToggleButton.class,
                            new Exception("Erreur inattendue lors de l'animation du changement de couleur"));
                }
            }
        }).start(); // Démarre le thread
    }

    /**
     * Méthode de dessin du bouton.
     * <p>
     * Cette méthode permet de dessiner le bouton personnalisé.
     * </p>
     * 
     * @param graphics objet Graphics pour dessiner le bouton.
     */
    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics); // Appel de la méthode paintComponent de la classe mère
        Graphics2D bouton = (Graphics2D) graphics; // Conversion de l'objet Graphics en Graphics2D
        bouton.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Arrière-plan du bouton et position du cercle
        bouton.setColor(couleurActuelle);
        // Dessin du rectangle
        bouton.fillRoundRect(0, 0, getWidth(), getHeight(), getHeight(), getHeight());

        // Dessin du cercle
        bouton.setColor(Color.WHITE); // Couleur du cercle
        bouton.fillOval(rondX, 6, 20, 20); // Dessin du cercle

        // Texte du bouton en arrière-plan
        bouton.setColor(Color.WHITE); // Couleur du texte
        bouton.setFont(new Font("Arial", Font.BOLD, 12));
        // Calcul de la position du texte pour le centrer
        Font font = new Font("Arial", Font.BOLD, 12);
        bouton.setFont(font);

        // Calcul de la position du texte pour le centrer
        // stringWidth retourne la longueur du texte en pixels
        int longueurTexte = bouton.getFontMetrics(font).stringWidth(texte);
        // getAscent retourne la hauteur du texte en pixels
        int hauteurTexte = bouton.getFontMetrics(font).getAscent();
        int x = (getWidth() - longueurTexte) / 2; // Position du texte centré
        int y = (getHeight() + hauteurTexte) / 2; // Position du texte centré
        bouton.drawString(texte, x, y); // Dessin du texte centré
    }

    /**
     * Getter de l'état du bouton.
     * <p>
     * Cette méthode permet de récupérer l'état du bouton.
     * </p>
     * 
     * @return true si le bouton est activé, false sinon.
     */
    public boolean isActive() {
        return isActive;
    }
}
