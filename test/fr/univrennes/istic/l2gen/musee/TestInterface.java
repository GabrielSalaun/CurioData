package test.fr.univrennes.istic.l2gen.musee;

import org.junit.Test;
import java.awt.Color;
import org.junit.Before;
import javax.swing.JPanel;
import javax.swing.plaf.ColorUIResource;

import static org.junit.Assert.*;

import src.fr.univrennes.istic.l2gen.service.gestion.Traitements;
import src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelRecherche;
import src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelResultat;
import src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelTypeGraphique;
import src.fr.univrennes.istic.l2gen.ui.windows.InterfaceUtilisateur;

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
        Traitements donnees = new Traitements();
        donnees.initialisation();

        frame = new InterfaceUtilisateur(); // creation de la fenetre
        frame.setTraitement(donnees); // initialisation de la fenetre
        frame.initialisation(); // initialisation de la fenetre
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
        assertTrue( panelGauche.getBounds().getHeight() == 720);
    }

    /**
     * Test du panneau de gauche (nombre de composants, de sous-panneaux)
     */
    @Test
    public void testPanelGauche5() {
        assertEquals(6 , panelGauche.getComponentCount());
    }

    /**
     * Test du panneau de gauche (couleur de fond)
     */
    @Test
    public void testPanelGauche6() {
        assertEquals(new ColorUIResource(122, 158, 159), panelGauche.getBackground());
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
        assertTrue(panelDroite.getBounds().getWidth() == 820);
    }

    /**
     * Test du panneau de droite (hauteur)
     */
    @Test
    public void testPanelDroite4() {
        assertTrue(panelDroite.getBounds().getHeight() == 720);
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
        assertEquals(new Color(184, 216, 216), panelDroite.getBackground());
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
        PanelTypeGraphique panelTypeGraphique = InterfaceUtilisateur.getPanelTypeGraphique();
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

     /**
     * Test du panneau de recherche 
     */
    @Test
    public void testPanelRecherche1() {
        // vérifie que le panneau de recherche est bien présent à la 1ère position du panneau de gauche
        PanelRecherche panelRecherche = (PanelRecherche) panelGauche.getComponent(1);
        // vérifie que le panneau de recherche est bien présent
        assertNotNull(panelRecherche);
    }

    /**
     * Test du panneau de type de graphique
     */
    @Test
    public void testPanelTypeGraphique1() {
        // vérifie que le panneau de type de graphique est bien présent à la 2ème position du panneau de gauche
        PanelTypeGraphique panelTypeGraphique = (PanelTypeGraphique) panelGauche.getComponent(2);
        // vérifie que le panneau de type de graphique est bien présent
        assertNotNull(panelTypeGraphique);
    }
    /**
     * Test du panneau de rapport
     */
    @Test
    public void testPanelRapport1() {
        // vérifie que le panneau de rapport est bien présent à la 3ème position du panneau de gauche
        JPanel panelRapport = (JPanel) panelGauche.getComponent(3);
        // vérifie que le panneau de rapport est bien présent
        assertNotNull(panelRapport);
    }
    /**
     * Test du panneau de description
     */
    @Test
    public void testPanelDescription1() {
        // vérifie que le panneau de description est bien présent à la 4ème position du panneau de gauche
        JPanel panelDescription = (JPanel) panelGauche.getComponent(4);
        // vérifie que le panneau de description est bien présent
        assertNotNull(panelDescription);
    }

   
    
}