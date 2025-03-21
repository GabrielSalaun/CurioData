package src.fr.univrennes.istic.l2gen.musee;

public class Propriete {
    //URL du fichier JSON à télécharger.
    private static final String URL_JSON = "https://data.culture.gouv.fr/api/explore/v2.1/catalog/datasets/musees-de-france-base-museofile/exports/json";
    //Nom du fichier JSON enregistré localement.
    private static final String CHEMINFICHIERCSV = "data/musees.csv";
    private static final String CHEMINFICHIERJSON = "data/musees-de-france-base-musee.json";

    public static String getUrlJson() {
        return URL_JSON;
    }

    public static String getCheminFichierCsv() {
        return CHEMINFICHIERCSV;
    }

    public static String getCheminFichierJson() {
        return CHEMINFICHIERJSON;
    }
}
