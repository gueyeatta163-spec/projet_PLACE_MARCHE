package sn.isep.placemarche.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import sn.isep.placemarche.util.Connexion;

public class PanierDAO {

    // Recuperer le panier d'un client ou le creer
    public int obtenirOuCreerPanier(int clientId) {

        String recherche = "SELECT id FROM panier WHERE client_id = ?";

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement ps = connexion.prepareStatement(recherche)) {

            ps.setInt(1, clientId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id");
                }
            }

            String insertion = "INSERT INTO panier (client_id) VALUES (?)";

            try (PreparedStatement psInsert =
                     connexion.prepareStatement(insertion,
                         PreparedStatement.RETURN_GENERATED_KEYS)) {

                psInsert.setInt(1, clientId);
                psInsert.executeUpdate();

                try (ResultSet rs = psInsert.getGeneratedKeys()) {
                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Erreur panier : " + e.getMessage());
        }

        return -1;
    }

    // Ajouter une offre au panier
    public boolean ajouterLigne(int panierId, int offreId, int quantite) {

        if (quantite <= 0) {
            System.out.println("La quantite doit etre positive.");
            return false;
        }

        String stockSQL =
            "SELECT stock, prix FROM offre WHERE id = ? AND active = 1";

        String ligneSQL =
            "SELECT quantite FROM ligne_panier WHERE panier_id = ? AND offre_id = ?";

        String ajoutSQL =
            "INSERT INTO ligne_panier (panier_id, offre_id, quantite, prix_unitaire) "
            + "VALUES (?, ?, ?, ?)";

        String modificationSQL =
            "UPDATE ligne_panier SET quantite = ? "
            + "WHERE panier_id = ? AND offre_id = ?";

        try (Connection connexion = Connexion.obtenirConnexion()) {

            connexion.setAutoCommit(false);

            try {
                int stock;
                java.math.BigDecimal prix;

                try (PreparedStatement ps =
                         connexion.prepareStatement(stockSQL)) {

                    ps.setInt(1, offreId);

                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            System.out.println("Offre introuvable ou inactive.");
                            connexion.rollback();
                            return false;
                        }

                        stock = rs.getInt("stock");
                        prix = rs.getBigDecimal("prix");
                    }
                }

                int ancienneQuantite = 0;

                try (PreparedStatement ps =
                         connexion.prepareStatement(ligneSQL)) {

                    ps.setInt(1, panierId);
                    ps.setInt(2, offreId);

                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) {
                            ancienneQuantite = rs.getInt("quantite");
                        }
                    }
                }

                int nouvelleQuantite = ancienneQuantite + quantite;

                if (nouvelleQuantite > stock) {
                    System.out.println("Stock insuffisant.");
                    connexion.rollback();
                    return false;
                }

                if (ancienneQuantite > 0) {

                    try (PreparedStatement ps =
                             connexion.prepareStatement(modificationSQL)) {

                        ps.setInt(1, nouvelleQuantite);
                        ps.setInt(2, panierId);
                        ps.setInt(3, offreId);
                        ps.executeUpdate();
                    }

                } else {

                    try (PreparedStatement ps =
                             connexion.prepareStatement(ajoutSQL)) {

                        ps.setInt(1, panierId);
                        ps.setInt(2, offreId);
                        ps.setInt(3, quantite);
                        ps.setBigDecimal(4, prix);
                        ps.executeUpdate();
                    }
                }

                connexion.commit();
                System.out.println("Article ajoute au panier avec succes !");
                return true;

            } catch (SQLException e) {
                connexion.rollback();
                throw e;

            } finally {
                connexion.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println("Erreur d'ajout au panier : " + e.getMessage());
            return false;
        }
    }

    // Afficher le contenu du panier
    public void afficherPanier(int panierId) {

        String sql =
            "SELECT p.nom AS produit, " +
            "u.nom AS vendeur, v.nom_boutique, " +
            "lp.quantite, lp.prix_unitaire " +
            "FROM ligne_panier lp " +
            "INNER JOIN offre o ON lp.offre_id = o.id " +
            "INNER JOIN produit p ON o.produit_id = p.id " +
            "INNER JOIN vendeur v ON o.vendeur_id = v.id " +
            "INNER JOIN utilisateur u ON v.id = u.id " +
            "WHERE lp.panier_id = ?";

        java.math.BigDecimal total = java.math.BigDecimal.ZERO;

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement ps = connexion.prepareStatement(sql)) {

            ps.setInt(1, panierId);

            try (ResultSet rs = ps.executeQuery()) {

                System.out.println("\n===== MON PANIER =====");

                boolean panierVide = true;

                while (rs.next()) {

                    panierVide = false;

                    String produit = rs.getString("produit");
                    String boutique = rs.getString("nom_boutique");
                    int quantite = rs.getInt("quantite");

                    java.math.BigDecimal prix =
                        rs.getBigDecimal("prix_unitaire");

                    java.math.BigDecimal sousTotal =
                        prix.multiply(java.math.BigDecimal.valueOf(quantite));

                    total = total.add(sousTotal);

                    System.out.println("-------------------------");
                    System.out.println("Produit : " + produit);
                    System.out.println("Boutique : " + boutique);
                    System.out.println("Prix unitaire : " + prix + " FCFA");
                    System.out.println("Quantite : " + quantite);
                    System.out.println("Sous-total : " + sousTotal + " FCFA");
                }

                if (panierVide) {
                    System.out.println("Votre panier est vide.");
                } else {
                    System.out.println("-------------------------");
                    System.out.println("TOTAL : " + total + " FCFA");
                }
            }

        } catch (SQLException e) {
            System.out.println("Erreur affichage panier : " + e.getMessage());
        }
    }


    // Modifier la quantite d'un article du panier
    public boolean modifierQuantite(int panierId, int offreId, int nouvelleQuantite) {

        if (nouvelleQuantite <= 0) {
            System.out.println("La quantite doit etre positive.");
            return false;
        }

        String stockSQL =
            "SELECT stock FROM offre WHERE id = ? AND active = 1 FOR UPDATE";

        String modificationSQL =
            "UPDATE ligne_panier SET quantite = ? " +
            "WHERE panier_id = ? AND offre_id = ?";

        try (Connection connexion = Connexion.obtenirConnexion()) {

            connexion.setAutoCommit(false);

            try {
                int stock;

                try (PreparedStatement ps = connexion.prepareStatement(stockSQL)) {
                    ps.setInt(1, offreId);

                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            System.out.println("Offre introuvable ou inactive.");
                            connexion.rollback();
                            return false;
                        }

                        stock = rs.getInt("stock");
                    }
                }

                if (nouvelleQuantite > stock) {
                    System.out.println("Stock insuffisant. Stock disponible : " + stock);
                    connexion.rollback();
                    return false;
                }

                try (PreparedStatement ps =
                         connexion.prepareStatement(modificationSQL)) {

                    ps.setInt(1, nouvelleQuantite);
                    ps.setInt(2, panierId);
                    ps.setInt(3, offreId);

                    int lignesModifiees = ps.executeUpdate();

                    if (lignesModifiees == 0) {
                        System.out.println("Article introuvable dans le panier.");
                        connexion.rollback();
                        return false;
                    }
                }

                connexion.commit();
                System.out.println("Quantite modifiee avec succes !");
                return true;

            } catch (SQLException e) {
                connexion.rollback();
                throw e;

            } finally {
                connexion.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println("Erreur de modification : " + e.getMessage());
            return false;
        }
    }
}
