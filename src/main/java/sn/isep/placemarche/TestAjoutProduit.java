package sn.isep.placemarche;

import sn.isep.placemarche.dao.ProduitDAO;

public class TestAjoutProduit {

    public static void main(String[] args) {

        ProduitDAO produitDAO = new ProduitDAO();

        boolean resultat = produitDAO.ajouterProduit(
            "Ordinateur HP",
            "Ordinateur portable HP",
            1
        );

        if (resultat) {
            System.out.println("Produit ajouté avec succès !");
        } else {
            System.out.println("Échec de l'ajout du produit.");
        }
    }
}