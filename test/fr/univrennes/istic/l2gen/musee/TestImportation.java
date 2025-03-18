package test.fr.univrennes.istic.l2gen.musee;

import java.io.File;
import org.junit.Test;
import static org.junit.Assert.*;
import src.fr.univrennes.istic.l2gen.musee.Importation;
import src.fr.univrennes.istic.l2gen.musee.Traitements;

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
    private static final String FICHIER_JSON = "testImportationMusees.json";
    private static final String URL_JSON ="https://data.culture.gouv.fr/api/explore/v2.1/catalog/datasets/musees-de-france-base-museofile/exports/json";
    File fichier = new File(FICHIER_JSON);

    /**
     * Test de la fonction telechargerJSON
     * verifie que le fichier est bien téléchargé
     */
    @Test
    public void testTelechargerJSON() {
        // supprime le fichier s'il existe
        File fichier = new File(FICHIER_JSON);
        if (fichier.exists()) {
            fichier.delete();
        }
        // appel la fonction 
        Importation.telechargerJSON( URL_JSON, FICHIER_JSON);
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
        File fichier = new File(FICHIER_JSON);
        if (fichier.exists()) {
            fichier.delete();
        }
        // appel la fonction 
        Importation.telechargerJSON( URL_JSON, FICHIER_JSON);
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
