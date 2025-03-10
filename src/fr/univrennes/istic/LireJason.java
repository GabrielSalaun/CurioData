package fr.univrennes.istic;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class LireJason {
  
    
    
    public static List<Musee> lireMusees(String fichier) {
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            return objectMapper.readValue(new File(fichier), new TypeReference<List<Musee>>() {});
          } catch (IOException e) {
            System.out.println("erreur de lecture du JSON.");
            e.printStackTrace();
            return null;
        }
   }
    
}
