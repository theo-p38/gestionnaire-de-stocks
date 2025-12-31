package Model;

public class CaracteristiquesInfos {
    private int produit;
    private String caracteristique;
    private String valeur;

    public CaracteristiquesInfos(int produit, String caracteristique, String valeur) {
        this.produit = produit;
        this.caracteristique = caracteristique;
        this.valeur = valeur;
    }

    public CaracteristiquesInfos() {}

    public int getProduit() {
        return produit;
    }

    public void setProduit(int produit) {
        this.produit = produit;
    }

    public String getCaracteristique() {
        return caracteristique;
    }

    public void setCaracteristique(String caracteristique) {
        this.caracteristique = caracteristique;
    }

    public String getValeur() {
        return valeur;
    }

    public void setValeur(String valeur) {
        this.valeur = valeur;
    }

    @Override
    public String toString() {
        return "CaracteristiquesInfos{" +
                "produit=" + produit +
                ", caracteristique='" + caracteristique + '\'' +
                ", valeur='" + valeur + '\'' +
                '}';
    }
}
