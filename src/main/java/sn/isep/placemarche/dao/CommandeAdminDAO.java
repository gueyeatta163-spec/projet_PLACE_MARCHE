package sn.isep.placemarche.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import sn.isep.placemarche.util.Connexion;

public class CommandeAdminDAO {

    // Afficher toutes les commandes
    public void afficherToutesLesCommandes() {

        String sql = "SELECT id, client_id, date_commande, statut, montant_total " +
                     "FROM commande ORDER BY date_commande DESC";

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement ps = connexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n===== TOUTES LES COMMANDES =====");

            boolean trouve = false;

            while (rs.next()) {
                trouve = true;

                System.out.println("------------------------------");
                System.out.println("Commande : " + rs.getInt("id"));
                System.out.println("Client ID : " + rs.getInt("client_id"));
                System.out.println("Date : " + rs.getTimestamp("date_commande"));
                System.out.println("Statut : " + rs.getString("statut"));
                System.out.println("Montant : " +
                    rs.getBigDecimal("montant_total") + " FCFA");
            }

            if (!trouve) {
                System.out.println("Aucune commande trouvee.");
            }

        } catch (SQLException e) {
            System.out.println("Erreur affichage commandes : " + e.getMessage());
        }
    }

    // Afficher les details d'une commande
    public void afficherDetailsCommande(int commandeId) {

        String sql = "SELECT sc.id AS sous_commande_id, v.nom_boutique, " +
                     "sc.statut, lc.nom_produit, lc.quantite, " +
                     "lc.prix_unitaire, lc.sous_total " +
                     "FROM sous_commande sc " +
                     "LEFT JOIN vendeur v ON v.id = sc.vendeur_id " +
                     "LEFT JOIN ligne_commande lc ON lc.sous_commande_id = sc.id " +
                     "WHERE sc.commande_id = ? ORDER BY sc.id, lc.id";

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement ps = connexion.prepareStatement(sql)) {

            ps.setInt(1, commandeId);

            try (ResultSet rs = ps.executeQuery()) {

                System.out.println("\n===== DETAILS DE LA COMMANDE " +
                    commandeId + " =====");

                boolean trouve = false;
                int derniereSousCommande = -1;

                while (rs.next()) {
                    trouve = true;

                    int sousCommandeId = rs.getInt("sous_commande_id");

                    if (sousCommandeId != derniereSousCommande) {
                        System.out.println("\nSous-commande : " + sousCommandeId);
                        System.out.println("Boutique : " + rs.getString("nom_boutique"));
                        System.out.println("Statut : " + rs.getString("statut"));
                        derniereSousCommande = sousCommandeId;
                    }

                    String produit = rs.getString("nom_produit");

                    if (produit != null) {
                        System.out.println("Produit : " + produit);
                        System.out.println("Quantite : " + rs.getInt("quantite"));
                        System.out.println("Prix : " +
                            rs.getBigDecimal("prix_unitaire") + " FCFA");
                        System.out.println("Sous-total : " +
                            rs.getBigDecimal("sous_total") + " FCFA");
                    }
                }

                if (!trouve) {
                    System.out.println("Commande introuvable ou sans sous-commande.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Erreur details commande : " + e.getMessage());
        }
    }

    // Modifier le statut d'une commande
    public boolean modifierStatut(int commandeId, String statut) {

        String sqlCommande =
            "UPDATE commande SET statut = ? WHERE id = ?";

        String sqlSousCommande =
            "UPDATE sous_commande SET statut = ? WHERE commande_id = ?";

        try (Connection connexion = Connexion.obtenirConnexion()) {

            connexion.setAutoCommit(false);

            try {
                int resultat;

                try (PreparedStatement ps =
                         connexion.prepareStatement(sqlCommande)) {
                    ps.setString(1, statut);
                    ps.setInt(2, commandeId);
                    resultat = ps.executeUpdate();
                }

                if (resultat == 0) {
                    connexion.rollback();
                    System.out.println("Commande introuvable.");
                    return false;
                }

                try (PreparedStatement ps =
                         connexion.prepareStatement(sqlSousCommande)) {
                    ps.setString(1, statut);
                    ps.setInt(2, commandeId);
                    ps.executeUpdate();
                }

                connexion.commit();
                System.out.println("Statut de la commande modifie avec succes !");
                return true;

            } catch (SQLException e) {
                connexion.rollback();
                System.out.println("Erreur modification : " + e.getMessage());
                return false;

            } finally {
                connexion.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println("Erreur connexion : " + e.getMessage());
            return false;
        }
    }
}