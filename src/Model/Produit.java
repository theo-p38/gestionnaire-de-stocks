/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author patract
 */
public class Produit {
    private int idProduit;
    private String nomProduit;
    private double prixRevient;
    private int stock;
    private String proprietaire;
    private String categorie;
    
    public Produit(String nom, double prixRevient, int stock) {
        this.nomProduit = nom;
       this.prixRevient = prixRevient;
       this.stock = stock;
    }

    public Produit(int idProduit, String nomProduit, double prixRevient, int stock, String proprietaire, String categorie) {
        this.idProduit = idProduit;
        this.nomProduit = nomProduit;
        this.prixRevient = prixRevient;
        this.stock = stock;
        this.proprietaire = proprietaire;
        this.categorie = categorie;
    }

    public Produit(String nomProduit, double prixRevient, String proprietaire, String categorie, int stock) {
        this.nomProduit = nomProduit;
        this.prixRevient = prixRevient;
        this.proprietaire = proprietaire;
        this.categorie = categorie;
        this.stock = stock;
    }

    public double getPrixRevient() {
        return prixRevient;
    }

    public void setPrixRevient(double prixRevient) {
        this.prixRevient = prixRevient;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }


    public void setIdProduit(Integer id) {
        this.idProduit = id;
    }

    public int getIdProduit() {
        return idProduit;
    }

    public void setIdProduit(int idProduit) {
        this.idProduit = idProduit;
    }

    public String getNomProduit() {
        return nomProduit;
    }

    public void setNomProduit(String nomProduit) {
        this.nomProduit = nomProduit;
    }

    public String getProprietaire() {
        return proprietaire;
    }

    public void setProprietaire(String proprietaire) {
        this.proprietaire = proprietaire;
    }

    public String getCategorie() {
        return categorie;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    @Override
    public String toString() {
        return "Produit{" +
                "idProduit=" + idProduit +
                ", nomProduit='" + nomProduit + '\'' +
                ", prixRevient=" + prixRevient +
                ", stock=" + stock +
                ", proprietaire='" + proprietaire + '\'' +
                ", categorie='" + categorie + '\'' +
                '}';
    }
}