/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.LinkedHashSet;

public class Vente {
    private int idVente;
    private int salle;
    private int produit;
    private int duree;
    private String utilisateur;
    private int stockVendu;

    public Vente(int salle, int produit, int duree, String utilisateur, int stockVendu) {
        this.salle = salle;
        this.produit = produit;
        this.duree = duree;
        this.utilisateur = utilisateur;
        this.stockVendu = stockVendu;
    }

    public int getIdVente() {
        return idVente;
    }

    public void setIdVente(int idVente) {
        this.idVente = idVente;
    }

    public int getSalle() {
        return salle;
    }

    public void setSalle(int salle) {
        this.salle = salle;
    }

    public int getProduit() {
        return produit;
    }

    public void setProduit(int produit) {
        this.produit = produit;
    }

    public int getDuree() {
        return duree;
    }

    public void setDuree(int duree) {
        this.duree = duree;
    }

    public String getUtilisateur() {
        return utilisateur;
    }

    public void setUtilisateur(String utilisateur) {
        this.utilisateur = utilisateur;
    }

    public int getStockVendu() {
        return stockVendu;
    }

    public void setStockVendu(int stockVendu) {
        this.stockVendu = stockVendu;
    }
}
