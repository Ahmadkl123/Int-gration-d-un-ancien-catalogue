public class Main {
    public static void main(String[] args) {
        AncienCatalogue ancienSysteme = new AncienCatalogue();
        // Le client manipule uniquement l'interface Catalogue
        Catalogue catalogue = new AdaptateurCatalogue(ancienSysteme);

        System.out.println("=== Test 1 : Recherche d'un titre présent ===");
        System.out.println(catalogue.rechercher("Clean Code"));

        System.out.println("\n=== Test 2 : Recherche d'un titre absent ===");
        System.out.println(catalogue.rechercher("Intelligence Artificielle"));
    }
}