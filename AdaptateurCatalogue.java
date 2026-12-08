public class AdaptateurCatalogue implements Catalogue {
    private AncienCatalogue ancienCatalogue;

    public AdaptateurCatalogue(AncienCatalogue ancienCatalogue) {
        this.ancienCatalogue = ancienCatalogue;
    }

    @Override
    public String rechercher(String critere) {
        // Traduction de l'appel vers la méthode de l'ancien système
        return ancienCatalogue.chercherDocumentParTitre(critere);
    }
}