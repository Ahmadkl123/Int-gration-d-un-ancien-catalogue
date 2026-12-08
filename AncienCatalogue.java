import java.util.HashMap;
import java.util.Map;

public class AncienCatalogue {
    private Map<String, String> documents;

    public AncienCatalogue() {
        documents = new HashMap<>();
        documents.put("Clean Code", "Clean Code - Robert C. Martin (Édition 2008, Rayon Informatique)");
        documents.put("Design Patterns", "Design Patterns - Gang of Four (Édition 1994, Rayon Génie Logiciel)");
        documents.put("Java Avancé", "Java Avancé - Jean Dupont (Édition 2022, Rayon Programmation)");
    }

    public String chercherDocumentParTitre(String titre) {
        if (documents.containsKey(titre)) {
            return documents.get(titre);
        }
        return "Document introuvable dans l'ancien catalogue : " + titre;
    }
}