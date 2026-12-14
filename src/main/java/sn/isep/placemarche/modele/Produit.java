package sn.isep.placemarche.modele;

import java.math.BigDecimal;

public class Produit {

    private int id;
    private String nom;
    private String description;
    private BigDecimal prix;
    private String categorie;

    public Produit(int id, String nom, String description,
                   BigDecimal prix, String categorie) {

        this.id = id;
        this.nom = nom;
        this.description = description;
        this.prix = prix;
        this.categorie = categorie;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getPrix() {
        return prix;
    }

    public String getCategorie() {
        return categorie;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPrix(BigDecimal prix) {
        this.prix = prix;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }
}