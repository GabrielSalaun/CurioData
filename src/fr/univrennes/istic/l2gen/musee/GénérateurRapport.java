package src.fr.univrennes.istic.l2gen.musee;

import java.io.BufferedWriter; // Importation de BufferedWriter pour écrire dans un fichier
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter; // Importation de FileWriter pour écrire dans un fichier
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.Collectors;

import src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.PanelDescription;

public class GénérateurRapport {
    private boolean afficherAgesMusees = true;
    private boolean afficherNbMuseesDomaines = true;
    private boolean afficherNbMuseesRegions = true;
    private boolean afficherNbMuseesDepartements = true;
    private boolean afficherGraphs = true;
    private boolean afficherListeMusees = true;
    private Traitements donnees;

    public GénérateurRapport() {
        this.donnees = PanelDescription.getDonnees();
    }

    public boolean isAfficherAgesMusees() {
        return afficherAgesMusees;
    }

    public void setAfficherAgesMusees(boolean afficherAgesMusees) {
        this.afficherAgesMusees = afficherAgesMusees;
    }

    public boolean isAfficherNbMuseesDomaines() {
        return afficherNbMuseesDomaines;
    }

    public void setAfficherNbMuseesDomaines(boolean afficherNbMuseesDomaines) {
        this.afficherNbMuseesDomaines = afficherNbMuseesDomaines;
    }

    public boolean isAfficherNbMuseesRegions() {
        return afficherNbMuseesRegions;
    }

    public void setAfficherNbMuseesRegions(boolean afficherNbMuseesRegions) {
        this.afficherNbMuseesRegions = afficherNbMuseesRegions;
    }

    public boolean isAfficherNbMuseesDepartements() {
        return afficherNbMuseesDepartements;
    }

    public void setAfficherNbMuseesDepartements(boolean afficherNbMuseesDepartements) {
        this.afficherNbMuseesDepartements = afficherNbMuseesDepartements;
    }

    public boolean isAfficherGraphs() {
        return afficherGraphs;
    }

    public void setAfficherGraphs(boolean afficherGraphs) {
        this.afficherGraphs = afficherGraphs;
    }

    public boolean isAfficherListeMusees() {
        return afficherListeMusees;
    }

    public void setAfficherListeMusees(boolean afficherListeMusees) {
        this.afficherListeMusees = afficherListeMusees;
    }

    /**
     * Génère un rapport au format HTML.
     * <p>
     * Cette méthode crée un document HTML contenant le titre et le contenu
     * spécifiés. Le document est structuré avec des balises HTML de base et
     * inclut un style CSS simple pour la mise en forme.
     * </p>
     *
     * @param titre   Le titre du rapport.
     * @param contenu Le contenu du rapport.
     * @return Une chaîne de caractères représentant le document HTML généré.
     */
    public String générerRapportHTML(String titre, String contenu) {
        donnees = PanelDescription.getDonnees();
        donnees.museesCorrespondants();

        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>"); // Déclaration du type de document
        html.append("<html>"); // Début du document HTML
        html.append("<head>"); // En-tête du document
        html.append("<title>").append(titre).append("</title>"); // Titre de la page
        html.append("<style>"); // Styles CSS
        html.append("body { font-family: Arial; margin: 20px; }"); // Style du corps
        html.append("h1 { color: #333; }"); // Style du titre
        html.append("p { line-height: 1.6; }"); // Style des paragraphes
        html.append("</style>"); // Fin des styles CSS
        html.append("</head>"); // Fin de l'en-tête
        html.append("<body>"); // Corps du document
        html.append("<h1>").append(titre).append("</h1>"); // Titre du rapport
        html.append("<p>").append(contenu).append("</p>"); // Contenu du rapport
        html.append(afficherAgesMusees ? afficherAgesMusees() : "");
        html.append(afficherNbMuseesDomaines ? afficherNbMuseesDomaines() : "");
        html.append(afficherNbMuseesRegions ? afficherNbMuseesRegions() : "");
        html.append(afficherNbMuseesDepartements ? afficherNbMuseesDepartements() : "");
        html.append(afficherGraphs ? afficherGraphs() : "");
        html.append(afficherListeMusees ? afficherListeMusees() : "");
        html.append("</body>"); // Fin du corps
        html.append("</html>"); // Fin du document HTML
        return html.toString(); // Retourne le document HTML sous forme de chaîne
    }

    private String afficherAgesMusees() {
        Set<String> ages = donnees.getMuseesSelectionnes().stream()
                .map(x -> x.getAnneeDeCreation()).collect(Collectors.toSet());
        return "<p><ins>Ages des musées sélectionés :</p>" + ages.toString() + "<br>";
    }

    private String afficherNbMuseesDomaines() {
        String str = "<p><ins>Nombre de musées par domaines thématiques :</p>";
        List<String> nbMusees = new ArrayList<>();

        for (String domaine : donnees.getDomaineThematique()) {
            long i = donnees.getMuseesSelectionnes().stream()
                    .filter(x -> x.getDomainesThematiques().contains(domaine)).count();
            if (i > 0) {
                nbMusees.add(domaine + " : " + i);
            }
        }
        for (String s : nbMusees) {
            str += s + "<br>";
        }

        return str + "<br>";
    }

    private String afficherNbMuseesRegions() {
        String str = "<p><ins>Nombre de musées par régions :</p>";
        List<String> nbMusees = new ArrayList<>();

        for (String region : donnees.getRegions()) {
            long i = donnees.getMuseesSelectionnes().stream()
                    .filter(x -> x.getRegion().equals(region)).count();
            if (i > 0) {
                nbMusees.add(region + " : " + i);
            }
        }
        for (String s : nbMusees) {
            str += s + "<br>";
        }

        return str + "<br>";
    }

    private String afficherNbMuseesDepartements() {
        String str = "<p><ins>Nombre de musées par départements :</p>";
        List<String> nbMusees = new ArrayList<>();

        for (String departement : donnees.getDepartements()) {
            long i = donnees.getMuseesSelectionnes().stream()
                    .filter(x -> x.getDepartement().equals(departement)).count();
            if (i > 0) {
                nbMusees.add(departement + " : " + i);
            }
        }
        for (String s : nbMusees) {
            str += s + "<br>";
        }

        return str + "<br>";
    }

    private String afficherGraphs() {
        String str = "<p><ins>Diagrames :</p>";
        List<String> diagrammes = new ArrayList<>();
        diagrammes.add("temporaire/DiagrammeDomainesThematiques.svg");
        diagrammes.add("temporaire/DiagrammeCriteres.svg");
        diagrammes.add("temporaire/DiagrammeAnneesCreation.svg");

        for (String diagramme : diagrammes) {
            try {
                File file = new File(diagramme);
                Scanner myReader = new Scanner(file);
                while (myReader.hasNextLine()) {
                    str += myReader.nextLine();
                }
                str += "<br>";
                myReader.close();
            } catch (FileNotFoundException e) {
                System.out.println("An error occurred.");
                e.printStackTrace();
            }
        }
        return str;
    }

    private String afficherListeMusees() {
        String str = "<p><ins>Liste des musées sélectionés :</p>";
        List<String> listMusees = donnees.getMuseesSelectionnes().stream()
                .map(x -> "Nom : " + x.getNomOfficiel() + ", Url : <a href=\"https://" + x.getUrl() + "\">"
                        + x.getUrl() + "</a>")
                .toList();
        for (String s : listMusees) {
            str += s + "<br>";
        }
        return str;
    }

    /**
     * Enregistre le rapport HTML dans un fichier.
     * <p>
     * Cette méthode enregistre le contenu HTML spécifié dans un fichier avec le
     * nom de fichier donné.
     * </p>
     *
     * @param nomFichier Le nom du fichier dans lequel enregistrer le rapport.
     * @param contenu    Le contenu HTML à enregistrer.
     */
    public void enregistrerRapport(String contenu) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("data/rapport.html"))) { // Crée un
                                                                                                // BufferedWriter pour
                                                                                                // écrire dans le
                                                                                                // fichier
            writer.write(contenu); // Écrit le contenu dans le fichier
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
