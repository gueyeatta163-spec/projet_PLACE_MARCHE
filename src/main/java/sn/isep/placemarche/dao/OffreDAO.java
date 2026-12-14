package sn.isep.placemarche.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;

import sn.isep.placemarche.modele.Offre;
import sn.isep.placemarche.modele.Produit;
import sn.isep.placemarche.modele.Vendeur;
import sn.isep.placemarche.util.Connexion;

public class OffreDAO {

    public boolean ajouterOffre(int produitId, int vendeurId,
                                BigDecimal prix, int stock) {

        String sql = "INSERT INTO offre (produit_id, vendeur_id, prix, stock, active) "
                   + "VALUES (?, ?, ?, ?, 1)";

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setInt(1, produitId);
            statement.setInt(2, vendeurId);
            statement.setBigDecimal(3, prix);
            statement.setInt(4, stock);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erreur d'ajout de l'offre : " + e.getMessage());
            return false;
        }
    }

    public List<Offre> listerToutes() {

        List<Offre> offres = new ArrayList<>();

        String sql = "SELECT id, produit_id, vendeur_id, prix, stock "
                   + "FROM offre ORDER BY id";

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement statement = connexion.prepareStatement(sql);
             ResultSet resultat = statement.executeQuery()) {

            while (resultat.next()) {
                offres.add(new Offre(
                    resultat.getInt("id"),
                    null,
                    null,
                    resultat.getBigDecimal("prix"),
                    resultat.getInt("stock")
                ));
            }

        } catch (SQLException e) {
            System.out.println("Erreur d'affichage des offres : " + e.getMessage());
        }

        return offres;
    }

    public Offre rechercherParId(int id) {

        String sql = "SELECT id, prix, stock FROM offre WHERE id = ?";

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet resultat = statement.executeQuery()) {
                if (resultat.next()) {
                    return new Offre(
                        resultat.getInt("id"),
                        null,
                        null,
                        resultat.getBigDecimal("prix"),
                        resultat.getInt("stock")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Erreur de recherche : " + e.getMessage());
        }

        return null;
    }

    public boolean modifierOffre(int id, BigDecimal prix, int stock) {

        String sql = "UPDATE offre SET prix = ?, stock = ? WHERE id = ?";

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setBigDecimal(1, prix);
            statement.setInt(2, stock);
            statement.setInt(3, id);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erreur de modification : " + e.getMessage());
            return false;
        }
    }

    public boolean supprimerOffre(int id) {

        String sql = "DELETE FROM offre WHERE id = ?";

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setInt(1, id);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erreur de suppression : " + e.getMessage());
            return false;
        }
    }

    // LISTER LES OFFRES DISPONIBLES POUR LES CLIENTS
    public List<Offre> listerDisponibles() {

        List<Offre> offres = new ArrayList<>();

        String sql = """
            SELECT o.id AS offre_id, o.prix, o.stock,
                   p.id AS produit_id, p.nom AS produit_nom,
                   p.description, c.nom AS categorie,
                   v.id AS vendeur_id, v.nom_boutique,
                   v.adresse_boutique,
                   u.nom AS vendeur_nom, u.prenom AS vendeur_prenom,
                   u.email AS vendeur_email, v.approuve
            FROM offre o
            INNER JOIN produit p ON o.produit_id = p.id
            INNER JOIN vendeur v ON o.vendeur_id = v.id
            INNER JOIN utilisateur u ON v.id = u.id
            LEFT JOIN categorie c ON p.categorie_id = c.id
            WHERE o.active = 1 AND o.stock > 0
            ORDER BY o.id
        """;

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement statement = connexion.prepareStatement(sql);
             ResultSet resultat = statement.executeQuery()) {

            while (resultat.next()) {

                Produit produit = new Produit(
                    resultat.getInt("produit_id"),
                    resultat.getString("produit_nom"),
                    resultat.getString("description"),
                    BigDecimal.ZERO,
                    resultat.getString("categorie")
                );

                Vendeur vendeur = new Vendeur(
                    resultat.getInt("vendeur_id"),
                    resultat.getString("vendeur_nom"),
                    resultat.getString("vendeur_prenom"),
                    resultat.getString("vendeur_email"),
                    "",
                    resultat.getString("nom_boutique"),
                    resultat.getString("adresse_boutique")
                );

                vendeur.setApprouve(resultat.getBoolean("approuve"));

                Offre offre = new Offre(
                    resultat.getInt("offre_id"),
                    produit,
                    vendeur,
                    resultat.getBigDecimal("prix"),
                    resultat.getInt("stock")
                );

                offres.add(offre);
            }

        } catch (SQLException e) {
            System.out.println("Erreur de consultation des offres : " + e.getMessage());
        }

        return offres;
    }
}