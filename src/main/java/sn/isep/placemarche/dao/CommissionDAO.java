package sn.isep.placemarche.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import sn.isep.placemarche.util.Connexion;

public class CommissionDAO {

    // Afficher toutes les commissions
    public void afficherToutesLesCommissions() {

        String sql = """
            SELECT c.id, c.sous_commande_id, sc.vendeur_id,
                   c.taux, c.montant, c.date_calcul
            FROM commission c
            INNER JOIN sous_commande sc
                ON c.sous_commande_id = sc.id
            ORDER BY c.date_calcul DESC
            """;

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement ps = connexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n===== TOUTES LES COMMISSIONS =====");

            boolean trouve = false;

            while (rs.next()) {
                trouve = true;

                System.out.println("--------------------------------");
                System.out.println("ID : " + rs.getInt("id"));
                System.out.println("Sous-commande : " + rs.getInt("sous_commande_id"));
                System.out.println("ID vendeur : " + rs.getInt("vendeur_id"));
                System.out.println("Taux : " + rs.getBigDecimal("taux"));
                System.out.println("Montant : " + rs.getBigDecimal("montant") + " FCFA");
                System.out.println("Date : " + rs.getString("date_calcul"));
            }

            if (!trouve) {
                System.out.println("Aucune commission enregistree.");
            }

        } catch (SQLException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    // Afficher les commissions d'un vendeur
    public void afficherCommissionsVendeur(int vendeurId) {

        String sql = """
            SELECT c.id, c.sous_commande_id, sc.vendeur_id,
                   c.taux, c.montant, c.date_calcul
            FROM commission c
            INNER JOIN sous_commande sc
                ON c.sous_commande_id = sc.id
            WHERE sc.vendeur_id = ?
            ORDER BY c.date_calcul DESC
            """;

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement ps = connexion.prepareStatement(sql)) {

            ps.setInt(1, vendeurId);

            try (ResultSet rs = ps.executeQuery()) {

                System.out.println("\n===== COMMISSIONS DU VENDEUR =====");

                boolean trouve = false;

                while (rs.next()) {
                    trouve = true;

                    System.out.println("--------------------------------");
                    System.out.println("ID commission : " + rs.getInt("id"));
                    System.out.println("ID vendeur : " + rs.getInt("vendeur_id"));
                    System.out.println("Sous-commande : " + rs.getInt("sous_commande_id"));
                    System.out.println("Taux : " + rs.getBigDecimal("taux"));
                    System.out.println("Montant : " + rs.getBigDecimal("montant") + " FCFA");
                    System.out.println("Date : " + rs.getString("date_calcul"));
                }

                if (!trouve) {
                    System.out.println("Aucune commission trouvee pour ce vendeur.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    // Total de toutes les commissions
    public void afficherTotalCommissions() {

        String sql = """
            SELECT COALESCE(SUM(montant), 0) AS total
            FROM commission
            """;

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement ps = connexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                System.out.println("\n===== TOTAL DES COMMISSIONS =====");
                System.out.println("Montant total : "
                        + rs.getBigDecimal("total") + " FCFA");
            }

        } catch (SQLException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    // Total des commissions d'un vendeur
    public void afficherTotalCommissionsVendeur(int vendeurId) {

        String sql = """
            SELECT COALESCE(SUM(c.montant), 0) AS total
            FROM commission c
            INNER JOIN sous_commande sc
                ON c.sous_commande_id = sc.id
            WHERE sc.vendeur_id = ?
            """;

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement ps = connexion.prepareStatement(sql)) {

            ps.setInt(1, vendeurId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    System.out.println("\n===== TOTAL DU VENDEUR =====");
                    System.out.println("Vendeur ID : " + vendeurId);
                    System.out.println("Total : "
                            + rs.getBigDecimal("total") + " FCFA");
                }
            }

        } catch (SQLException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}