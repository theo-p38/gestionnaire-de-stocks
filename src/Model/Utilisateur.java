/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.LinkedHashSet;

public class Utilisateur {
    private String mail;
    private String nom;
    private String prenom;
    private String motDePasse;
    private String adressePostale;
    LinkedHashSet<Enchere> encheres = null;

    public Utilisateur(String mail, String motDePasse, String nom, String prenom, String adressePostale) {
        this.mail = mail;
        this.nom = nom;
        this.prenom = prenom;
        this.adressePostale = adressePostale;
        this.motDePasse =  motDePasse;
        LinkedHashSet<Enchere> encheres = new LinkedHashSet<Enchere>();
    }

    public Utilisateur() {

    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getAdressePostale() {
        return adressePostale;
    }

    public void setAdressePostale(String adressePostale) {
        this.adressePostale = adressePostale;
    }

    public LinkedHashSet<Enchere> getEncheres() {
        return encheres;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }

    @Override
    public String toString() {
        return "Utilisateur{" +
                "mail='" + mail + '\'' +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", adressePostale='" + adressePostale + '\'' +
                '}';
    }
}
