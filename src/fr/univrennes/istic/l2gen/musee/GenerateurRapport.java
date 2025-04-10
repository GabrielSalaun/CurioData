package src.fr.univrennes.istic.l2gen.musee;

import java.io.BufferedWriter; // Importation de BufferedWriter pour écrire dans un fichier
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter; // Importation de FileWriter pour écrire dans un fichier
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.Collectors;
import src.fr.univrennes.istic.l2gen.ressource.interfaceprincipale.PanelDescription;

public class GenerateurRapport {
    private boolean afficherAgesMusees = true;
    private boolean afficherNbMuseesDomaines = true;
    private boolean afficherNbMuseesRegions = true;
    private boolean afficherNbMuseesDepartements = true;
    private boolean afficherGraphs = true;
    private boolean afficherListeMusees = true;
    private Traitements donnees;

    public GenerateurRapport() {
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
        html.append(afficherInfos());
        html.append(afficherAgesMusees || afficherNbMuseesDepartements || afficherNbMuseesRegions ? afficherNbMusees()
                : "");
        html.append(afficherNbMuseesDomaines ? afficherNbMuseesDomaines() : "");
        html.append(afficherNbMuseesRegions ? afficherNbMuseesRegions() : "");
        html.append(afficherNbMuseesDepartements ? afficherNbMuseesDepartements() : "");
        html.append(afficherAgesMusees ? afficherAgesMusees() : "");
        html.append(afficherGraphs ? afficherGraphs() : "");
        html.append(afficherListeMusees ? afficherListeMusees() : "");
        html.append("</body>"); // Fin du corps
        html.append("</html>"); // Fin du document HTML
        return html.toString(); // Retourne le document HTML sous forme de chaîne
    }

    private String afficherInfos() {
        return "<p><ins>Informations sélectionées :</p>"
                + (PanelDescription.getDomainesSelectionnees().size() > 0
                        ? ("Domaines thématiques sélectionés - " + PanelDescription.getDomainesSelectionnees() + "<br>")
                        : "")
                + (PanelDescription.getRegionsSelectionnees().size() > 0
                        ? ("Régions sélectionées - " + PanelDescription.getRegionsSelectionnees() + "<br>")
                        : "")
                + (PanelDescription.getDepartementsSelectionnees().size() > 0
                        ? ("Départements sélectionés - " + PanelDescription.getDepartementsSelectionnees() + "<br>")
                        : "");
    }

    private String afficherNbMusees() {
        return "<p><ins>Nombres total de musées sélectionés :</p>"
                + donnees.getMuseesSelectionnes().size() + "<br>";
    }

    private String afficherAgesMusees() {
        Set<String> ages = donnees.getMuseesSelectionnes().stream()
                .map(x -> x.getAnneeDeCreation()).collect(Collectors.toSet());
        int ageMoyen = 0;
        for (String age : ages) {
            if (!age.equals("N/A"))
                ageMoyen += Integer.valueOf(age);
        }
        ageMoyen /= ages.size();
        return "<p><ins>Ages des musées sélectionés :</p>" + ages.toString() + "<br>Age moyen des musées : " + ageMoyen
                + "<br>";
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
        diagrammes.add(Propriete.getCheminDossierDiagramme() + Propriete.getNomDiagrammeDomaineThematique());
        diagrammes.add(Propriete.getCheminDossierDiagramme() + Propriete.getNomDiagrammeCritere());
        diagrammes.add(Propriete.getCheminDossierDiagramme() + Propriete.getNomDiagrammeAnneeCreation());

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
                .map(x -> "Nom : " + x.getNomOfficiel() + " - Ville : " + x.getVille() + " - Url : <a href=\"https://"
                        + x.getUrl() + "\">"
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
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(Propriete.getCheminFichierRapportHtml()))) {
            // Crée un BufferedWriter pour écrire dans le fichier
            writer.write(contenu); // Écrit le contenu dans le fichier

        } catch (IOException e) {
            GestionErreur.logException("Une erreur s'est produite lors de l'enregistrement du rapport",
                    GenerateurRapport.class, e);
        }
    }
}