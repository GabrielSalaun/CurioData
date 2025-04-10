package test.fr.univrennes.istic.l2gen.musee;

import java.io.File;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import src.fr.univrennes.istic.l2gen.constants.Propriete;
import src.fr.univrennes.istic.l2gen.service.gestion.Traitements;
import src.fr.univrennes.istic.l2gen.service.importation.Importation;

/**
 * Test de la classe Importation
 * test de la fonction telechargerJSON
 * verification du texte du fichier
 * 
 */
public class TestImportation {

    /**
     * Chemin du fichier test JSON local
     */
    File localFichier;

    @Before
    public void setUp() {
        localFichier = new File(Propriete.getCheminTestImportationJson());   
    }

    /**
     * Test de la fonction telechargerJSON
     * verifie que le fichier est bien téléchargé
     */
    @Test
    public void testTelechargerJSON() {
        // supprime le fichier s'il existe
        File fichier = new File(Propriete.getCheminTestImportationJson());
        if (fichier.exists()) {
            fichier.delete();
        }
        // appel la fonction 
        Importation.telechargerJSON(Propriete.getCheminTestImportationJson());
        // regarde si le fichier existe et n'est pas vide
        assertTrue(fichier.exists());    
    }

    /**
     * Test de la fonction telechargerJSON
     * verifie que le fichier telecharger n'est pas vide
     */
    @Test
    public void testTelechargerJSON2() {
        // supprime le fichier s'il existe
        File fichier = new File(Propriete.getCheminTestImportationJson());
        if (fichier.exists()) {
            fichier.delete();
        }
        // appel la fonction 
        Importation.telechargerJSON(Propriete.getCheminTestImportationJson());
        // regarde si le fichier existe et n'est pas vide
        assertTrue(fichier.length() > 0);
    }

    /**
     * Test si le fichier existe 
     */
    @Test
    public void testBienJson1() {
        String contenu = Traitements.lireFichier(localFichier.getAbsolutePath());
        assertNotNull(contenu);
    }
    
    /**
     * Test si le fichier n'est pas vide
     */
    @Test
    public void testBienJson2() {
        String contenu = Traitements.lireFichier(localFichier.getAbsolutePath());
        assertTrue(contenu.length() > 0);
    }

    /**
     * Test si le fichier est bien un fichier ecrit en json
     */
    @Test
    public void testBienJson3() {
        String contenu = Traitements.lireFichier(localFichier.getAbsolutePath());
        assertTrue( contenu.startsWith("["));
    }
}