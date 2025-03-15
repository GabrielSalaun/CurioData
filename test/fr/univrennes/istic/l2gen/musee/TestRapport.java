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

public class TestRapport {
    private Rapport rapport;

    @Before
    public void setUp() {
        rapport = new Rapport();
    }

    @Test
    public void testPanelProperties() {
        assertNotNull(rapport); // verifie que le panel a bien été instancié
        assertEquals(GridLayout.class, rapport.getLayout().getClass()); // verifie que le layout est un GridLayout
        assertEquals(new Color(71, 78, 104), rapport.getBackground()); // verifie que la couleur de fond est bien celle attendue
        assertEquals(new Dimension(360, 100), rapport.getPreferredSize()); // verifie que la taille du panel est bien celle attendue
    }

    @Test
    public void testComponentCount() {
        assertEquals( 2, rapport.getComponentCount()); // verifie que le panel contient bien 2 composants
    }

    @Test
    public void testLabelProperties() {
        Component comp = rapport.getComponent(0);
        assertTrue(comp instanceof JLabel); // verifie que le premier composant est un JLabel
        JLabel titre = (JLabel) comp;
        assertEquals("Rapport :", titre.getText()); // verifie que le texte du JLabel est bien celui attendu
        assertEquals(JLabel.CENTER, titre.getHorizontalAlignment()); // verifie que l'alignement du texte est bien centré
        assertEquals(Color.white, titre.getForeground()); // verifie que la couleur du texte est bien celle attendue
    }

    @Test
    public void testButtonProperties() {
        Component comp = rapport.getComponent(1);
        assertTrue(comp instanceof JButton); // verifie que le deuxième composant est un JButton
        JButton refresh = (JButton) comp;
        assertEquals("Rafraichir", refresh.getText()); // verifie que le texte du JButton est bien celui attendu
    }
}
