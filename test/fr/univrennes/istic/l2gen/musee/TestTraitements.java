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
import src.fr.univrennes.istic.l2gen.exceptions.ErreurCritique;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurFatale;
import src.fr.univrennes.istic.l2gen.service.gestion.Traitements;

/**
 * Classe de test pour les fonctions de la classe Traitements.
 * <p>
 * Cette classe contient des tests unitaires pour vérifier le bon fonctionnement
 * des méthodes de la classe {@link Traitements}. Les tests incluent la lecture
 * et l'écriture de fichiers, la validation des chemins de fichiers, et la
 * récupération de données à partir de fichiers JSON et CSV.
 * </p>
 * <p>
 * WARNING : Pour les tests vérifiant l'exception {@link ErreurFatale}, il est
 * important de noter que ces tests provoquent l'arrêt des tests en raison de
 * l'appel à {@code System.exit(1)} dans l'exception. Pour éviter cela, les
 * tests
 * utilisant cette exception son en commentaires.
 * </p>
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
    private static final String JSON_DATA = "[{\"nom_officiel\": \"Musée des Beaux-Arts\", " +
            "\"region\": \"Pays de la Loire\", " +
            "\"departement\": \"44\", " +
            "\"domaine_thematique\": [\"Science\"], " +
            "\"ville\": \"Nantes\", " +
            "\"adresse\": \"1 Rue de l'Art\", " +
            "\"annee_creation\": 1985, " +
            "\"categorie\": \"Musée d'art\", " +
            "\"histoire\": \"Fondé en 1985\", " +
            "\"themes\": [\"Art\", \"Histoire\"], " +
            "\"protection_batiment\": \"Ancien Musée\", " +
            "\"url\": \"http://musee.example.com\", " +
            "\"coordonnees\": {\"lon\": 7.482915, \"lat\": 48.824977}}]";

    @Before
    public void setUp() throws IOException {
        // Créer le fichier de test JSON
        Files.write(Paths.get(Propriete.getCheminTestTraitementJson()), JSON_DATA.getBytes());

        // Initialiser l'objet Traitements
        traitements = new Traitements();
        // Création d'un fichier CSV temporaire pour la fonction recuperationDonnees
        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(cheminTestCsv))) {
            writer.write("nom_officiel,region,departement,domaine_thematique,ville,adresse,annee_creation,categorie,histoire,themes,protection_batiment,url,coordonnees\n");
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
        assertTrue(!contenu.isEmpty());
    }

    /**
     * Test de la fonction lireFichier (format JSON valide)
     */
    @Test
    public void testLireFichier3() {
        String contenu = Traitements.lireFichier(cheminTestJson);
        assertTrue(contenu.startsWith("["));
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
     * Test de la fonction lireFichier (avec un chemin vide)
     */
    @Test
    public void testLireFichier21() {
        ErreurFatale.setModeTest(true); // Activer le mode test
        ErreurFatale e = assertThrows(ErreurFatale.class,
                () -> Traitements.lireFichier(""));
        assertTrue(e.getCause() instanceof IllegalArgumentException);
    }

    /**
     * Test de la fonction lireFichier (avec un chemin vide)
     */
    @Test
    public void testLireFichier45() {
        ErreurFatale.setModeTest(true); // Activer le mode test
        ErreurFatale e = assertThrows(ErreurFatale.class,
                () -> Traitements.lireFichier(""));
        assertEquals("Le chemin du fichier ne peut pas être null ou vide.",
                e.getCause().getMessage());
    }

    /**
     * Test de la fonction lireFichier (avec un chemin Null)
     */
    @Test
    public void testLireFichier55() {
        ErreurFatale.setModeTest(true); // Activer le mode test
        ErreurFatale e = assertThrows(ErreurFatale.class, () -> 
            Traitements.lireFichier(null)
        );
        assertTrue(e.getCause() instanceof IllegalArgumentException);
    }

    /**
     * Test de la fonction lireFichier (avec un chemin Null)
     */
    @Test
    public void testLireFichier5() {
        ErreurFatale.setModeTest(true); // Activer le mode test
        ErreurFatale e = assertThrows(ErreurFatale.class, () -> 
            Traitements.lireFichier(null)
        );
        assertEquals("Veuillez vérifier que le chemin du fichier est correct null", e.getMessage());
    }

    /**
     * Test de la fonction lireFichier (fichier inexistant)
     */
    @Test
    public void testLireFichierThrowsErreurCritiqueOnFileNotFound() {
        String fakePath = "non_existent_file_123456789.txt";
        Exception ex = assertThrows(ErreurCritique.class, () -> Traitements.lireFichier(fakePath));
        assertEquals("Veuillez vérifier que le fichier JSON est correct non_existent_file_123456789.txt",
                ex.getMessage());
    }

    /**
     * Test de la fonction getCheminAbsolue (vérifie que le chemin absolu n'est pas
     * null)
     */
    @Test
    public void testGetCheminAbsolue() {
        String cheminAbsolu = Traitements.getCheminAbsolue(cheminTestJson);
        assertNotNull(cheminAbsolu);
    }

    /**
     * Test de la fonction getCheminAbsolue (vérifie que le chemin absolu se termine
     * bien par le nom du fichier)
     */
    @Test
    public void testGetCheminAbsolue2() {
        String cheminAbsolu = Traitements.getCheminAbsolue(cheminTestJson);
        assertTrue(cheminAbsolu.endsWith("test_traitement.json"));
    }

    @Test
    public void testGetCheminAbsolue3() {
        ErreurCritique exception = assertThrows(ErreurCritique.class, () -> 
            Traitements.getCheminAbsolue(null)
        );
        assertEquals("Veuillez vérifier que le chemin du fichier est correct null", exception.getMessage());
    }

    @Test
    public void testGetCheminAbsolue345() {
        ErreurCritique e = assertThrows(ErreurCritique.class, () -> 
            Traitements.getCheminAbsolue(null)
        );
        assertTrue(e.getCause() instanceof IllegalArgumentException);
    }

    @Test
    public void testGetCheminAbsolue4() {
        ErreurCritique e = assertThrows(ErreurCritique.class, () -> 
            Traitements.getCheminAbsolue("")
        );
        assertEquals("Veuillez vérifier que le chemin du fichier est correct ", e.getMessage());
    }

    @Test
    public void testGetCheminAbsolue45() {
        ErreurCritique e = assertThrows(ErreurCritique.class, () -> 
            Traitements.getCheminAbsolue("")
        );
        assertTrue(e.getCause() instanceof IllegalArgumentException);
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
     * Test de la fonction sauvegardeCsv (vérfie que le l'entête du fichier est bien
     * créé)
     */
    @Test
    public void testSauvegardeCsv2() {
        JSONArray jsonArray = new JSONArray(JSON_DATA);

        // Appel de la méthode
        Traitements.sauvegardeCsv(jsonArray, cheminTestCsv);

        try {
            String csvContent = new String(Files.readAllBytes(Paths.get(cheminTestCsv)),
                    java.nio.charset.StandardCharsets.UTF_8);
            assertTrue(csvContent.contains("nom_officiel")); // Vérification de l'entête
        } catch (IOException e) {
            e.printStackTrace();
            fail("Erreur lors de la lecture du fichier CSV.");
        }
    }

    /*
     * Test de la fonction sauvegardeCsv (vérfie que le contenu du fichier est bien
     * celui attendu)
     */
    @Test
    public void testSauvegardeCsv3() {
        JSONArray jsonArray = new JSONArray(JSON_DATA);

        // Appel de la méthode
        Traitements.sauvegardeCsv(jsonArray, cheminTestCsv);

        try {
            String csvContent = new String(Files.readAllBytes(Paths.get(cheminTestCsv)));
            assertTrue(csvContent.contains("Musée des Beaux-Arts")); // Vérification du contenu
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
        JSONArray jsonArray = new JSONArray(JSON_DATA);

        Traitements.sauvegardeCsv(jsonArray, cheminTestCsv); // Appel de la méthode
        try {
            String csvContent = new String(Files.readAllBytes(Paths.get(cheminTestCsv))); // Lecture du fichier CSV
            assertTrue(csvContent.contains("Musée des Beaux-Arts")); // Vérification du contenu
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
        ErreurCritique exception = assertThrows(ErreurCritique.class, () -> 
            Traitements.sauvegardeCsv(null, cheminTestCsv)
        );
        assertEquals("Veuillez vérifier que le tableau JSON est correct", exception.getMessage());
    }

    /**
     * Test de la fonction sauvegardeCsv (avec valeur vide)
     */
    @Test
    public void testSauvegardeCsv6() {
        ErreurCritique exception = assertThrows(ErreurCritique.class, () -> 
            Traitements.sauvegardeCsv(new JSONArray(), cheminTestCsv)
        );
        assertEquals("Veuillez vérifier que le tableau JSON est correct", exception.getMessage());
    }

    @Test
    public void testSauvegardeCsv645() {
        ErreurCritique e = assertThrows(ErreurCritique.class, () -> 
            Traitements.sauvegardeCsv(new JSONArray(), cheminTestCsv)
        );
        assertTrue(e.getCause() instanceof IllegalArgumentException);
    }

    /**
     * Test de la fonction sauvegardeCsv (avec chemin null)
     */
    @Test
    public void testSauvegardeCsv7() {
        JSONArray jsonArray = new JSONArray();
        ErreurCritique exception = assertThrows(ErreurCritique.class, () -> 
            Traitements.sauvegardeCsv(jsonArray, null)
        );
        assertEquals("Veuillez vérifier que le fichier existe et que le chemin est correct null",
                exception.getMessage());
    }

    @Test
    public void testSauvegardeCsv745() {
        JSONArray jsonArray = new JSONArray();
        ErreurCritique e = assertThrows(ErreurCritique.class, () -> 
            Traitements.sauvegardeCsv(jsonArray, null)
        );
        assertTrue(e.getCause() instanceof IllegalArgumentException);
    }

    /**
     * Test de la fonction sauvegardeCsv (avec chemin vide)
     */
    @Test
    public void testSauvegardeCsv8() {
        JSONArray jsonArray = new JSONArray();
        ErreurCritique exception = assertThrows(ErreurCritique.class, () -> Traitements.sauvegardeCsv(jsonArray, ""));
        assertEquals("Veuillez vérifier que le fichier existe et que le chemin est correct ", exception.getMessage());
    }

    @Test
    public void testSauvegardeCsv84() {
        JSONArray jsonArray = new JSONArray();
        ErreurCritique e = assertThrows(ErreurCritique.class, () -> Traitements.sauvegardeCsv(jsonArray, ""));
        assertTrue(e.getCause() instanceof IllegalArgumentException);
    }

    /**
     * Test de la fonction recuperationDonnees (vérifie le nombre de départements en
     * france )
     */
    @Test
    public void testRecuperationDonnees3() {

        assertEquals(103, traitements.getDepartements().size());
    }

    /**
     * Test de la fonction recuperationDonnees (vérifie le nom du premier
     * département par ordre alphabétique)
     */
    @Test
    public void testRecuperationDonnees4() {
        assertEquals("Ain", traitements.getDepartements().get(0));
    }

    /**
     * Test de la fonction recuperationDonnees (vérifie le nombre de régions en
     * france)
     */
    @Test
    public void testRecuperationDonnees5() {
        assertEquals(15, traitements.getRegions().size());
    }

    /**
     * Test de la fonction recuperationDonnees (vérifie le nom de la première région
     * par ordre alphabétique)
     */
    @Test
    public void testRecuperationDonnees6() {
        assertEquals("Auvergne-Rhône-Alpes", traitements.getRegions().get(0));
    }
}
