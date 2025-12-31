package Model;

import Model.DAO.CategorieProduitDAO;
import Model.DAO.ProduitDAO;

import java.util.ArrayList;
import java.util.List;

public class DataApp {
    private Utilisateur currentUser = null;
    private List<CategorieProduit> categorieProduits = new ArrayList<CategorieProduit>();
    private List<Produit> currentUserProducts = new ArrayList<Produit>();

    public DataApp() {
        this.categorieProduits = new CategorieProduitDAO().getAllCategorieProduit();
    }

    public void updateCategorieProduit() {
        this.categorieProduits = new CategorieProduitDAO().getAllCategorieProduit();
    }
    
    public void updateCurrentUserProduct() {
        this.currentUserProducts = new ProduitDAO().getAllProductsForGivenUser(this.currentUser.getMail());
    }

    /* getters / setters */

    public Utilisateur getCurrentUser() {
        return currentUser;
    }

    public void setCurrentUser(Utilisateur currentUser) {
        this.currentUser = currentUser;
    }

    public List<CategorieProduit> getCategorieProduits() {
        return categorieProduits;
    }

    public void setCategorieProduits(List<CategorieProduit> categorieProduits) {

        this.updateCurrentUserProduct();
        this.categorieProduits = categorieProduits;
    }

    public List<Produit> getCurrentUserProducts() {
        this.updateCurrentUserProduct();

        return currentUserProducts;
    }

    public void setCurrentUserProducts(List<Produit> currentUserProducts) {
        this.currentUserProducts = currentUserProducts;
    }
}
