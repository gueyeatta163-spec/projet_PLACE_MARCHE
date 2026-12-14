package sn.isep.placemarche.dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import sn.isep.placemarche.util.Connexion;

public class PaiementDAO {

    public boolean enregistrerPaiement(
            int commandeId,
            BigDecimal montant,
            String modePaiement,
            String reference) {

        if (montant == null || montant.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Le montant doit etre positif.");
            return false;
        }

        if (modePaiement == null || modePaiement.trim().isEmpty()) {
            System.out.println("Le mode de paiement est obligatoire.");
            return false;
        }

        String sql = """
            INSERT INTO paiement
            (commande_id, montant, mode_paiement, statut, reference)
            VALUES (?, ?, ?, 'en_attente', ?)
            """;

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement ps = connexion.prepareStatement(sql)) {

            ps.setInt(1, commandeId);
            ps.setBigDecimal(2, montant);
            ps.setString(3, modePaiement);
            ps.setString(4, reference);

            int resultat = ps.executeUpdate();

            if (resultat > 0) {
                System.out.println("Paiement enregistre avec succes.");
                return true;
            }

        } catch (SQLException e) {
            System.out.println("Erreur lors de l'enregistrement du paiement : "
                    + e.getMessage());
        }

        return false;
    }

    public void afficherPaiementsCommande(int commandeId) {

        String sql = """
            SELECT id, commande_id, montant, mode_paiement,
                   statut, reference, date_paiement
            FROM paiement
            WHERE commande_id = ?
            ORDER BY date_paiement DESC
            """;

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement ps = connexion.prepareStatement(sql)) {

            ps.setInt(1, commandeId);

            try (ResultSet rs = ps.executeQuery()) {

                System.out.println("\n===== PAIEMENTS DE LA COMMANDE =====");

                boolean trouve = false;

                while (rs.next()) {
                    trouve = true;

                    System.out.println("----------------------------");
                    System.out.println("ID : " + rs.getInt("id"));
                    System.out.println("Commande : "
                            + rs.getInt("commande_id"));
                    System.out.println("Montant : "
                            + rs.getBigDecimal("montant") + " FCFA");
                    System.out.println("Mode : "
                            + rs.getString("mode_paiement"));
                    System.out.println("Statut : "
                            + rs.getString("statut"));
                    System.out.println("Reference : "
                            + rs.getString("reference"));
                    System.out.println("Date : "
                            + rs.getTimestamp("date_paiement"));
                }

                if (!trouve) {
                    System.out.println("Aucun paiement trouve.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Erreur lors de la consultation : "
                    + e.getMessage());
        }
    }

    public boolean modifierStatutPaiement(
            int paiementId, String nouveauStatut) {

        if (nouveauStatut == null || nouveauStatut.trim().isEmpty()) {
            System.out.println("Le statut est obligatoire.");
            return false;
        }

        String sql = """
            UPDATE paiement
            SET statut = ?
            WHERE id = ?
            """;

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement ps = connexion.prepareStatement(sql)) {

            ps.setString(1, nouveauStatut);
            ps.setInt(2, paiementId);

            int resultat = ps.executeUpdate();

            if (resultat > 0) {
                System.out.println("Statut du paiement modifie.");
                return true;
            }

            System.out.println("Paiement introuvable.");

        } catch (SQLException e) {
            System.out.println("Erreur lors de la modification : "
                    + e.getMessage());
        }

        return false;
    }

    // Afficher tous les paiements
    public void afficherTousLesPaiements() {

        String sql = """
            SELECT id, commande_id, montant, mode_paiement,
                   statut, reference, date_paiement
            FROM paiement
            ORDER BY date_paiement DESC
            """;

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement ps = connexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n===== TOUS LES PAIEMENTS =====");

            boolean trouve = false;

            while (rs.next()) {
                trouve = true;

                System.out.println("----------------------------");
                System.out.println("ID paiement : " + rs.getInt("id"));
                System.out.println("Commande : " + rs.getInt("commande_id"));
                System.out.println("Montant : " +
                    rs.getBigDecimal("montant") + " FCFA");
                System.out.println("Mode : " + rs.getString("mode_paiement"));
                System.out.println("Statut : " + rs.getString("statut"));
                System.out.println("Reference : " + rs.getString("reference"));
                System.out.println("Date : " + rs.getTimestamp("date_paiement"));
            }

            if (!trouve) {
                System.out.println("Aucun paiement enregistre.");
            }

        } catch (SQLException e) {
            System.out.println("Erreur affichage paiements : " + e.getMessage());
        }
    }

    // Consulter un paiement par son identifiant
    public void afficherDetailsPaiement(int paiementId) {

        String sql = """
            SELECT id, commande_id, montant, mode_paiement,
                   statut, reference, date_paiement
            FROM paiement
            WHERE id = ?
            """;

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement ps = connexion.prepareStatement(sql)) {

            ps.setInt(1, paiementId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    System.out.println("\n===== DETAILS DU PAIEMENT =====");
                    System.out.println("ID : " + rs.getInt("id"));
                    System.out.println("Commande : " + rs.getInt("commande_id"));
                    System.out.println("Montant : " +
                        rs.getBigDecimal("montant") + " FCFA");
                    System.out.println("Mode : " + rs.getString("mode_paiement"));
                    System.out.println("Statut : " + rs.getString("statut"));
                    System.out.println("Reference : " + rs.getString("reference"));
                    System.out.println("Date : " + rs.getTimestamp("date_paiement"));
                } else {
                    System.out.println("Paiement introuvable.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Erreur details paiement : " + e.getMessage());
        }
    }
}