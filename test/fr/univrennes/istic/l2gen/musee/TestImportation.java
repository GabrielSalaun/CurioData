package test.fr.univrennes.istic.l2gen.musee;

import java.io.File;
import org.junit.Test;
import static org.junit.Assert.*;
import src.fr.univrennes.istic.l2gen.musee.Importation;
import src.fr.univrennes.istic.l2gen.musee.Traitements;
import src.fr.univrennes.istic.l2gen.musee.Propriete;

/**
 * Test de la classe Importation
 * test de la fonction telechargerJSON
 * verification du texte du fichier
 * 
 */
public class TestImportation {

    /**
     * Nom du fichier JSON
     * URL du fichier JSON
     * Fichier JSON
     */
    File fichier = new File(Propriete.getCheminTestImportationJson());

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
     * Teste si le fichier existe 
     */
    @Test
    public void testBienJason1() {
        String contenu = Traitements.lireFichier(fichier.getAbsolutePath());
        assertNotNull(contenu);
    }
    

    /**
     * test si le fichier n'est pas vide
     */
    @Test
    public void testBienJason2() {
        String contenu = Traitements.lireFichier(fichier.getAbsolutePath());
        assertTrue(contenu.length() > 0);
    }

    /**
     * teste si le fichier est bien un fichier ecrit en json
     */
    @Test
    public void testBienJason3() {
        String contenu = Traitements.lireFichier(fichier.getAbsolutePath());
        assertTrue( contenu.startsWith("["));
    }

    
    
    
}
