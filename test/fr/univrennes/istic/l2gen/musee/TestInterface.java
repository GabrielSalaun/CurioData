package test.fr.univrennes.istic.l2gen.musee;

import org.junit.Test;

//import ressource.PanelRecherche;
//import ressource.PanelTypeGraphique;
import ressource.InterfaceUtilisateur;
import static org.junit.Assert.*;
import org.junit.Before;

/**
 * Test de l'interface
 * test de la fenetre
 * 
 */
public class TestInterface {
    //private PanelRecherche panelRecherche;
    //private PanelTypeGraphique panelTypeGraphique;
    private InterfaceUtilisateur window;


    @Before
    public void setUp() {
        window = new InterfaceUtilisateur();
        
    }
    
    /**
     * Test de la fonction testFrameIsDisplayed
     * vérifie que la fenetre est bien affichée
     */
    @Test
    public void testFrameIsDisplayed() {
        assertTrue(window.isVisible()); // verifie que la fenetre s'affiche
    }

    /**
     * Test de la fonction testTitre
     * vérifie que le titre de la fenetre est bien celui attendu
     */
    @Test
    public void testTitre() {
        assertEquals("Application Musée", window); // verifie le titre (pas de getter)
    }




  
}

