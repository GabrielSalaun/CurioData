package test.fr.univrennes.istic.l2gen.musee;

import org.junit.Test;
import java.awt.Color;
import org.junit.Before;
import javax.swing.JPanel;
import static org.junit.Assert.*;
import src.fr.univrennes.istic.l2gen.ressource.*;
import src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.InterfaceUtilisateur;
import src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.PanelRecherche;
import src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.PanelResultat;
import src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.PanelTypeGraphique;

/**
 * Test de l'interface
 * test de la fenetre
 */
public class TestInterface {

    /**
     * La fenetre de l'application
     */
    private InterfaceUtilisateur frame;

    /**
     * Le panneau de droite dans la fenetre de l'application.
     * <p>
     * Ce panneau contient les critères de recherche, le type de graphique et le rapport.
     * </p>
     */
    private PanelResultat panelDroite;

    /**
     * Le panneau de gauche dans la fenetre de l'application.
     * <p>
     * Ce panneau contient les résultats de la recherche.
     * </p>
     */
    private JPanel panelGauche;

    /**
     * Initialisation des tests
     */
    @Before
    public void setUp() {
        frame = new InterfaceUtilisateur(); // creation de la fenetre
        frame.lancerPanels(); // creation des panneaux

        panelGauche = frame.getPanelGauche(); // recuperation du panneau de gauche
        panelDroite = frame.getPanelDroit(); // recuperation du panneau de droite
    }
    
    /**
     * Test de la fenetre (non null)
     */
    @Test
    public void testFrame() {
        assertNotNull(frame);
    }

    /**
     * Test de la fenetre (visible)
     */
    @Test
    public void testFrame1() {
        assertTrue(frame.isVisible()); // verifie que la fenetre s'affiche
    }
    
    /**
     * Test du panneau de gauche (non null)
     */
    @Test
    public void testPanelGauche() {
        assertNotNull(panelGauche);
    }

    /**
     * Test du panneau de gauche (position x)
     */
    @Test
    public void testPanelGauche1() {
        assertTrue(panelGauche.getBounds().getX() == 0);
    }

    /**
     * Test du panneau de gauche (position y)
     */
    @Test
    public void testPanelGauche2() {
        assertTrue(panelGauche.getBounds().getY() == 0);
    }

    /**
     * Test du panneau de gauche (largeur)
     */
    @Test
    public void testPanelGauche3() {
        assertTrue(panelGauche.getBounds().getWidth() == 360);
    }

    /**
     * Test du panneau de gauche (hauteur)
     */
    @Test
    public void testPanelGauche4() {
        assertTrue(panelGauche.getBounds().getHeight() == 680);
    }

    /**
     * Test du panneau de gauche (nombre de composants, de sous-panneaux)
     */
    @Test
    public void testPanelGauche5() {
        assertEquals(4, panelGauche.getComponentCount());
    }

    /**
     * Test du panneau de gauche (couleur de fond)
     */
    @Test
    public void testPanelGauche6() {
        assertEquals(new Color(80, 87, 122), panelGauche.getBackground());
    }

    /**
     * Test du panneau de droite (non null)
     */
    @Test
    public void testPanelDroite() {
        assertNotNull(panelDroite);
    }

    /**
     * Test du panneau de droite (position x)
     */
    @Test
    public void testPanelDroite1() {
        assertTrue(panelDroite.getBounds().getX() == 360);
    }

    /**
     * Test du panneau de droite (position y)
     */
    @Test
    public void testPanelDroite2() {
        assertTrue(panelDroite.getBounds().getY() == 0);
    }

    /**
     * Test du panneau de droite (largeur)
     */
    @Test
    public void testPanelDroite3() {
        assertTrue(panelDroite.getBounds().getWidth() == 713);
    }

    /**
     * Test du panneau de droite (hauteur)
     */
    @Test
    public void testPanelDroite4() {
        assertTrue(panelDroite.getBounds().getHeight() == 681);
    }

    /**
     * Test du panneau de droite (nombre de composants, de sous-panneaux)
     */
    @Test
    public void testPanelDroite5() {
        assertEquals(3, panelDroite.getComponentCount());
    }

    /**
     * Test du panneau de droite (couleur de fond)
     */
    @Test
    public void testPanelDroite6() {
        assertEquals(new Color(107, 114, 142), panelDroite.getBackground());
    }

    /**
     * Test du panneau de recherche (non null)
     */
    @Test
    public void testPanelRecherche() { 
        PanelRecherche panelRecherche = frame.getPanelRecherche();
        assertNotNull(panelRecherche);
    }

    /**
     * Test du panneau de type de graphique (non null)
     */
    @Test
    public void testPanelTypeGraphique() {
        PanelTypeGraphique panelTypeGraphique = frame.getPanelTypeGraphique();
        assertNotNull(panelTypeGraphique);
    }

    /**
     * Test du panneau de rapport (non null)
     */
    @Test
    public void testPanelRapport() {
        JPanel panelRapport = (JPanel) panelGauche.getComponent(2);
        assertNotNull(panelRapport);
    }

    /**
     * Test du panneau de description (non null)
     */
    @Test
    public void testPanelDescription() {
        // vérifie que le panneau de description est bien présent à la position 3
        JPanel panelDescription = (JPanel) panelGauche.getComponent(3);
        assertNotNull(panelDescription);
    }
}