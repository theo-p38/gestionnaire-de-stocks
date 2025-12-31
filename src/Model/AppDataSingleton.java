package Model;

import Model.DAO.CategorieProduitDAO;
import Model.DAO.ProduitDAO;
import Model.DAO.SalleDeVenteDAO;

import java.util.ArrayList;
import java.util.List;

public class AppDataSingleton {
    private Utilisateur currentUser = null;
    private SalleDeVente currentRoom = null;
    private List<CategorieProduit> categorieProduits = new ArrayList<CategorieProduit>();
    private List<Produit> currentUserProducts = new ArrayList<Produit>();
    private List<SalleDeVente> saleRooms = new ArrayList<SalleDeVente>();
    private static AppDataSingleton instance;

    public static synchronized AppDataSingleton getInstance() {
        if (instance == null) {
            instance = new AppDataSingleton();
        }

        return instance;
    }

    private AppDataSingleton() {
        this.categorieProduits = new ArrayList<CategorieProduit>();
        this.currentUserProducts = new ArrayList<Produit>();
        this.saleRooms = new ArrayList<SalleDeVente>();
    }

    public List<SalleDeVente> getSaleRooms() {
        return saleRooms;
    }

    public void setSaleRooms(List<SalleDeVente> saleRooms) {
        this.saleRooms = saleRooms;
    }

    public void updateCategorieProduit() {
        this.categorieProduits = new CategorieProduitDAO().getAllCategorieProduit();
    }

    public void updateCurrentUserProducts() {
        this.currentUserProducts = new ProduitDAO().getAllProductsForGivenUser(this.currentUser.getMail());
    }

    public void updateSaleRooms() {
        this.saleRooms = new SalleDeVenteDAO().getAllSaleRooms();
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

        this.updateCurrentUserProducts();
        this.categorieProduits = categorieProduits;
    }

    public List<Produit> getCurrentUserProducts() {
        this.updateCurrentUserProducts();

        return currentUserProducts;
    }

    public void setCurrentUserProducts(List<Produit> currentUserProducts) {
        this.currentUserProducts = currentUserProducts;
    }

    public void updateModel() {
        this.updateCategorieProduit();
        this.updateCurrentUserProducts();
    }

    public SalleDeVente getCurrentRoom() {
        return currentRoom;
    }

    public void setCurrentRoom(SalleDeVente currentRoom) {
        this.currentRoom = currentRoom;
    }

    public static void setInstance(AppDataSingleton instance) {
        AppDataSingleton.instance = instance;
    }
}
