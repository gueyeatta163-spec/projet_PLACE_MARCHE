package sn.isep.placemarche.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;

import sn.isep.placemarche.modele.Produit;
import sn.isep.placemarche.util.Connexion;

public class ProduitDAO {

    // AJOUTER UN PRODUIT
    public boolean ajouterProduit(String nom, String description, int categorieId) {
        String sql = "INSERT INTO produit (nom, description, categorie_id) VALUES (?, ?, ?)";

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setString(1, nom);
            statement.setString(2, description);
            statement.setInt(3, categorieId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erreur lors de l'ajout : " + e.getMessage());
            return false;
        }
    }

    // AFFICHER TOUS LES PRODUITS
    public List<Produit> listerTous() {
        List<Produit> produits = new ArrayList<>();

        String sql = """
            SELECT p.id, p.nom, p.description, c.nom AS categorie
            FROM produit p
            LEFT JOIN categorie c ON p.categorie_id = c.id
            ORDER BY p.id
        """;

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement statement = connexion.prepareStatement(sql);
             ResultSet resultat = statement.executeQuery()) {

            while (resultat.next()) {
                produits.add(new Produit(
                    resultat.getInt("id"),
                    resultat.getString("nom"),
                    resultat.getString("description"),
                    BigDecimal.ZERO,
                    resultat.getString("categorie")
                ));
            }

        } catch (SQLException e) {
            System.out.println("Erreur d'affichage : " + e.getMessage());
        }

        return produits;
    }

    // RECHERCHER UN PRODUIT PAR ID
    public Produit rechercherParId(int id) {
        String sql = """
            SELECT p.id, p.nom, p.description, c.nom AS categorie
            FROM produit p
            LEFT JOIN categorie c ON p.categorie_id = c.id
            WHERE p.id = ?
        """;

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet resultat = statement.executeQuery()) {
                if (resultat.next()) {
                    return new Produit(
                        resultat.getInt("id"),
                        resultat.getString("nom"),
                        resultat.getString("description"),
                        BigDecimal.ZERO,
                        resultat.getString("categorie")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Erreur de recherche : " + e.getMessage());
        }

        return null;
    }

    // MODIFIER UN PRODUIT
    public boolean modifierProduit(int id, String nom, String description, int categorieId) {
        String sql = """
            UPDATE produit
            SET nom = ?, description = ?, categorie_id = ?
            WHERE id = ?
        """;

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setString(1, nom);
            statement.setString(2, description);
            statement.setInt(3, categorieId);
            statement.setInt(4, id);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erreur de modification : " + e.getMessage());
            return false;
        }
    }

    // SUPPRIMER UN PRODUIT
    public boolean supprimerProduit(int id) {
        String sql = "DELETE FROM produit WHERE id = ?";

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setInt(1, id);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erreur de suppression : " + e.getMessage());
            return false;
        }
    }
}