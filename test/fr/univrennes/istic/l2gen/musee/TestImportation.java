package test.fr.univrennes.istic.l2gen.musee;

import java.io.File;
import java.nio.file.Files;

import org.junit.After;
import org.junit.Test;
import static org.junit.Assert.*;

import src.fr.univrennes.istic.l2gen.musee.Importation;
/**
 * Test de la classe Importation
 * test de la fonction telechargerJSON
 * verification du texte du fichier
 * 
 */
public class TestImportation {

    /**
     * Nom du fichier JSON
     */
    private static final String FICHIER_JSON = "musees.json";
    File fichier = new File(FICHIER_JSON);

    /**
     * Test de la fonction telechargerJSON
     * vérifie que le fichier est bien téléchargé
     * et qu'il n'est pas vide
     */
    @Test
    public void testTelechargerJSON() {
        // supprime le fichier s'il existe
        File fichier = new File(FICHIER_JSON);
        if (fichier.exists()) {
            fichier.delete();
        }
        // appel la fonction 
        Importation.telechargerJSON();
        // regarde si le fichier existe et n'est pas vide
        assertTrue(fichier.exists());
        assertTrue(fichier.length() > 0);
        
        
    }
    
    /**
     * Test de la fonction lireJSON
     * vérifie que le fichier est bien du JSON en regardant 
     * les premiers caractères
     */
    @Test
    public void testLireJSON() {
       // voir si c'est bien du jason
       try {
        String contenu = Files.readString(fichier.toPath());
            assertTrue(contenu.startsWith("{") || contenu.startsWith("["));
        } 
        catch (Exception e) {
            fail("erreur lors de la lecture du fichier JSON !");
        }
    }

    @After
    public void tearDown() {
        // supprime le fichier s'il existe
        if (fichier.exists()) {
            fichier.delete();
        }
    }
}
