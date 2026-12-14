package sn.isep.placemarche;

import sn.isep.placemarche.dao.ProduitDAO;
import sn.isep.placemarche.modele.Produit;

public class TestProduits {

    public static void main(String[] args) {

        ProduitDAO produitDAO = new ProduitDAO();

        System.out.println("===== LISTE DES PRODUITS =====");

        for (Produit produit : produitDAO.listerTous()) {

            System.out.println("ID : " + produit.getId());
            System.out.println("Nom : " + produit.getNom());
            System.out.println("Description : " + produit.getDescription());
            System.out.println("Catégorie : " + produit.getCategorie());
            System.out.println("-----------------------------");
        }
    }
}