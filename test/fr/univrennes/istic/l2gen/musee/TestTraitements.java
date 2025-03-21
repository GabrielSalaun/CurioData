package test.fr.univrennes.istic.l2gen.musee;

import java.io.File;
import org.junit.Test;
import org.junit.Before;
import org.json.JSONArray;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import static org.junit.Assert.*;
import src.fr.univrennes.istic.l2gen.musee.Propriete;
import src.fr.univrennes.istic.l2gen.musee.Traitements;

public class TestTraitements {

    @Before
    public void setUp() throws IOException {
        
        // Créer un fichier JSON de test
        String jsonData = "[{\"domaine_thematique\": [\"Science\"], \"departement\": \"44\", \"region\": \"Pays de la Loire\", \"annee_creation\": 1985, \"url\": \"http://musee.example.com\"}]";
        Files.write(Paths.get(Propriete.getCheminTestTraitementJson()), jsonData.getBytes());
        
    }
    /**
     * Test de la fonction lireFichier
     * verifie que le fichier existe
     */
    @Test
    public void testLireFichier1() {
        String contenu = Traitements.lireFichier(Propriete.getCheminTestTraitementJson());
        assertNotNull(contenu);
    }
    

    /**
     * Test de la fonction lireFichier
     * verifie que le fichier n'est pas vide
     */
    @Test
    public void testLireFichier2() {
        String contenu = Traitements.lireFichier(Propriete.getCheminTestTraitementJson());
        assertTrue(contenu.length() > 0);
    }

    /**
     * Test de la fonction lireFichier
     * verifie que le fichier commence bien par un crochet ouvrant
     */
    @Test
    public void testLireFichier3() {
        String contenu = Traitements.lireFichier(Propriete.getCheminTestTraitementJson());
        assertTrue( contenu.startsWith("["));
    }

    /**
     * Test de la fonction sauvegardeCsv
     * verifie que le fichier est bien créé
     * verifie que le contenu du fichier est bien celui attendu
     */
    @Test
    public void testSauvegardeCsv() {
        JSONArray jsonArray = new JSONArray("[{\"domaine_thematique\": [\"Science\"], \"departement\": \"44\", \"region\": \"Pays de la Loire\", \"annee_creation\": 1985, \"url\": \"http://musee.example.com\"}]");

        // Appel de la méthode
        Traitements.sauvegardeCsv(jsonArray, Propriete.getCheminTestTraitementCsv());

        // Vérifier si le fichier CSV a bien été créé
        File csvFile = new File(Propriete.getCheminTestTraitementCsv());
        assertTrue(csvFile.exists());

        
    }

    /**
     * Test de la fonction sauvegardeCsv
     * verifie que le contenu du fichier est bien celui attendu
     */

    @Test
    public void testSauvegardeCsv2() {
        JSONArray jsonArray = new JSONArray("[{\"domaine_thematique\": [\"Science\"], \"departement\": \"44\", \"region\": \"Pays de la Loire\", \"annee_creation\": 1985, \"url\": \"http://musee.example.com\"}]");

        // Appel de la méthode
        Traitements.sauvegardeCsv(jsonArray, Propriete.getCheminTestTraitementCsv());

        try {
            String csvContent = new String(Files.readAllBytes(Paths.get(Propriete.getCheminTestTraitementCsv())));
            assertTrue(csvContent.contains("domaine_thematique;departement;region;annee_creation;url"));
        } catch (IOException e) {
            e.printStackTrace();
            fail("IOException was thrown while reading the CSV file.");
        }
    }

    /*
     * Test de la fonction sauvegardeCsv
     * verifie que le contenu du fichier est bien celui attendu
     */
    @Test
    public void testSauvegardeCsv3() {
        JSONArray jsonArray = new JSONArray("[{\"domaine_thematique\": [\"Science\"], \"departement\": \"44\", \"region\": \"Pays de la Loire\", \"annee_creation\": 1985, \"url\": \"http://musee.example.com\"}]");
    
        // Appel de la méthode
        Traitements.sauvegardeCsv(jsonArray, Propriete.getCheminTestTraitementCsv());
    
        try {
            String csvContent = new String(Files.readAllBytes(Paths.get(Propriete.getCheminTestTraitementCsv())));
            assertTrue(csvContent.contains("Science;44;Pays de la Loire;1985;http://musee.example.com"));
        } catch (IOException e) {
            e.printStackTrace();
            fail("IOException was thrown while reading the CSV file.");
        }
    }        

    /**
     * Test de la fonction getCheminAbsolue
     * verifie que le chemin absolu existe
     */
    @Test
    public void testGetCheminAbsolue() {
        String cheminAbsolu = Traitements.getCheminAbsolue(Propriete.getCheminTestTraitementJson());
        assertNotNull(cheminAbsolu);
    }

    /**
     * Test de la fonction getCheminAbsolue
     * verifie que le chemin absolu se termine bien par le nom du fichier
     */
    @Test
    public void testGetCheminAbsolue2() {
        String cheminAbsolu = Traitements.getCheminAbsolue(Propriete.getCheminTestTraitementJson());
        assertTrue(cheminAbsolu.endsWith("test_traitement.json"));
    }


    // /**
    //  *supprime les fichiers de test si besoin
    //  */
    // @After
    // public void tearDown() {
    //     new File(TEMP_JSON_FILE).delete();
    //     new File(TEMP_CSV_FILE).delete();
    // }
}
