package test.fr.univrennes.istic.l2gen.musee;

import static org.junit.Assert.*;
import java.awt.Color;
import java.awt.Component;
import java.awt.GridLayout;
import java.awt.Dimension;
import org.junit.Before;
import org.junit.Test;
import javax.swing.JButton;
import javax.swing.JLabel;
import src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelFinition;
import src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelResultat;
import javax.swing.plaf.ColorUIResource;

/**
 * Test de la classe Rapport
 * test des composants du panel
 *  
 */
public class TestFinition {
    /**
     * PanelRafraichir à tester
     */
    private PanelFinition rafraichir;

    @Before
    public void setUp() {
        PanelResultat panelDroite = new PanelResultat(Color.white);
        rafraichir = new PanelFinition(panelDroite);
    }

    /**
     * Test des propriétés du panel
     * verifie que le panel a bien été instancie
     */
    @Test
    public void testPanelProperties1() {
        assertNotNull(rafraichir); 
         
    }

    /**
     * Test des propriétés du panel
     * verifie que le layout du panel est bien un GridLayout
     */
    @Test
    public void testPanelProperties2() {
        assertEquals(GridLayout.class, rafraichir.getLayout().getClass()); 
    }

    /**
     * Test des propriétés du panel
     * verifie que la couleur de fond du panel est bien celle attendue
     */
    @Test
    public void testPanelProperties3() {
        assertEquals(new ColorUIResource(238, 238, 238), rafraichir.getBackground()); 

    }

    /**
     * Test des propriétés du panel
     * verifie que la taille du panel est bien celle attendue
     */
    @Test
    public void testPanelProperties4() {
        assertEquals(new Dimension(360, 100), rafraichir.getPreferredSize());
    }



        
    /**
     * Test du nombre de composants
     * verifie que le panel contient bien 3 composants
     */
    @Test
    public void testComponentCount() {
        assertEquals( 3, rafraichir.getComponentCount()); 
    }
    
    /**
     * Test des propriétés des composants
     * verifie que le premier composant est un JLabel
     */
    @Test
    public void testLabelProperties() {
        Component comp = rafraichir.getComponent(0);
        assertTrue(comp instanceof JLabel); 
         
    }
    /**
     * verifie que le texte du JLabel est bien celui attendu
     */
    @Test
    public void testLabelProperties2() {
        Component comp = rafraichir.getComponent(0);
        JLabel titre = (JLabel) comp;
        assertEquals("Finition :", titre.getText()); 
    
    }

    /**
     * verifie que l'alignement du texte est bien centré
     */
    @Test
    public void testLabelProperties3() {
        Component comp = rafraichir.getComponent(0);
        JLabel titre = (JLabel) comp;
        assertEquals(JLabel.CENTER, titre.getHorizontalAlignment()); 
    }

    /**
     * verifie que la couleur du texte est bien celle attendue
     */
    @Test
    public void testLabelProperties4() {
        Component comp = rafraichir.getComponent(0);
        JLabel titre = (JLabel) comp;
        assertEquals(new ColorUIResource(51, 51, 51), titre.getForeground());
    }



    /**
     * Test des propriétés des composants
     * verifie que le deuxième composant est un JButton
     */
    @Test
    public void testButtonProperties1() {
        Component comp = rafraichir.getComponent(1);
        assertTrue(comp instanceof JButton); 
        
    }

}
