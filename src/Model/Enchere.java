/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.time.LocalTime;

/**
 *
 * @author patract
 */
public class Enchere {
    private static int nbInstances = 0;
    private int id;
    private double prixAchat;
    private LocalTime date;
    private int quantite;
    private Produit produit = null;
    private Utilisateur utilisateur;
    
    public Enchere(double prixAchat, LocalTime date, int quantite, Produit produit, Utilisateur utilisateur) {
       this.id = ++nbInstances;
       this.quantite = quantite;
       this.produit = produit;
    }

    public static int getNbInstances() {
        return nbInstances;
    }

    public static void setNbInstances(int nbInstances) {
        Enchere.nbInstances = nbInstances;
    }

    public int getId() {
        return id;
    }

    public double getPrixAchat() {
        return prixAchat;
    }

    public void setPrixAchat(double prixAchat) {
        this.prixAchat = prixAchat;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public Utilisateur getUtilisateur() {
        return utilisateur;
    }

    
    
}
