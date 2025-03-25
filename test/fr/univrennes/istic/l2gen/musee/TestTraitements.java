package test.fr.univrennes.istic.l2gen.musee;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IO;

import org.junit.Test;

import com.github.weisj.jsvg.nodes.Path;

import org.junit.Before;
import org.json.JSONArray;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import static org.junit.Assert.*;
import src.fr.univrennes.istic.l2gen.musee.Propriete;
import src.fr.univrennes.istic.l2gen.musee.Traitements;

public class TestTraitements {
    private String fichierTestJson = Propriete.getCheminTestTraitementJson();
    private String fichierTestCsv = Propriete.getCheminTestTraitementCsv();

    @Before
    public void setUp() throws IOException {
        // Créer un fichier JSON de test
        String jsonData = "[{\"domaine_thematique\": [\"Science\"], \"departement\": \"44\", \"region\": \"Pays de la Loire\", \"annee_creation\": 1985, \"url\": \"http://musee.example.com\"}]";
        Files.write(Paths.get(Propriete.getCheminTestTraitementJson()), jsonData.getBytes());
        
    }
    /**
     * Test de la fonction lireFichier (fichier non null)
     */
    @Test
    public void testLireFichier1() {
        String contenu = Traitements.lireFichier(fichierTestJson);
        assertNotNull(contenu);
    }
    

    /**
     * Test de la fonction lireFichier (fichier non vide)
     */
    @Test
    public void testLireFichier2() {
        String contenu = Traitements.lireFichier(fichierTestJson);
        assertTrue(contenu.length() > 0);
    }

    /**
     * Test de la fonction lireFichier (format JSON valide)
     */
    @Test
    public void testLireFichier3() {
        String contenu = Traitements.lireFichier(fichierTestJson);
        assertTrue( contenu.startsWith("["));
    }

    /**
     * Test de la fonction lireFichier (avec un chemin valide) 
     */
    @Test
    public void testLireFichier4() {
        String result = Traitements.lireFichier(fichierTestJson);
        assertEquals("[{\"domaine_thematique\": [\"Science\"], \"departement\": \"44\", \"region\": \"Pays de la Loire\", \"annee_creation\": 1985, \"url\": \"http://musee.example.com\"}]", result);
    }

    /**
     * Test de la fonction lireFichier (avec un chemin Null) 
     */
    @Test
    public void testLireFichier5() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            Traitements.lireFichier(null);
        });
        assertEquals("Le chemin du fichier ne peut pas être null ou vide.", exception.getMessage());
    }

    /**
     * Test de la fonction lireFichier (avec un chemin vide) 
     */
    @Test
    public void testLireFichier6() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            Traitements.lireFichier("");
        });
        assertEquals("Le chemin du fichier ne peut pas être null ou vide.", exception.getMessage());
    }

    /**
     * Test de la fonction lireFichier (avec un chemin inexistant) 
     */
    @Test
    public void testLireFichier7() {
        String result = Traitements.lireFichier(Paths.get(Propriete.getCheminFichierJson()).resolve("fichier.json").toString());
        assertNull(result);
    }      

    /**
     * Test de la fonction getCheminAbsolue (vérifie que le chemin absolu n'est pas null)
     */
    @Test
    public void testGetCheminAbsolue() {
        String cheminAbsolu = Traitements.getCheminAbsolue(Propriete.getCheminTestTraitementJson());
        assertNotNull(cheminAbsolu);
    }

    /**
     * Test de la fonction getCheminAbsolue (vérifie que le chemin absolu se termine bien par le nom du fichier)
     */
    @Test
    public void testGetCheminAbsolue2() {
        String cheminAbsolu = Traitements.getCheminAbsolue(Propriete.getCheminTestTraitementJson());
        assertTrue(cheminAbsolu.endsWith("test_traitement.json"));
    }

    @Test
    public void testGetCheminAbsolue3() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            Traitements.getCheminAbsolue(null);
        });
        assertEquals("Le chemin du fichier ne peut pas être null ou vide.", exception.getMessage());
    }

    @Test
    public void testGetCheminAbsolue4() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            Traitements.getCheminAbsolue("");
        });
        assertEquals("Le chemin du fichier ne peut pas être null ou vide.", exception.getMessage());
    }

    /**
     * Test de la fonction sauvegardeCsv (vérfie que le fichier est bien créé)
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
     * Test de la fonction sauvegardeCsv (vérfie que le l'entête du fichier est bien créé)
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
     * Test de la fonction sauvegardeCsv (vérfie que le contenu du fichier est bien celui attendu)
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




    // /**
    //  *supprime les fichiers de test si besoin
    //  */
    // @After
    // public void tearDown() {
    //     new File(TEMP_JSON_FILE).delete();
    //     new File(TEMP_CSV_FILE).delete();
    // }
}
