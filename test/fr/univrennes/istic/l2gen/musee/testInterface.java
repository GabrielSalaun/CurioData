package test.fr.univrennes.istic.l2gen.musee;

import org.junit.Test;

//import ressource.PanelRecherche;
//import ressource.PanelTypeGraphique;
import ressource.InterfaceR;
import static org.junit.Assert.*;
import org.junit.Before;

/**
 * Test de l'interface
 * test de la fenetre
 * 
 */
public class testInterface {
    //private PanelRecherche panelRecherche;
    //private PanelTypeGraphique panelTypeGraphique;
    private InterfaceR window;


    @Before
    public void setUp() {
        window = new InterfaceR();
        
    }
    
    /**
     * Test de la fonction testFrameIsDisplayed
     * vérifie que la fenetre est bien affichée
     */
    @Test
    public void testFrameIsDisplayed() {
        assertTrue(window.isVisible()); // verifie que la fenetre s'affiche
        //assertEquals("Application Musée", window.getTitle()); // verifie le titre (pas de getter)
    }

  
}

