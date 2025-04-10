package test.fr.univrennes.istic.l2gen.musee;

import org.junit.Test;
import org.junit.Before;
import org.json.JSONArray;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import static org.junit.Assert.*;

import src.fr.univrennes.istic.l2gen.constants.Propriete;
import src.fr.univrennes.istic.l2gen.service.gestion.Traitements;

/**
 * Classe de test pour les fonctions de la classe Traitements
 */
public class TestTraitements {
    /**
     * Chemin du fichier de test JSON
     */
    private String cheminTestJson = Propriete.getCheminTestTraitementJson();

    /**
     * Chemin du fichier de test CSV
     */
    private String cheminTestCsv = Propriete.getCheminTestTraitementCsv();

    /**
     * Objet Traitements pour les tests
     */
    private Traitements traitements;

    /**
     * Contenu du fichier JSON de test
     */
    private static final String JSON_DATA = "[{\"domaine_thematique\": [\"Science\"], " + 
                                            "\"departement\": \"44\", " +
                                            "\"region\": \"Pays de la Loire\", " + 
                                            "\"annee_creation\": 1985, " + 
                                            "\"url\": \"http://musee.example.com\", " +
                                            "\"protection_batiment\": \"Ancien Musée\", " +
                                            "\"nom_officiel\": \"Musée des Beaux-Arts\"}]";

    @Before
    public void setUp() throws IOException {
        // Créer le fichier de test JSON
        Files.write(Paths.get(Propriete.getCheminTestTraitementJson()), JSON_DATA.getBytes());


        // Initialiser l'objet Traitements
        traitements = new Traitements();
        // Création d'un fichier CSV temporaire pour la fonction recuperationDonnees
        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(Propriete.getCheminTestTraitementCsv()))) {
            writer.write("domaine_thematique;departement;region;annee_creation;url;protection_batiment;nom_officiel\n");
            writer.write("Art;Finistère;Bretagne;1980;http://example.com;true;Musee d'Art\n");
        } catch (Exception e) {
            fail("Erreur lors de la création du fichier CSV temporaire.");
        }
        traitements.recuperationDonnees();
    }
    /**
     * Test de la fonction lireFichier (fichier non null)
     */
    @Test
    public void testLireFichier1() {
        String contenu = Traitements.lireFichier(cheminTestJson);
        assertNotNull(contenu);
    }
    

    /**
     * Test de la fonction lireFichier (fichier non vide)
     */
    @Test
    public void testLireFichier2() {
        String contenu = Traitements.lireFichier(cheminTestJson);
        assertTrue(contenu.length() > 0);
    }

    /**
     * Test de la fonction lireFichier (format JSON valide)
     */
    @Test
    public void testLireFichier3() {
        String contenu = Traitements.lireFichier(cheminTestJson);
        assertTrue( contenu.startsWith("["));
    }

    /**
     * Test de la fonction lireFichier (avec un chemin valide) 
     */
    @Test
    public void testLireFichier4() {
        String result = Traitements.lireFichier(cheminTestJson);
        assertEquals(JSON_DATA, result);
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
        String result = Traitements.lireFichier(Paths.get(cheminTestJson).resolve("fichier.json").toString());
        assertNull(result);
    }      

    /**
     * Test de la fonction getCheminAbsolue (vérifie que le chemin absolu n'est pas null)
     */
    @Test
    public void testGetCheminAbsolue() {
        String cheminAbsolu = Traitements.getCheminAbsolue(cheminTestJson);
        assertNotNull(cheminAbsolu);
    }

    /**
     * Test de la fonction getCheminAbsolue (vérifie que le chemin absolu se termine bien par le nom du fichier)
     */
    @Test
    public void testGetCheminAbsolue2() {
        String cheminAbsolu = Traitements.getCheminAbsolue(cheminTestJson);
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
        JSONArray jsonArray = new JSONArray(JSON_DATA);

        // Appel de la méthode
        Traitements.sauvegardeCsv(jsonArray, cheminTestCsv);

        // Vérifier si le fichier CSV a bien été créé
        File csvFile = new File(cheminTestCsv);
        assertTrue(csvFile.exists());

        
    }

    /**
     * Test de la fonction sauvegardeCsv (vérfie que le l'entête du fichier est bien créé)
     */
    @Test
    public void testSauvegardeCsv2() {
        JSONArray jsonArray = new JSONArray("[{\"domaine_thematique\": [\"Science\"], \"departement\": \"44\", \"region\": \"Pays de la Loire\", \"annee_creation\": 1985, \"url\": \"http://musee.example.com\", \"protection_batiment\": \"Ancien Musée\", \"nom_officiel\": \"Musée des Beaux-Arts\"}]");

        // Appel de la méthode
        Traitements.sauvegardeCsv(jsonArray, cheminTestCsv);

        try {
            String csvContent = new String(Files.readAllBytes(Paths.get(cheminTestCsv)));
            assertTrue(csvContent.contains("domaine_thematique;departement;region;annee_creation;url;protection_batiment;nom_officiel"));
        } catch (IOException e) {
            e.printStackTrace();
            fail("Erreur lors de la lecture du fichier CSV.");
        }
    }

    /*
     * Test de la fonction sauvegardeCsv (vérfie que le contenu du fichier est bien celui attendu)
     */
    @Test
    public void testSauvegardeCsv3() {
        JSONArray jsonArray = new JSONArray("[{\"domaine_thematique\": [\"Science\"], \"departement\": \"44\", \"region\": \"Pays de la Loire\", \"annee_creation\": 1985, \"url\": \"http://musee.example.com\", \"protection_batiment\": \"Ancien Musée\", \"nom_officiel\": \"Musée des Beaux-Arts\"}]");
    
        // Appel de la méthode
        Traitements.sauvegardeCsv(jsonArray, cheminTestCsv);
    
        try {
            String csvContent = new String(Files.readAllBytes(Paths.get(cheminTestCsv)));
            assertTrue(csvContent.contains("Science;44;Pays de la Loire;1985;http://musee.example.com;Ancien Musée;Musée des Beaux-Arts"));
        } catch (IOException e) {
            e.printStackTrace();
            fail("Erreur lors de la lecture du fichier CSV.");
        }
    }  

    /**
     * Test de la fonction sauvegardeCsv (avec valeur manquante)
     */
    @Test
    public void testSauvegardeCsv4() {
        // valeur manquante pour le champ "protection_batiment" et "nom_officiel"
        JSONArray jsonArray = new JSONArray("[{\"domaine_thematique\": [\"Science\"], \"departement\": \"44\", \"region\": \"Pays de la Loire\", \"annee_creation\": 1985, \"url\": \"http://musee.example.com\"}]");
    
        Traitements.sauvegardeCsv(jsonArray, cheminTestCsv); // Appel de la méthode
        try {
            String csvContent = new String(Files.readAllBytes(Paths.get(cheminTestCsv))); // Lecture du fichier CSV 
            assertTrue(csvContent.contains("Science;44;Pays de la Loire;1985;")); // Vérification du contenu
        } catch (IOException e) {
            e.printStackTrace();
            fail("Erreur lors de la lecture du fichier CSV.");
        }
    }

    /**
     * Test de la fonction sauvegardeCsv (avec valeur null)
     */
    @Test
    public void testSauvegarde5() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            Traitements.sauvegardeCsv(null, cheminTestCsv);
        });
        assertEquals("Le tableau JSON ne peut pas être null ou vide.", exception.getMessage());
    }

    /**
     * Test de la fonction sauvegardeCsv (avec valeur vide)
     */
    @Test
    public void testSauvegardeCsv6() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            Traitements.sauvegardeCsv(new JSONArray(), cheminTestCsv);
        });
        assertEquals("Le tableau JSON ne peut pas être null ou vide.", exception.getMessage());
    }

    /**
     * Test de la fonction sauvegardeCsv (avec chemin null)
     */
    @Test
    public void testSauvegardeCsv7() {
        JSONArray jsonArray = new JSONArray();
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            Traitements.sauvegardeCsv(jsonArray, null);
        });
        assertEquals("Le chemin du fichier ne peut pas être null ou vide.", exception.getMessage());
    }

    /**
     * Test de la fonction sauvegardeCsv (avec chemin vide)
     */
    @Test
    public void testSauvegardeCsv8() {
        JSONArray jsonArray = new JSONArray();
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            Traitements.sauvegardeCsv(jsonArray, "");
        });
        assertEquals("Le chemin du fichier ne peut pas être null ou vide.", exception.getMessage());
    }

    /**
     * Test de la fonction recuperationDonnees (vérifie le nom du thème)
     */
    @Test
    public void testRecuperationDonnees1() {
        assertEquals("Art", traitements.getTheme().get(0));
    }

    /**
     * Test de la fonction recuperationDonnees (vérifie le nombre de départements)
     */
    @Test
    public void testRecuperationDonnees3() {
        assertEquals(1, traitements.getDepartements().size());
    }

    /**
     * Test de la fonction recuperationDonnees (vérifie le nom du département)
     */
    @Test
    public void testRecuperationDonnees4() {
        assertEquals("Finistère", traitements.getDepartements().get(0));
    }

    /**
     * Test de la fonction recuperationDonnees (vérifie le nombre de régions)
     */
    @Test
    public void testRecuperationDonnees5() {
        assertEquals(1, traitements.getRegions().size());
    }

    /**
     * Test de la fonction recuperationDonnees (vérifie le nom de la région)
     */
    @Test
    public void testRecuperationDonnees6() {
        assertEquals("Bretagne", traitements.getRegions().get(0));
    }

    /**
     * Test de la fonction recuperationDonnees (vérifie le nombre de musées)
     */
    @Test
    public void testRecuperationDonnees7() {
        assertEquals(1, traitements.getProtections().size());
    }

    /**
     * Test de la fonction recuperationDonnees (vérifie le nom du musée)
     */
    @Test
    public void testRecuperationDonnees8() {
        assertEquals("true", traitements.getProtections().get(0));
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
