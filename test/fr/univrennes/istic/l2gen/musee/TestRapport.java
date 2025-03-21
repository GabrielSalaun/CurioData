package test.fr.univrennes.istic.l2gen.musee;
import static org.junit.Assert.*;
import java.awt.Color;
import java.awt.Component;
import javax.swing.JButton;
import javax.swing.JLabel;
import java.awt.GridLayout;
import java.awt.Dimension;
import org.junit.Before;
import org.junit.Test;

import src.fr.univrennes.istic.l2gen.ressource.*;

/**
 * Test de la classe Rapport
 * test des composants du panel
 *  
 */
public class TestRapport {
    private PanelRapport rapport;
    private PanelResultat panelD;

    @Before
    public void setUp() {
        Color resultBackground = new Color(107, 114, 142);
        panelD = new PanelResultat(resultBackground, new String[] { "Bretagne", "Ile-de-France" },
                new String[] { "Cantal", "Cher", "Jura" });
        rapport = new PanelRapport(panelD);
    }

    /**
     * Test des propriétés du panel
     * verifie que le panel a bien été instancie
     */
    @Test
    public void testPanelProperties1() {
        assertNotNull(rapport); 
         
    }

    /**
     * Test des propriétés du panel
     * verifie que le layout du panel est bien un GridLayout
     */
    @Test
    public void testPanelProperties2() {
        assertEquals(GridLayout.class, rapport.getLayout().getClass()); 
    }

    /**
     * Test des propriétés du panel
     * verifie que la couleur de fond du panel est bien celle attendue
     */
    @Test
    public void testPanelProperties3() {
        assertEquals(new Color(71, 78, 104), rapport.getBackground()); 

    }

    /**
     * Test des propriétés du panel
     * verifie que la taille du panel est bien celle attendue
     */
    @Test
    public void testPanelProperties4() {
        assertEquals(new Dimension(360, 100), rapport.getPreferredSize());
    }



        
    /**
     * Test du nombre de composants
     * verifie que le panel contient bien 2 composants
     */
    @Test
    public void testComponentCount() {
        assertEquals( 2, rapport.getComponentCount()); 
    }
    
    /**
     * Test des propriétés des composants
     * verifie que le premier composant est un JLabel
     */
    @Test
    public void testLabelProperties() {
        Component comp = rapport.getComponent(0);
        assertTrue(comp instanceof JLabel); 
         
    }
    /**
     * verifie que le texte du JLabel est bien celui attendu
     */
    @Test
    public void testLabelProperties2() {
        Component comp = rapport.getComponent(0);
        JLabel titre = (JLabel) comp;
        assertEquals("Rapport :", titre.getText()); 
    
    }

    /**
     * verifie que l'alignement du texte est bien centré
     */
    @Test
    public void testLabelProperties3() {
        Component comp = rapport.getComponent(0);
        JLabel titre = (JLabel) comp;
        assertEquals(JLabel.CENTER, titre.getHorizontalAlignment()); 
    }

    /**
     * verifie que la couleur du texte est bien celle attendue
     */
    @Test
    public void testLabelProperties4() {
        Component comp = rapport.getComponent(0);
        JLabel titre = (JLabel) comp;
        assertEquals(Color.white, titre.getForeground());
    }



    /**
     * Test des propriétés des composants
     * verifie que le deuxième composant est un JButton
     */
    @Test
    public void testButtonProperties1() {
        Component comp = rapport.getComponent(1);
        assertTrue(comp instanceof JButton); 
        
    }
    /**
     * verifie que le texte du JButton est bien celui attendu
     */
    @Test
    public void testButtonProperties2() {
        Component comp = rapport.getComponent(1);
        JButton refresh = (JButton) comp;
        assertEquals("Rafraichir", refresh.getText()) ;
    }
}
