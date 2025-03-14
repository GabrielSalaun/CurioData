package test.fr.univrennes.istic.l2gen.musee;

import org.junit.Test;

import ressource.PanelRecherche;
import ressource.PanelTypeGraphique;
import ressource.InterfaceR;
import static org.junit.Assert.*;
import org.junit.Before;
import javax.swing.*;

public class testInterface {
    private PanelRecherche panelRecherche;
    private PanelTypeGraphique panelTypeGraphique;
    private InterfaceR window;

    @Before
    public void setUp() {
        window = new InterfaceR();
        
    }

    @Test
    public void testFrameIsDisplayed() {
        assertTrue(window.isVisible()); // verifie que la fenetre s'affiche
        //assertEquals("Application Musée", window.getTitle()); // verifie le titre (pas de getter)
    }

  
}

