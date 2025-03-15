package test.fr.univrennes.istic.l2gen.musee;
import ressource.Rapport;
import static org.junit.Assert.*;

import java.awt.Color;
import java.awt.Component;
import javax.swing.JButton;
import javax.swing.JLabel;
import java.awt.GridLayout;
import java.awt.Dimension;
import org.junit.Before;
import org.junit.Test;

/**
 * Test de la classe Rapport
 * test des composants du panel
 *  
 */
public class TestRapport {
    private Rapport rapport;

    @Before
    public void setUp() {
        rapport = new Rapport();
    }

    /**
     * Test des propriétés du panel
     * verifie que le panel a bien été instancié
     * verifie que le layout est un GridLayout
     * verifie que la couleur de fond est bien celle attendue
     * verifie que la taille du panel est bien celle attendue
     */
    @Test
    public void testPanelProperties() {
        assertNotNull(rapport); 
        assertEquals(GridLayout.class, rapport.getLayout().getClass()); 
        assertEquals(new Color(71, 78, 104), rapport.getBackground()); 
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
     * verifie que le texte du JLabel est bien celui attendu
     * verifie que l'alignement du texte est bien centré
     * verifie que la couleur du texte est bien celle attendue
     */
    @Test
    public void testLabelProperties() {
        Component comp = rapport.getComponent(0);
        assertTrue(comp instanceof JLabel); 
        JLabel titre = (JLabel) comp;
        assertEquals("Rapport :", titre.getText()); 
        assertEquals(JLabel.CENTER, titre.getHorizontalAlignment()); 
        assertEquals(Color.white, titre.getForeground()); 
    }

    /**
     * Test des propriétés des composants
     * verifie que le deuxième composant est un JButton
     * verifie que le texte du JButton est bien celui attendu
     */
    @Test
    public void testButtonProperties() {
        Component comp = rapport.getComponent(1);
        assertTrue(comp instanceof JButton); 
        JButton refresh = (JButton) comp;
        assertEquals("Rafraichir", refresh.getText());
    }
}
