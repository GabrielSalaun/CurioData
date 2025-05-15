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

/**
 * Classe responsable de la génération dynamique de rapports HTML à partir des
 * données muséales traitées.
 * <p>
 * La classe {@code GenerateurRapport} centralise les fonctionnalités liées à la
 * création de rapports personnalisés. Elle assemble des sections textuelles,
 * tableaux statistiques et représentations graphiques selon les préférences
 * définies par l’utilisateur dans l’interface.
 * </p>
 *
 * <h3>Fonctionnalités principales :</h3>
 * <ul>
 * <li>Génération conditionnelle de sections selon les critères activés (ex. âge
 * des musées, répartition par région, etc.)</li>
 * <li>Intégration de graphiques (camemberts, barres, etc.) au format image ou
 * SVG</li>
 * <li>Ajout de listes détaillées de musées filtrés par thématique, localisation
 * ou statut</li>
 * <li>Création d’une structure HTML exportable et facilement imprimable</li>
 * </ul>
 *
 * <p>
 * Ce générateur peut être utilisé aussi bien pour une visualisation dans
 * l’application que pour un export en vue d’un partage ou d’un archivage.
 * </p>
 *
 * @author CurioData
 * @version 1.0
 */
public class GenerateurRapport {

    /**
     * Affiche les âges des musées sélectionnés.
     */
    private boolean afficherAgesMusees;

    /**
     * Affiche le nombre de musées par domaine.
     */
    private boolean afficherNbMuseesDomaines;

    /**
     * Affiche le nombre de musées par région.
     */
    private boolean afficherNbMuseesRegions;

    /**
     * Affiche le nombre de musées par département.
     */
    private boolean afficherNbMuseesDepartements;

    /**
     * Affiche les graphiques pour les domaines, critères et âges des musées.
     */
    private boolean afficherGraphiqueDomaine;

    /**
     * Affiche les graphiques pour les critères de sélection.
     */
    private boolean afficherGraphiqueCritere;

    /**
     * Affiche les graphiques pour les âges des musées.
     */
    private boolean afficherGraphiqueAge;

    /**
     * Affiche la liste des musées sélectionnés.
     */
    private boolean afficherListeMusees;

    /**
     * Instance de la classe Traitements pour accéder aux données traitées.
     */
    private Traitements donnees;

    /**
     * Constructeur de la classe {@code GenerateurRapport}.
     * <p>
     * Initialise les options d'affichage par défaut et crée une instance de
     * {@code Traitements} pour accéder aux données.
     * </p>
     */
    public GenerateurRapport() {
        this.donnees = PanelDescription.getDonnees();
    }

    /**
     * Renvoie l'état de l'option d'affichage des âges des musées.
     * 
     * @return true si l'affichage des âges des musées est activé, false sinon.
     * @see #setAfficherAgesMusees(boolean)
     */
    public boolean isAfficherAgesMusees() {
        return afficherAgesMusees;
    }

    /**
     * Définit l'état de l'option d'affichage des âges des musées.
     * 
     * @param afficherAgesMusees true pour activer l'affichage des âges des musées,
     *                           false sinon.
     */
    public void setAfficherAgesMusees(boolean afficherAgesMusees) {
        this.afficherAgesMusees = afficherAgesMusees;
    }

    /**
     * Renvoie l'état de l'option d'affichage du nombre de musées par domaine.
     * 
     * @return true si l'affichage du nombre de musées par domaine est activé, false
     *         sinon.
     * @see #setAfficherNbMuseesDomaines(boolean)
     */
    public boolean isAfficherNbMuseesDomaines() {
        return afficherNbMuseesDomaines;
    }

    /**
     * Définit l'état de l'option d'affichage du nombre de musées par domaine.
     * 
     * @param afficherNbMuseesDomaines true pour activer l'affichage du nombre de
     *                                 musées par domaine, false sinon.
     */
    public void setAfficherNbMuseesDomaines(boolean afficherNbMuseesDomaines) {
        this.afficherNbMuseesDomaines = afficherNbMuseesDomaines;
    }

    /**
     * Renvoie l'état de l'option d'affichage du nombre de musées par région.
     * 
     * @return true si l'affichage du nombre de musées par région est activé, false
     *         sinon.
     * @see #setAfficherNbMuseesRegions(boolean)
     */
    public boolean isAfficherNbMuseesRegions() {
        return afficherNbMuseesRegions;
    }

    /**
     * Définit l'état de l'option d'affichage du nombre de musées par région.
     * 
     * @param afficherNbMuseesRegions true pour activer l'affichage du nombre de
     *                                musées par région, false sinon.
     */
    public void setAfficherNbMuseesRegions(boolean afficherNbMuseesRegions) {
        this.afficherNbMuseesRegions = afficherNbMuseesRegions;
    }

    /**
     * Renvoie l'état de l'option d'affichage du nombre de musées par département.
     * 
     * @return true si l'affichage du nombre de musées par département est activé,
     *         false sinon.
     * @see #setAfficherNbMuseesDepartements(boolean)
     */
    public boolean isAfficherNbMuseesDepartements() {
        return afficherNbMuseesDepartements;
    }

    /**
     * Définit l'état de l'option d'affichage du nombre de musées par département.
     * 
     * @param afficherNbMuseesDepartements true pour activer l'affichage du nombre
     *                                     de musées par département, false sinon.
     */
    public void setAfficherNbMuseesDepartements(boolean afficherNbMuseesDepartements) {
        this.afficherNbMuseesDepartements = afficherNbMuseesDepartements;
    }

    /**
     * Renvoie l'état de l'option d'affichage des graphiques pour les domaines,
     * critères et âges des musées.
     * 
     * @return true si l'affichage des graphiques est activé, false sinon.
     */
    public boolean isAfficherGraphiqueDomaine() {
        return afficherGraphiqueDomaine;
    }

    /**
     * Renvoie l'état de l'option d'affichage des graphiques pour les critères de
     * sélection.
     * 
     * @return true si l'affichage des graphiques pour les critères est activé,
     *         false sinon.
     * @see #setAfficherGraphiqueCritere(boolean)
     */
    public boolean isAfficherGraphiqueCritere() {
        return afficherGraphiqueCritere;
    }

    /**
     * Renvoie l'état de l'option d'affichage des graphiques pour les âges des
     * musées.
     * 
     * @return true si l'affichage des graphiques pour les âges est activé, false
     *         sinon.
     * @see #setAfficherGraphiqueAge(boolean)
     */
    public boolean isAfficherGraphiqueAge() {
        return afficherGraphiqueAge;
    }

    /**
     * Définit l'état de l'option d'affichage des graphiques pour les domaines,
     * critères et âges des musées.
     * 
     * @param afficherGraph true pour activer l'affichage des graphiques, false
     *                      sinon.
     */
    public void setAfficherGraphiqueDomaine(boolean afficherGraph) {
        this.afficherGraphiqueDomaine = afficherGraph;
    }

    /**
     * Définit l'état de l'option d'affichage des graphiques pour les critères de
     * sélection.
     * 
     * @param afficherGraph true pour activer l'affichage des graphiques pour les
     *                      critères, false sinon.
     */
    public void setAfficherGraphiqueCritere(boolean afficherGraph) {
        this.afficherGraphiqueCritere = afficherGraph;
    }

    /**
     * Définit l'état de l'option d'affichage des graphiques pour les âges des
     * musées.
     * 
     * @param afficherGraph true pour activer l'affichage des graphiques pour les
     *                      âges, false sinon.
     */
    public void setAfficherGraphiqueAge(boolean afficherGraph) {
        this.afficherGraphiqueAge = afficherGraph;
    }

    /**
     * Renvoie l'état de l'option d'affichage de la liste des musées sélectionnés.
     * 
     * @return true si l'affichage de la liste des musées est activé, false sinon.
     * @see #setAfficherListeMusees(boolean)
     */
    public boolean isAfficherListeMusees() {
        return afficherListeMusees;
    }

    /**
     * Définit l'état de l'option d'affichage de la liste des musées sélectionnés.
     * 
     * @param afficherListeMusees true pour activer l'affichage de la liste des
     *                            musées, false sinon.
     */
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
                (afficherGraphiqueDomaine || afficherGraphiqueCritere || afficherGraphiqueAge ? afficherGraphs() : ""),
                (afficherListeMusees ? afficherListeMusees() : ""));

        Document doc = Jsoup.parse(html);
        return doc.toString();
    }

    /**
     * Génère une chaîne de caractères contenant des informations sur la sélection
     * actuelle, y compris la date et l'heure actuelles, ainsi que les domaines,
     * régions et départements sélectionnés.
     * <p>
     * La méthode récupère la date et l'heure actuelles en tenant compte du fuseau
     * horaire de l'utilisateur. Elle ajoute ensuite les informations sur les
     * domaines thématiques, les régions et les départements sélectionnés, si ces
     * derniers ne sont pas vides.
     * </p>
     *
     * @return Une chaîne HTML contenant la date, l'heure et les informations sur la
     *         sélection des domaines, régions et départements, formatée pour être
     *         affichée dans un rapport HTML.
     */
    private String afficherInfos() {
        Calendar calendar = Calendar.getInstance();
        TimeZone timeZone = calendar.getTimeZone();
        Date date = calendar.getTime();

        long ms = date.getTime();
        int offSet = timeZone.getOffset(ms);

        calendar.add(Calendar.MILLISECOND, offSet);
        date = calendar.getTime();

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

    /**
     * Affiche le nombre de musées sélectionnés et le nombre total de musées
     * disponibles.
     * 
     * @return Une chaîne de caractères indiquant le nombre de musées sélectionnés
     *         et le nombre total de musées disponibles, sous la forme "X musées
     *         sélectionnés sur Y musées disponibles".
     */
    private String afficherNbMusees() {
        return donnees.getMuseesSelectionnes().size() + " musées sélectionnés sur 1227 musées disponibles.";
    }

    /**
     * Affiche le nombre de musées sélectionnés pour chaque domaine thématique.
     * <p>
     * Cette méthode génère une liste HTML des domaines thématiques et du nombre de
     * musées sélectionnée qui correspondent à chaque domaine. Elle affiche cette
     * liste uniquement si des musées ont été sélectionnés et si l'option
     * d'affichage des musées par domaine thématique est activée.
     * </p>
     *
     * @return Une chaîne HTML contenant la liste des domaines thématiques et le
     *         nombre de musées associés, ou une chaîne vide si aucune donnée n'est
     *         disponible ou si l'affichage est désactivé.
     */
    private String afficherNbMuseesDomaines() {
        // Vérifie si des musées sont sélectionnés et si l'affichage des musées par
        // domaine est activé
        if (!donnees.getMuseesSelectionnes().isEmpty() && afficherNbMuseesDomaines) {
            // Initialise une chaîne pour stocker le contenu HTML
            String museesDomaineHtml = "<h2>Nombres de musées par domaine thématique :</h2><ul>";
            List<String> nbMusees = new ArrayList<>();
            // Parcourt chaque domaine thématique
            for (String domaine : donnees.getDomaineThematique()) {
                long i = donnees.getMuseesSelectionnes().stream() // Filtre les musées
                        // Sélectionne ceux qui contiennent le domaine thématique
                        .filter(x -> x.getDomainesThematiques().contains(domaine)).count();
                if (i > 0) { // Si le nombre de musées pour ce domaine est supérieur à 0
                    // Ajoute le domaine et le nombre de musées à la liste
                    nbMusees.add(domaine + " : " + i);
                }
            }
            // Construit la chaîne HTML avec les domaines et le nombre de musées
            for (String s : nbMusees) {
                museesDomaineHtml += "<li>" + s + "</li>";
            }
            // Retourne la chaîne HTML complète
            // Ferme la liste non ordonnée
            return museesDomaineHtml + "</ul>";
        } else {
            return ""; // Retourne une chaîne vide si aucune donnée n'est disponible ou si
            // l'affichage est désactivé
        }
    }
    /**
     * Affiche le nombre de musées sélectionnés par région.
     * <p>
     * Cette méthode génère une liste HTML des régions et du nombre de musées
     * sélectionnés dans chaque région. Elle affiche cette liste uniquement si des
     * musées ont été sélectionnés et si l'option d'affichage des musées par région
     * est activée.
     * </p>
     *
     * @return Une chaîne HTML contenant la liste des régions et le nombre de musées
     *         associés, ou une chaîne vide si aucune donnée n'est disponible ou si
     *         l'affichage est désactivé.
     */
    private String afficherNbMuseesRegions() {
        // Vérifie si des musées sont sélectionnés et si l'affichage des musées par
        // région est activé
        if (!donnees.getMuseesSelectionnes().isEmpty() && afficherNbMuseesRegions) {
            // Initialise une chaîne pour stocker le contenu HTML
            String museesRegionsHtml = "<h2>Nombres de musées par région :</h2><ul>";
            // Crée une liste pour stocker le nombre de musées par région
            List<String> nbMusees = new ArrayList<>();

            // Parcourt chaque région
            for (String region : donnees.getRegions()) {
                // Filtre les musées sélectionnés pour compter ceux qui appartiennent à la
                // région actuelle
                long i = donnees.getMuseesSelectionnes().stream()
                        // Sélectionne ceux qui appartiennent à la région
                        .filter(x -> x.getRegion().equals(region)).count();
                if (i > 0) { // Si le nombre de musées pour cette région est supérieur à 0
                    // Ajoute la région et le nombre de musées à la liste
                    nbMusees.add(region + " : " + i);
                }
            }
            // Construit la chaîne HTML avec les régions et le nombre de musées
            for (String s : nbMusees) {
                museesRegionsHtml += "<li>" + s + "</li>";
            }
            // Retourne la chaîne HTML complète

            return museesRegionsHtml + "</ul>";
        } else {
            return "";
        }
    }

    /**
     * Affiche le nombre de musées sélectionnés par région.
     * <p>
     * Cette méthode génère une liste HTML des régions et du nombre de musées
     * sélectionnés dans chaque région. Elle affiche cette liste uniquement si des
     * musées ont été sélectionnés et si l'option d'affichage des musées par région
     * est activée.
     * </p>
     *
     * @return Une chaîne HTML contenant la liste des régions et le nombre de musées
     *         associés, ou une chaîne vide si aucune donnée n'est disponible ou si
     *         l'affichage est désactivé.
     */
    private String afficherNbMuseesDepartements() {
        // Vérifie si des musées sont sélectionnés et si l'affichage des musées par
        // département est activé
        if (!donnees.getMuseesSelectionnes().isEmpty() && afficherNbMuseesDepartements) {
            // Initialise une chaîne pour stocker le contenu HTML
            String museesDepartementsHtml = "<h2>Nombres de musées par département :</h2><ul>";
            // Crée une liste pour stocker le nombre de musées par département
            List<String> nbMusees = new ArrayList<>();

            // Parcourt chaque département
            for (String departement : donnees.getDepartements()) {
                // Filtre les musées sélectionnés pour compter ceux qui appartiennent au
                // département actuel
                long i = donnees.getMuseesSelectionnes().stream()
                        // Sélectionne ceux qui appartiennent au département actuel
                        .filter(x -> x.getDepartement().equals(departement)).count();
                if (i > 0) {
                    // Si le nombre de musées pour ce département est supérieur à 0
                    // Ajoute le département et le nombre de musées à la liste
                    nbMusees.add(departement + " : " + i);
                }
            }
            // Construit la chaîne HTML avec les départements et le nombre de musées
            // Parcourt la liste des musées par département et ajoute chaque élément à la
            // chaîne HTML
            for (String s : nbMusees) {
                // Ajoute chaque département et le nombre de musées à la chaîne HTML
                museesDepartementsHtml += "<li>" + s + "</li>";
            }

            // Retourne la chaîne HTML complète
            return museesDepartementsHtml + "</ul>";
        } else { // Retourne une chaîne vide si aucune donnée n'est disponible ou si
            // l'affichage est désactivé
            return "";
        }
    }

    /**
     * Affiche les âges des musées sélectionnés.
     * <p>
     * Cette méthode génère une section HTML qui liste les âges des musées
     * sélectionnés, ainsi que l'âge moyen de ces musées. Les âges sont calculés à
     * partir de l'année de création des musées, et l'âge moyen est basé sur les
     * musées dont l'âge est spécifié. La section est affichée uniquement si
     * l'option d'affichage des âges des musées est activée.
     * </p>
     *
     * @return Une chaîne HTML contenant les âges des musées sélectionnés ainsi que
     *         l'âge moyen des musées, ou une chaîne vide si l'affichage est
     *         désactivé. Si l'âge moyen ne peut être calculé, un message "non
     *         spécifié" est retourné.
     */
    private String afficherAgesMusees() {
        // Vérifie si des musées sont sélectionnés et si l'affichage des âges est
        // activé
        if (afficherAgesMusees) {
            // Initialise une chaîne pour stocker le contenu HTML
            String museesAgeHtml = "<h2>Ages des musées sélectionnés :</h2><p>";
            // Crée un ensemble pour stocker les âges uniques des musées
            Set<String> ages = donnees.getMuseesSelectionnes().stream()
                    // Filtre les musées pour ne garder que ceux dont l'année de création est
                    // spécifiée
                    .map(x -> x.getAnneeDeCreation())
                    // Filtre les âges valides (non specifies)
                    .collect(Collectors.toSet());
            int anneActuelle = Year.now().getValue(); // Récupère l'année actuelle
            int ageMoyen = 0; // Âge moyen des musées
            int nbMuseesAges = 0; // Nombre de musées ayant un âge valide
            for (String age : ages) { // Parcourt les âges uniques
                if (!age.equals("non specifie")) { // Vérifie si l'âge est spécifié
                    ageMoyen += (anneActuelle - Integer.valueOf(age)); // Calcule l'âge
                    nbMuseesAges++; // Incrémente le nombre de musées ayant un âge valide
                }
            }
            // Calcule l'âge moyen en divisant la somme des âges par le nombre de musées
            // ayant un âge valide
            ageMoyen = (nbMuseesAges > 0 ? ageMoyen / nbMuseesAges : 0); // Évite la
            // division par zéro
            if (ageMoyen <= 0) { // Si l'âge moyen est inférieur ou égal à 0
                return museesAgeHtml += ages.toString() + "<br>Age moyen des musées : non specifie"
                        + "</p>";
            }
            // Construit la chaîne HTML avec les âges et l'âge moyen
            // Affiche les âges uniques des musées et l'âge moyen
            return museesAgeHtml += ages.toString() + "<br>Age moyen des musées : " + ageMoyen + " ans"
                    + "</p>";
        } else { // Retourne une chaîne vide si l'affichage est désactivé
            // Si l'affichage des âges n'est pas activé, retourne une chaîne vide
            return "";
        }
    }

    /**
     * Affiche les diagrammes générés dans le rapport.
     * <p>
     * Cette méthode vérifie les options d'affichage des diagrammes pour les
     * différents critères (domaines thématiques, critères de sélection, âges des
     * musées) et génère une section HTML contenant les diagrammes correspondants.
     * Chaque diagramme est inséré dans un élément <div> avec un identifiant
     * "diagrammes". Les fichiers SVG des diagrammes sont récupérés à partir du
     * disque et intégrés dans le rapport. Si le fichier SVG n'est pas trouvé, une
     * exception est lancée. Les diagrammes sont redimensionnés en fonction de
     * l'échelle (en utilisant un facteur de mise à l'échelle).
     * </p>
     *
     * @return Une chaîne de caractères HTML contenant les diagrammes (en format
     *         SVG) pour les critères sélectionnés. Si aucun diagramme n'est
     *         sélectionné, une chaîne vide est retournée. En cas d'erreur de
     *         lecture d'un fichier SVG, une exception est levée.
     */
    private String afficherGraphs() {
        String str = "<h2>Diagrammes :</h2><div id=\"diagrammes\">";

        if (isAfficherGraphiqueDomaine()) {
            // Vérifie si l'affichage des graphiques pour les domaines est activé
            IDataVisualiseur diag = PanelResultat.diagDomaines;
            // Récupère le diagramme des domaines thématiques
            double scaleFactor = (1850 / diag.largeur());
            // Calcule le facteur d'échelle pour redimensionner le diagramme
            // Initialise une chaîne pour stocker le contenu du diagramme
            String strDiag = "";

            try {
                // Lit le fichier SVG du diagramme des domaines thématiques
                File file = new File(
                        Propriete.getCheminDossierDiagramme() + Propriete.getNomDiagrammeDomaineThematique());
                // Ouvre le fichier et lit son contenu
                Scanner myReader = new Scanner(file);
                while (myReader.hasNextLine()) { // Lit chaque ligne du fichier
                    // Ajoute la ligne à la chaîne de contenu du diagramme
                    strDiag += myReader.nextLine();
                }
                // Remplace la balise SVG par une balise SVG redimensionnée
                // Vérifie si le facteur d'échelle est inférieur à 1
                if (scaleFactor < 1) {
                    strDiag = strDiag.replaceFirst("svg w",
                            "svg transform=\"scale(" + scaleFactor + ")\" w");
                } else {
                    // Si le facteur d'échelle est supérieur ou égal à 1, ne pas redimensionner
                    // Remplace la balise SVG par une balise SVG non redimensionnée
                    strDiag = strDiag.replaceFirst("svg w",
                            "svg transform=\"scale(" + 1 + ")\" w");
                }
                // Ajoute le contenu du diagramme à la chaîne de résultats
                // Ajoute le diagramme à la chaîne de résultats
                str += strDiag + "<br>";
                myReader.close();

            } catch (FileNotFoundException e) { // Gère l'exception si le fichier n'est pas trouvé
                // Lance une exception critique si le fichier n'est pas trouvé
                throw new ErreurCritique(
                        "Veuillez vérifier que le fichier n'est pas ouvert dans un autre programme",
                        GenerateurRapport.class,
                        new FileNotFoundException("Le fichier n'a pas été trouvé"));
            }
        }

        if (isAfficherGraphiqueCritere()) { // Vérifie si l'affichage des graphiques pour les critères est activé
            // Récupère le diagramme des critères de sélection
            IDataVisualiseur diag = PanelResultat.diagCriteres;
            // Calcule le facteur d'échelle pour redimensionner le diagramme
            double scaleFactor = (1850 / diag.largeur());
            // Initialise une chaîne pour stocker le contenu du diagramme
            String strDiag = "";

            try {
                File file = new File(
                        // Lit le fichier SVG du diagramme des critères de sélection
                        Propriete.getCheminDossierDiagramme() + Propriete.getNomDiagrammeCritere());
                // Ouvre le fichier et lit son contenu
                Scanner myReader = new Scanner(file);
                // Ouvre le fichier et lit son contenu
                while (myReader.hasNextLine()) {
                    // Ajoute la ligne à la chaîne de contenu du diagramme
                    strDiag += myReader.nextLine();
                }
                // Remplace la balise SVG par une balise SVG redimensionnée
                if (scaleFactor < 1) {
                    // Vérifie si le facteur d'échelle est inférieur à 1
                    // Remplace la balise SVG par une balise SVG redimensionnée
                    strDiag = strDiag.replaceFirst("svg w",
                            "svg transform=\"scale(" + scaleFactor + ")\" w");
                } else {
                    // Si le facteur d'échelle est supérieur ou égal à 1, ne pas redimensionner
                    // Remplace la balise SVG par une balise SVG non redimensionnée
                    strDiag = strDiag.replaceFirst("svg w",
                            "svg transform=\"scale(" + 1 + ")\" w");
                }
                // Ajoute le contenu du diagramme à la chaîne de résultats
                str += strDiag + "<br>";
                // Ferme le scanner
                myReader.close();
            } catch (FileNotFoundException e) { // Gère l'exception si le fichier n'est pas trouvé
                // Lance une exception critique si le fichier n'est pas trouvé
                throw new ErreurCritique(
                        "Veuillez vérifier que le fichier n'est pas ouvert dans un autre programme",
                        GenerateurRapport.class,
                        new FileNotFoundException("Le fichier n'a pas été trouvé"));
            }
        }
        if (isAfficherGraphiqueAge()) {
            IDataVisualiseur diag = PanelResultat.diagAgesMusees;
            // Récupère le diagramme des âges des musées
            double scaleFactor = (1850 / diag.largeur());
            // Calcule le facteur d'échelle pour redimensionner le diagramme
            String strDiag = "";
            // Initialise une chaîne pour stocker le contenu du diagramme

            try {
                File file = new File(
                        // Lit le fichier SVG du diagramme des âges des musées
                        Propriete.getCheminDossierDiagramme() + Propriete.getNomDiagrammeAnneeCreation());
                // Ouvre le fichier et lit son contenu
                Scanner myReader = new Scanner(file);
                // Ouvre le fichier et lit son contenu
                while (myReader.hasNextLine()) {
                    // Ajoute la ligne à la chaîne de contenu du diagramme
                    strDiag += myReader.nextLine();
                }
                // Remplace la balise SVG par une balise SVG redimensionnée
                // Vérifie si le facteur d'échelle est inférieur à 1
                if (scaleFactor < 1) {
                    strDiag = strDiag.replaceFirst("svg w",
                            "svg transform=\"scale(" + scaleFactor + ")\" w");
                } else {
                    // Si le facteur d'échelle est supérieur ou égal à 1, ne pas redimensionner
                    // Remplace la balise SVG par une balise SVG non redimensionnée
                    strDiag = strDiag.replaceFirst("svg w",
                            "svg transform=\"scale(" + 1 + ")\" w");
                }
                // Ajoute le contenu du diagramme à la chaîne de résultats
                str += strDiag + "<br>";
                myReader.close(); // Ferme le scanner
            } catch (FileNotFoundException e) { // Gère l'exception si le fichier n'est pas trouvé
                // Lance une exception critique si le fichier n'est pas trouvé
                throw new ErreurCritique(
                        "Veuillez vérifier que le fichier n'est pas ouvert dans un autre programme",
                        GenerateurRapport.class,
                        new FileNotFoundException("Le fichier n'a pas été trouvé"));
            }
        }
        return str + "</div>";
    }

    /**
     * Affiche la liste des musées sélectionnés.
     * <p>
     * Cette méthode génère une liste HTML des musées sélectionnés, en affichant
     * leur nom officiel, leur ville et leur URL. La liste est affichée uniquement
     * si l'option d'affichage de la liste des musées est activée.
     * </p>
     *
     * @return Une chaîne HTML contenant la liste des musées sélectionnés, ou une
     *         chaîne vide si aucune donnée n'est disponible ou si l'affichage est
     *         désactivé.
     */
    private String afficherListeMusees() {
        // Vérifie si des musées sont sélectionnés et si l'affichage de la liste est
        if (!donnees.getMuseesSelectionnes().isEmpty() && afficherListeMusees) {
            // Initialise une chaîne pour stocker le contenu HTML
            String str = "<h2>Liste des musées sélectionnés :</h2><ul id=\"liste-musees\">";
            // Crée une liste pour stocker les informations des musées
            // Parcourt chaque musée sélectionné
            List<String> listMusees = donnees.getMuseesSelectionnes().stream()
                    // Filtre les musées sélectionnés
                    // Sélectionne ceux qui ont une URL valide
                    .map(x -> "Nom : " + x.getNomOfficiel() + " - Ville : " + x.getVille()
                            + " - Url : <a href=\"https://"
                            + x.getUrl() + "\">"
                            + x.getUrl() + "</a>")
                    .toList();
            // Construit la chaîne HTML avec les musées sélectionnés
            for (String s : listMusees) {
                str += "<li>" + s + "</li>";
            }
            // Retourne la chaîne HTML complète
            // Ferme la liste non ordonnée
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
     * @throws ErreurCritique Si une erreur d'entrée/sortie survient lors de
     *                        l'enregistrement du fichier, une exception est lancée.
     */
    public void enregistrerRapport(String contenu) {
        // Vérifie si le contenu est vide
        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(Propriete.getCheminFichierRapportHtml(),
                        // Utilisation de l'encodage UTF-8 pour le fichier
                        StandardCharsets.UTF_8))) {
            // Crée un BufferedWriter pour écrire dans le fichier
            writer.write(contenu); // Écrit le contenu dans le fichier

        } catch (IOException e) { // Gère l'exception si une erreur d'entrée/sortie survient
            throw new ErreurCritique(
                    "Veuillez vérifier que le fichier n'est pas ouvert dans un autre programme",
                    GenerateurRapport.class,
                    new IOException("Une erreur s'est produite lors de l'enregistrement du rapport"));
        }
    }
}