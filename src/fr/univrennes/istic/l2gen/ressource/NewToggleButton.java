package src.fr.univrennes.istic.l2gen.ressource;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import src.fr.univrennes.istic.l2gen.musee.GestionErreur;
import src.fr.univrennes.istic.l2gen.musee.Propriete;

public class NewToggleButton extends JPanel {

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
     * Constructeur du bouton personnalisé.
     * <p>
     * Crée un bouton personnalisé avec un texte et un effet de bascule.
     * </p>
     */
    public NewToggleButton() {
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

                animationBascule();
                animationChangementCouleur();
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
            int depart; // Position de départ du cercle
            if (isActive) {
                depart = 5; // Si le bouton est activé, le cercle est à gauche
            } else {
                depart = getWidth() - 30; // Sinon, le cercle est à droite
            }

            int fin;
            if (isActive) { // Si le bouton est activé
                fin = getWidth() - 30; // Si le bouton est activé, le cercle doit aller à droite
            } else {
                fin = 5; // Sinon, le cercle doit aller à gauche
            }

            int etape;
            if (fin > depart) { // Si le cercle doit aller à droite
                etape = 2; // Pas de 2 pixels
            } else { // Sinon, le cercle doit aller à gauche
                etape = -2; // Pas de -2 pixels
            }

            for (int AxeX = depart; (etape > 0 ? AxeX <= fin : AxeX >= fin); AxeX += etape) {
                rondX = AxeX; // Coordonnée X du cercle à un instant t
                repaint(); // Redessine le bouton
                try {
                    Thread.sleep(5); // Attente de 5 ms pour l'animation
                } catch (InterruptedException e) {
                    GestionErreur.logException("Erreur lors de l'animation du ToogleBouton.", getClass(), e);
                }
            }
        }).start(); // Démarre le thread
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
                couleurDepart = Propriete.getColorOff(); // Si le bouton est activé, la couleur de départ est rouge
            } else {
                couleurDepart = Propriete.getColorOn(); // Sinon, la couleur de départ est verte
            }
            Color couleurFin;
            if (isActive) { // Si le bouton est activé
                couleurFin = Propriete.getColorOn(); // Si le bouton est activé, la couleur de fin est verte
            } else {
                couleurFin = Propriete.getColorOff(); // Sinon, la couleur de fin est rouge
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
                    GestionErreur.logException("Erreur lors de l'animation du changement de couleur du ToogleBouton.",
                            getClass(), e);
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
        bouton.fillOval(rondX, 5, 20, 20); // Dessin du cercle

        // Texte du bouton en arriere-plan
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
