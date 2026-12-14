package sn.isep.placemarche.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import sn.isep.placemarche.util.Connexion;

public class LivraisonDAO {

    // Afficher toutes les livraisons
    public void afficherToutesLesLivraisons() {

        String sql = """
            SELECT l.id, l.sous_commande_id, sc.commande_id,
                   sc.vendeur_id, l.adresse_livraison,
                   l.transporteur, l.numero_suivi,
                   l.statut, l.date_expedition
            FROM livraison l
            INNER JOIN sous_commande sc
                ON l.sous_commande_id = sc.id
            ORDER BY l.id DESC
            """;

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement ps = connexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n===== TOUTES LES LIVRAISONS =====");

            boolean trouve = false;

            while (rs.next()) {
                trouve = true;

                System.out.println("--------------------------------");
                System.out.println("ID livraison : " + rs.getInt("id"));
                System.out.println("Sous-commande : " + rs.getInt("sous_commande_id"));
                System.out.println("Commande : " + rs.getInt("commande_id"));
                System.out.println("Vendeur : " + rs.getInt("vendeur_id"));
                System.out.println("Adresse : " + rs.getString("adresse_livraison"));
                System.out.println("Transporteur : " + rs.getString("transporteur"));
                System.out.println("Numéro de suivi : " + rs.getString("numero_suivi"));
                System.out.println("Statut : " + rs.getString("statut"));
                System.out.println("Date d'expédition : " + rs.getString("date_expedition"));
            }

            if (!trouve) {
                System.out.println("Aucune livraison enregistree.");
            }

        } catch (SQLException e) {
            System.out.println("Erreur lors de l'affichage des livraisons : " + e.getMessage());
        }
    }

    // Consulter les détails d'une livraison
    public void afficherDetailsLivraison(int livraisonId) {

        String sql = """
            SELECT l.id, l.sous_commande_id, sc.commande_id,
                   sc.vendeur_id, l.adresse_livraison,
                   l.transporteur, l.numero_suivi,
                   l.statut, l.date_expedition
            FROM livraison l
            INNER JOIN sous_commande sc
                ON l.sous_commande_id = sc.id
            WHERE l.id = ?
            """;

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement ps = connexion.prepareStatement(sql)) {

            ps.setInt(1, livraisonId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    System.out.println("\n===== DETAILS DE LA LIVRAISON =====");
                    System.out.println("ID : " + rs.getInt("id"));
                    System.out.println("Sous-commande : " + rs.getInt("sous_commande_id"));
                    System.out.println("Commande : " + rs.getInt("commande_id"));
                    System.out.println("Vendeur : " + rs.getInt("vendeur_id"));
                    System.out.println("Adresse : " + rs.getString("adresse_livraison"));
                    System.out.println("Transporteur : " + rs.getString("transporteur"));
                    System.out.println("Numéro de suivi : " + rs.getString("numero_suivi"));
                    System.out.println("Statut : " + rs.getString("statut"));
                    System.out.println("Date d'expédition : " + rs.getString("date_expedition"));
                } else {
                    System.out.println("Aucune livraison trouvee avec cet ID.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    // Modifier le statut d'une livraison
    public void modifierStatutLivraison(int livraisonId, String nouveauStatut) {

        String sql = """
            UPDATE livraison
            SET statut = ?,
                date_expedition = CASE
                    WHEN ? = 'expediee' AND date_expedition IS NULL
                    THEN NOW()
                    ELSE date_expedition
                END
            WHERE id = ?
            """;

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement ps = connexion.prepareStatement(sql)) {

            ps.setString(1, nouveauStatut);
            ps.setString(2, nouveauStatut);
            ps.setInt(3, livraisonId);

            int lignes = ps.executeUpdate();

            if (lignes > 0) {
                System.out.println("Statut de la livraison modifie avec succes.");
            } else {
                System.out.println("Livraison introuvable.");
            }

        } catch (SQLException e) {
            System.out.println("Erreur lors de la modification : " + e.getMessage());
        }
    }

    // Modifier le transporteur et le numéro de suivi
    public void modifierInformationsTransport(
            int livraisonId, String transporteur, String numeroSuivi) {

        String sql = """
            UPDATE livraison
            SET transporteur = ?, numero_suivi = ?
            WHERE id = ?
            """;

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement ps = connexion.prepareStatement(sql)) {

            ps.setString(1, transporteur);
            ps.setString(2, numeroSuivi);
            ps.setInt(3, livraisonId);

            int lignes = ps.executeUpdate();

            if (lignes > 0) {
                System.out.println("Informations du transport modifiees avec succes.");
            } else {
                System.out.println("Livraison introuvable.");
            }

        } catch (SQLException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}