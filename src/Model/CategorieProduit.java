package Model;

public class CategorieProduit {
    private String nomCategorie;
    private String description;

    public CategorieProduit(String nomCategorie, String description) {
        this.nomCategorie = nomCategorie;
        this.description = description;
    }

    public CategorieProduit() {}

    public String getNomCategorie() {
        return nomCategorie;
    }

    public void setNomCategorie(String nomCategorie) {
        this.nomCategorie = nomCategorie;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String toString() {
        return "Catégorie : " + nomCategorie + ", Description : " + description;
    }
}
