package Model;

public class SalleDeVente {
    private int idSalle;
    private String nomSalle;
    private String categorie;

    public SalleDeVente(int id, String nom, String categorie) {
        this.idSalle = id;
        this.nomSalle = nom;
        this.categorie = categorie;
    }

    public SalleDeVente(String nom, String categorie) {
        this.nomSalle = nom;
        this.categorie = categorie;
    }

    public int getIdSalle() {
        return idSalle;
    }


    public String getNomSalle() {
        return nomSalle;
    }

    public String getCategorie() {
        return categorie;
    }

    public void setNomSalle(String nomSalle) {
        this.nomSalle = nomSalle;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public void setIdSalle(int idSalle) {
        this.idSalle = idSalle;
    }

    @Override
    public String toString() {
        return "SalleDeVente{" +
                "idSalle=" + idSalle +
                ", nomSalle='" + nomSalle + '\'' +
                ", categorie='" + categorie + '\'' +
                '}';
    }
}