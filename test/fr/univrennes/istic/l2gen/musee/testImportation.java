package test.fr.univrennes.istic.l2gen.musee;

import java.io.File;
import java.nio.file.Files;
import org.junit.Test;
import static org.junit.Assert.*;

import src.fr.univrennes.istic.l2gen.musee.Importation;

public class testImportation {

    
    private static final String FICHIER_JSON = "musees.json";
    File fichier = new File(FICHIER_JSON);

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
}
