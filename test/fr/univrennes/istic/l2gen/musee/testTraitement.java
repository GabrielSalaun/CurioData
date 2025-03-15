package test.fr.univrennes.istic.l2gen.musee;
import src.fr.univrennes.istic.l2gen.musee.Traitements;
import static org.junit.Assert.*;
import org.json.JSONArray;
import org.junit.*;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class testTraitement {

    private static final String TEMP_JSON_FILE = "test_musees.json";
    private static final String TEMP_CSV_FILE = "test_musees.csv";

    @Before
    public void setUp() throws IOException {
        // Créer un fichier JSON de test
        String jsonData = "[{\"domaine_thematique\": [\"Science\"], \"departement\": \"44\", \"region\": \"Pays de la Loire\", \"annee_creation\": 1985, \"url\": \"http://musee.example.com\"}]";
        Files.write(Paths.get(TEMP_JSON_FILE), jsonData.getBytes());
    }

    @Test
    public void testLireFichier() {
        String contenu = Traitements.lireFichier(Paths.get(TEMP_JSON_FILE));
        assertNotNull(contenu);
        assertTrue(contenu.length() > 0);
        assertTrue( contenu.startsWith("["));
    }

    @Test
    public void testSauvegardeCsv() {
        JSONArray jsonArray = new JSONArray("[{\"domaine_thematique\": [\"Science\"], \"departement\": \"44\", \"region\": \"Pays de la Loire\", \"annee_creation\": 1985, \"url\": \"http://musee.example.com\"}]");

        // Appel de la méthode
        Traitements.sauvegardeCsv(jsonArray);

        // Vérifier si le fichier CSV a bien été créé
        File csvFile = new File(TEMP_CSV_FILE);
        assertTrue(csvFile.exists());

        // Vérifier le contenu du fichier CSV
        try {
            String csvContent = new String(Files.readAllBytes(Paths.get(TEMP_CSV_FILE)));
            assertTrue(csvContent.contains("domaine_thematique;departement;region;annee_creation;url"));
            assertTrue( csvContent.contains("Science;44;Pays de la Loire;1985;http://musee.example.com"));
        } catch (IOException e) {
            fail("Erreur lors de la lecture du fichier CSV");
        }
    }

    @Test
    public void testGetCheminAbsolue() {
        String cheminAbsolu = Traitements.getCheminAbsolue(TEMP_JSON_FILE);
        assertNotNull("Le chemin absolu ne doit pas être null", cheminAbsolu);
        assertTrue("Le chemin absolu doit contenir le nom du fichier", cheminAbsolu.endsWith("test_musees.json"));
    }

    @After
    public void tearDown() {
        // Supprimer les fichiers de test après exécution
        new File(TEMP_JSON_FILE).delete();
        new File(TEMP_CSV_FILE).delete();
    }
}
