package sn.isep.placemarche.modele;

import java.math.BigDecimal;

public class Offre {

    private int id;
    private Produit produit;
    private Vendeur vendeur;
    private BigDecimal prix;
    private int stock;

    public Offre(int id, Produit produit, Vendeur vendeur,
                 BigDecimal prix, int stock) {

        this.id = id;
        this.produit = produit;
        this.vendeur = vendeur;
        this.prix = prix;
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    public Produit getProduit() {
        return produit;
    }

    public Vendeur getVendeur() {
        return vendeur;
    }

    public BigDecimal getPrix() {
        return prix;
    }

    public int getStock() {
        return stock;
    }

    public void setPrix(BigDecimal prix) {
        this.prix = prix;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}