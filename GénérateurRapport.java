import java.io.BufferedWriter; // Importation de BufferedWriter pour écrire dans un fichier
import java.io.FileWriter; // Importation de FileWriter pour écrire dans un fichier
import java.io.IOException; 

public class GénérateurRapport {

    public static void main(String[] args) {
        // Exemple d'utilisation
        GénérateurRapport générateur = new GénérateurRapport();
        String rapportHTML = générateur.générerRapportHTML("Mon Rapport", "Ceci est le contenu de mon rapport.");
        générateur.enregistrerRapport(rapportHTML);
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
        html.append("</body>"); // Fin du corps
        html.append("</html>"); // Fin du document HTML
        return html.toString(); // Retourne le document HTML sous forme de chaîne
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
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("data/rapport.html"))) { //  Crée un BufferedWriter pour écrire dans le fichier
            writer.write(contenu); // Écrit le contenu dans le fichier
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
