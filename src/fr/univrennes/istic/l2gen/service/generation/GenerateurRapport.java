package src.fr.univrennes.istic.l2gen.service.generation;

import java.io.BufferedWriter; // Importation de BufferedWriter pour écrire dans un fichier
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter; // Importation de FileWriter pour écrire dans un fichier
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Year;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.TimeZone;
import java.util.stream.Collectors;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import fr.univrennes.istic.l2gen.visustats.IDataVisualiseur;
import src.fr.univrennes.istic.l2gen.constants.Propriete;
import src.fr.univrennes.istic.l2gen.exceptions.ErreurCritique;
import src.fr.univrennes.istic.l2gen.service.gestion.Traitements;
import src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelDescription;
import src.fr.univrennes.istic.l2gen.ui.panels.panel_interface.PanelResultat;

public class GenerateurRapport {
    private boolean afficherAgesMusees;
    private boolean afficherNbMuseesDomaines;
    private boolean afficherNbMuseesRegions;
    private boolean afficherNbMuseesDepartements;
    private boolean afficherGraphDomaine;
    private boolean afficherGraphCritere;
    private boolean afficherGraphAge;
    private boolean afficherListeMusees;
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

    public boolean isAfficherGraphDomaine() {
        return afficherGraphDomaine;
    }

    public boolean isAfficherGraphCritere() {
        return afficherGraphCritere;
    }

    public boolean isAfficherGraphAge() {
        return afficherGraphAge;
    }

    public void setAfficherGraphDomaine(boolean afficherGraph) {
        this.afficherGraphDomaine = afficherGraph;
    }

    public void setAfficherGraphCritere(boolean afficherGraph) {
        this.afficherGraphCritere = afficherGraph;
    }

    public void setAfficherGraphAge(boolean afficherGraph) {
        this.afficherGraphAge = afficherGraph;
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
    public String genererRapportHTML(String titre, String contenu) {
        donnees = PanelDescription.getDonnees();
        donnees.museesCorrespondants();

        String html = String.format(
                """
                        <!DOCTYPE html>
                        <html lang=\"fr\">
                            <head>
                                <meta charset=\"UTF-8\" /><meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\" />
                                <link rel=\"stylesheet\" href=\"style.css\" />
                                <!-- <script src="pdfExport.js"></script> -->
                                <title>%s</title>
                            </head>
                            <body>
                                <h1>%s</h1>
                                    <p>%s</p>
                                    <h2>Informations :</h2>
                                        <p>%s</p>
                                    <h2>Nombres total de musées sélectionnés :</h2>
                                        <p>%s</p>
                                    %s
                                    %s
                                    %s
                                    %s
                                    %s
                                    %s
                                    <button id="export2PDF">Export to PDF</button>

                                <script src="https://cdnjs.cloudflare.com/ajax/libs/html2pdf.js/0.10.1/html2pdf.bundle.min.js" integrity="sha512-GsLlZN/3F2ErC5ifS5QtgpiJtWd43JWSuIgh7mbzZ8zBps+dvLusV+eNQATqgA/HdeKFVgA5v3S/cIrLF7QnIg==" crossorigin="anonymous" referrerpolicy="no-referrer"></script>
                                <script src="script.js"></script>


                            </body>
                        </html>
                                    """,
                titre, titre, contenu, afficherInfos(), afficherNbMusees(),
                (afficherNbMuseesDomaines ? afficherNbMuseesDomaines() : ""),
                (afficherNbMuseesRegions ? afficherNbMuseesRegions() : ""),
                (afficherNbMuseesDepartements ? afficherNbMuseesDepartements() : ""),
                (afficherAgesMusees ? afficherAgesMusees() : ""),
                (afficherGraphDomaine || afficherGraphCritere || afficherGraphAge ? afficherGraphs() : ""),
                (afficherListeMusees ? afficherListeMusees() : ""));

        Document doc = Jsoup.parse(html);
        return doc.toString();
    }

    private String afficherInfos() {
        Calendar cal = Calendar.getInstance();
        TimeZone tz = cal.getTimeZone();
        Date date = cal.getTime();

        long ms = date.getTime();
        int offSet = tz.getOffset(ms);

        cal.add(Calendar.MILLISECOND, offSet);
        date = cal.getTime();

        return ("Date : "
                + date.toInstant().toString().substring(0, 16).replace("T", " ")
                + "<br>")
                + (!PanelDescription.getDomainesSelectionnees().isEmpty()
                        ? ("Domaines thématiques sélectionnés - " + PanelDescription.getDomainesSelectionnees()
                                + "<br>")
                        : "")
                + (!PanelDescription.getRegionsSelectionnees().isEmpty()
                        ? ("Régions sélectionées - " + PanelDescription.getRegionsSelectionnees() + "<br>")
                        : "")
                + (!PanelDescription.getDepartementsSelectionnees().isEmpty()
                        ? ("Départements sélectionnés - " + PanelDescription.getDepartementsSelectionnees() + "<br>")
                        : "");
    }

    private String afficherNbMusees() {
        return donnees.getMuseesSelectionnes().size() + " musées sélectionnés sur 1227 musées disponibles.";
    }

    private String afficherNbMuseesDomaines() {
        if (!donnees.getMuseesSelectionnes().isEmpty() && afficherNbMuseesDomaines) {
            String str = "<h2>Nombres de musées par domaine thématique :</h2><ul>";
            List<String> nbMusees = new ArrayList<>();

            for (String domaine : donnees.getDomaineThematique()) {
                long i = donnees.getMuseesSelectionnes().stream()
                        .filter(x -> x.getDomainesThematiques().contains(domaine)).count();
                if (i > 0) {
                    nbMusees.add(domaine + " : " + i);
                }
            }
            for (String s : nbMusees) {
                str += "<li>" + s + "</li>";
            }

            return str + "</ul>";
        } else {
            return "";
        }
    }

    private String afficherNbMuseesRegions() {
        if (!donnees.getMuseesSelectionnes().isEmpty() && afficherNbMuseesRegions) {
            String str = "<h2>Nombres de musées par région :</h2><ul>";
            List<String> nbMusees = new ArrayList<>();

            for (String region : donnees.getRegions()) {
                long i = donnees.getMuseesSelectionnes().stream()
                        .filter(x -> x.getRegion().equals(region)).count();
                if (i > 0) {
                    nbMusees.add(region + " : " + i);
                }
            }
            for (String s : nbMusees) {
                str += "<li>" + s + "</li>";
            }

            return str + "</ul>";
        } else {
            return "";
        }
    }

    private String afficherNbMuseesDepartements() {
        if (!donnees.getMuseesSelectionnes().isEmpty() && afficherNbMuseesDepartements) {
            String str = "<h2>Nombres de musées par département :</h2><ul>";
            List<String> nbMusees = new ArrayList<>();

            for (String departement : donnees.getDepartements()) {
                long i = donnees.getMuseesSelectionnes().stream()
                        .filter(x -> x.getDepartement().equals(departement)).count();
                if (i > 0) {
                    nbMusees.add(departement + " : " + i);
                }
            }
            for (String s : nbMusees) {
                str += "<li>" + s + "</li>";
            }

            return str + "</ul>";
        } else {
            return "";
        }
    }

    private String afficherAgesMusees() {
        if (afficherAgesMusees) {
            String str = "<h2>Ages des musées sélectionnés :</h2><p>";
            Set<String> ages = donnees.getMuseesSelectionnes().stream()
                    .map(x -> x.getAnneeDeCreation())
                    .collect(Collectors.toSet());
            int anneActuelle = Year.now().getValue();
            int ageMoyen = 0;
            int nbMuseesAges = 0; // Nombre de musées ayant un âge valide
            for (String age : ages) {
                if (!age.equals("non Spécifié")) {
                    ageMoyen += (anneActuelle - Integer.valueOf(age));
                    nbMuseesAges++;
                }
            }
            ageMoyen = (nbMuseesAges > 0 ? ageMoyen / nbMuseesAges : 0);
            if (ageMoyen <= 0) {
                return str += ages.toString() + "<br>Age moyen des musées : non spécifié"
                        + "</p>";
            }
            return str += ages.toString() + "<br>Age moyen des musées : " + ageMoyen + " ans"
                    + "</p>";
        } else {
            return "";
        }
    }

    private String afficherGraphs() {
        String str = "<h2>Diagrammes :</h2><div id=\"diagrammes\">";

        if (isAfficherGraphDomaine()) {
            IDataVisualiseur diag = PanelResultat.diagDomaines;
            double scaleFactor = (1850 / diag.largeur());
            String strDiag = "";

            try {
                File file = new File(
                        Propriete.getCheminDossierDiagramme() + Propriete.getNomDiagrammeDomaineThematique());
                Scanner myReader = new Scanner(file);
                while (myReader.hasNextLine()) {
                    strDiag += myReader.nextLine();
                }
                if (scaleFactor < 1) {
                    strDiag = strDiag.replaceFirst("svg w",
                            "svg transform=\"scale(" + scaleFactor + ")\" w");
                } else {
                    strDiag = strDiag.replaceFirst("svg w",
                            "svg transform=\"scale(" + 1 + ")\" w");
                }
                str += strDiag + "<br>";
                myReader.close();
            } catch (FileNotFoundException e) {
                throw new ErreurCritique(
                        "Veuillez vérifier que le fichier n'est pas ouvert dans un autre programme",
                        GenerateurRapport.class,
                        new FileNotFoundException("Le fichier n'a pas été trouvé"));
            }
        }
        if (isAfficherGraphCritere()) {
            IDataVisualiseur diag = PanelResultat.diagCriteres;
            double scaleFactor = (1850 / diag.largeur());
            String strDiag = "";

            try {
                File file = new File(
                        Propriete.getCheminDossierDiagramme() + Propriete.getNomDiagrammeCritere());
                Scanner myReader = new Scanner(file);
                while (myReader.hasNextLine()) {
                    strDiag += myReader.nextLine();
                }
                if (scaleFactor < 1) {
                    strDiag = strDiag.replaceFirst("svg w",
                            "svg transform=\"scale(" + scaleFactor + ")\" w");
                } else {
                    strDiag = strDiag.replaceFirst("svg w",
                            "svg transform=\"scale(" + 1 + ")\" w");
                }
                str += strDiag + "<br>";
                myReader.close();
            } catch (FileNotFoundException e) {
                throw new ErreurCritique(
                        "Veuillez vérifier que le fichier n'est pas ouvert dans un autre programme",
                        GenerateurRapport.class,
                        new FileNotFoundException("Le fichier n'a pas été trouvé"));
            }
        }
        if (isAfficherGraphAge()) {
            IDataVisualiseur diag = PanelResultat.diagAgesMusees;
            double scaleFactor = (1850 / diag.largeur());
            String strDiag = "";

            try {
                File file = new File(
                        Propriete.getCheminDossierDiagramme() + Propriete.getNomDiagrammeAnneeCreation());
                Scanner myReader = new Scanner(file);
                while (myReader.hasNextLine()) {
                    strDiag += myReader.nextLine();
                }
                if (scaleFactor < 1) {
                    strDiag = strDiag.replaceFirst("svg w",
                            "svg transform=\"scale(" + scaleFactor + ")\" w");
                } else {
                    strDiag = strDiag.replaceFirst("svg w",
                            "svg transform=\"scale(" + 1 + ")\" w");
                }
                str += strDiag + "<br>";
                myReader.close();
            } catch (FileNotFoundException e) {
                throw new ErreurCritique(
                        "Veuillez vérifier que le fichier n'est pas ouvert dans un autre programme",
                        GenerateurRapport.class,
                        new FileNotFoundException("Le fichier n'a pas été trouvé"));
            }
        }
        return str + "</div>";
    }

    private String afficherListeMusees() {
        if (!donnees.getMuseesSelectionnes().isEmpty() && afficherListeMusees) {
            String str = "<h2>Liste des musées sélectionnés :</h2><ul id=\"liste-musees\">";
            List<String> listMusees = donnees.getMuseesSelectionnes().stream()
                    .map(x -> "Nom : " + x.getNomOfficiel() + " - Ville : " + x.getVille()
                            + " - Url : <a href=\"https://"
                            + x.getUrl() + "\">"
                            + x.getUrl() + "</a>")
                    .toList();
            for (String s : listMusees) {
                str += "<li>" + s + "</li>";
            }
            return str + "</ul>";
        } else {
            return "";
        }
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
        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(Propriete.getCheminFichierRapportHtml(),
                        // Utilisation de l'encodage UTF-8 pour le fichier
                        StandardCharsets.UTF_8))) {
            // Crée un BufferedWriter pour écrire dans le fichier
            writer.write(contenu); // Écrit le contenu dans le fichier

        } catch (IOException e) {
            throw new ErreurCritique(
                    "Veuillez vérifier que le fichier n'est pas ouvert dans un autre programme",
                    GenerateurRapport.class,
                    new IOException("Une erreur s'est produite lors de l'enregistrement du rapport"));
        }
    }
}