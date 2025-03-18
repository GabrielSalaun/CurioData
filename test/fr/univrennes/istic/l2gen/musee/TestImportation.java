package test.fr.univrennes.istic.l2gen.musee;

import java.io.File;
import java.net.http.HttpClient;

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
    private static final String FICHIER_JSON = "testImportationMusees.json";
    private static final String URL_JSON ="https://data.culture.gouv.fr/api/explore/v2.1/catalog/datasets/musees-de-france-base-museofile/exports/json";
    File fichier = new File(FICHIER_JSON);
    private static final HttpClient CLIENT = HttpClient.newBuilder()
        .followRedirects(HttpClient.Redirect.ALWAYS) // Active le suivi des redirections
        .build();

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
        Importation.telechargerJSON( URL_JSON, FICHIER_JSON);
        // regarde si le fichier existe et n'est pas vide
        assertTrue(fichier.exists());
        
        
    }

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
    
    
    
}
