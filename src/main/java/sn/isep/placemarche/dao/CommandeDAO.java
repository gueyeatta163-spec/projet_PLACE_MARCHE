package sn.isep.placemarche.dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import sn.isep.placemarche.util.Connexion;

public class CommandeDAO {

    private static class ArticleCommande {
        int offreId;
        int vendeurId;
        String nomProduit;
        int quantite;
        int stock;
        boolean active;
        BigDecimal prixUnitaire;

        ArticleCommande(int offreId, int vendeurId, String nomProduit,
                        int quantite, int stock, boolean active,
                        BigDecimal prixUnitaire) {
            this.offreId = offreId;
            this.vendeurId = vendeurId;
            this.nomProduit = nomProduit;
            this.quantite = quantite;
            this.stock = stock;
            this.active = active;
            this.prixUnitaire = prixUnitaire;
        }

        BigDecimal getSousTotal() {
            return prixUnitaire.multiply(BigDecimal.valueOf(quantite));
        }
    }

    public boolean validerCommande(int clientId, int panierId) {

        String verifierPanier =
            "SELECT id FROM panier WHERE id = ? AND client_id = ? FOR UPDATE";

        String articlesSQL =
            "SELECT lp.offre_id, lp.quantite, lp.prix_unitaire, " +
            "o.vendeur_id, o.stock, o.active, p.nom AS nom_produit " +
            "FROM ligne_panier lp " +
            "INNER JOIN offre o ON lp.offre_id = o.id " +
            "INNER JOIN produit p ON o.produit_id = p.id " +
            "WHERE lp.panier_id = ? " +
            "ORDER BY o.vendeur_id, o.id FOR UPDATE";

        String commandeSQL =
            "INSERT INTO commande (client_id, statut, montant_total) " +
            "VALUES (?, 'en_attente', ?)";

        String sousCommandeSQL =
            "INSERT INTO sous_commande " +
            "(commande_id, vendeur_id, statut, montant_total) " +
            "VALUES (?, ?, 'en_attente', ?)";

        String ligneCommandeSQL =
            "INSERT INTO ligne_commande " +
            "(sous_commande_id, offre_id, nom_produit, quantite, " +
            "prix_unitaire, sous_total) VALUES (?, ?, ?, ?, ?, ?)";

        String stockSQL =
            "UPDATE offre SET stock = stock - ? " +
            "WHERE id = ? AND stock >= ? AND active = 1";

        String viderPanierSQL =
            "DELETE FROM ligne_panier WHERE panier_id = ?";

        String totalCommandeSQL =
            "UPDATE commande SET montant_total = ? WHERE id = ?";

        try (Connection connexion = Connexion.obtenirConnexion()) {

            connexion.setAutoCommit(false);

            try {
                // 1. Verifier que le panier appartient au client
                try (PreparedStatement ps =
                         connexion.prepareStatement(verifierPanier)) {

                    ps.setInt(1, panierId);
                    ps.setInt(2, clientId);

                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            throw new SQLException(
                                "Panier introuvable pour ce client."
                            );
                        }
                    }
                }

                // 2. Recuperer les articles du panier
                List<ArticleCommande> articles = new ArrayList<>();

                try (PreparedStatement ps =
                         connexion.prepareStatement(articlesSQL)) {

                    ps.setInt(1, panierId);

                    try (ResultSet rs = ps.executeQuery()) {
                        while (rs.next()) {
                            articles.add(new ArticleCommande(
                                rs.getInt("offre_id"),
                                rs.getInt("vendeur_id"),
                                rs.getString("nom_produit"),
                                rs.getInt("quantite"),
                                rs.getInt("stock"),
                                rs.getBoolean("active"),
                                rs.getBigDecimal("prix_unitaire")
                            ));
                        }
                    }
                }

                if (articles.isEmpty()) {
                    throw new SQLException("Votre panier est vide.");
                }

                // 3. Verifier les quantites et les stocks
                BigDecimal montantTotal = BigDecimal.ZERO;

                Map<Integer, List<ArticleCommande>> groupes =
                    new LinkedHashMap<>();

                for (ArticleCommande article : articles) {

                    if (!article.active) {
                        throw new SQLException(
                            "Une offre de votre panier est inactive."
                        );
                    }

                    if (article.quantite <= 0) {
                        throw new SQLException(
                            "Une quantite est invalide."
                        );
                    }

                    if (article.quantite > article.stock) {
                        throw new SQLException(
                            "Stock insuffisant pour : " +
                            article.nomProduit
                        );
                    }

                    montantTotal = montantTotal.add(
                        article.getSousTotal()
                    );

                    groupes.computeIfAbsent(
                        article.vendeurId,
                        k -> new ArrayList<>()
                    ).add(article);
                }

                // 4. Creer la commande principale
                int commandeId;

                try (PreparedStatement ps =
                         connexion.prepareStatement(
                             commandeSQL,
                             Statement.RETURN_GENERATED_KEYS
                         )) {

                    ps.setInt(1, clientId);
                    ps.setBigDecimal(2, montantTotal);
                    ps.executeUpdate();

                    try (ResultSet rs = ps.getGeneratedKeys()) {
                        if (!rs.next()) {
                            throw new SQLException(
                                "Impossible de creer la commande."
                            );
                        }
                        commandeId = rs.getInt(1);
                    }
                }

                // 5. Creer une sous-commande par vendeur
                for (Map.Entry<Integer, List<ArticleCommande>> groupe
                        : groupes.entrySet()) {

                    int vendeurId = groupe.getKey();
                    List<ArticleCommande> articlesVendeur =
                        groupe.getValue();

                    BigDecimal totalVendeur = BigDecimal.ZERO;

                    for (ArticleCommande article : articlesVendeur) {
                        totalVendeur = totalVendeur.add(
                            article.getSousTotal()
                        );
                    }

                    int sousCommandeId;

                    try (PreparedStatement ps =
                             connexion.prepareStatement(
                                 sousCommandeSQL,
                                 Statement.RETURN_GENERATED_KEYS
                             )) {

                        ps.setInt(1, commandeId);
                        ps.setInt(2, vendeurId);
                        ps.setBigDecimal(3, totalVendeur);
                        ps.executeUpdate();

                        try (ResultSet rs = ps.getGeneratedKeys()) {
                            if (!rs.next()) {
                                throw new SQLException(
                                    "Impossible de creer une sous-commande."
                                );
                            }
                            sousCommandeId = rs.getInt(1);
                        }
                    }

                    // 6. Enregistrer les lignes et diminuer le stock
                    for (ArticleCommande article : articlesVendeur) {

                        try (PreparedStatement ps =
                                 connexion.prepareStatement(ligneCommandeSQL)) {

                            ps.setInt(1, sousCommandeId);
                            ps.setInt(2, article.offreId);
                            ps.setString(3, article.nomProduit);
                            ps.setInt(4, article.quantite);
                            ps.setBigDecimal(5, article.prixUnitaire);
                            ps.setBigDecimal(6, article.getSousTotal());
                            ps.executeUpdate();
                        }

                        try (PreparedStatement ps =
                                 connexion.prepareStatement(stockSQL)) {

                            ps.setInt(1, article.quantite);
                            ps.setInt(2, article.offreId);
                            ps.setInt(3, article.quantite);

                            if (ps.executeUpdate() != 1) {
                                throw new SQLException(
                                    "Impossible de mettre a jour le stock."
                                );
                            }
                        }
                    }
                }

                // 7. Mettre a jour le montant de la commande
                try (PreparedStatement ps =
                         connexion.prepareStatement(totalCommandeSQL)) {

                    ps.setBigDecimal(1, montantTotal);
                    ps.setInt(2, commandeId);
                    ps.executeUpdate();
                }

                // 8. Vider le panier apres enregistrement
                try (PreparedStatement ps =
                         connexion.prepareStatement(viderPanierSQL)) {

                    ps.setInt(1, panierId);
                    ps.executeUpdate();
                }

                // 9. Valider toutes les operations
                connexion.commit();

                System.out.println("\n================================");
                System.out.println("COMMANDE VALIDEE AVEC SUCCES !");
                System.out.println("Numero de commande : " + commandeId);
                System.out.println("Montant total : " +
                    montantTotal + " FCFA");
                System.out.println("================================");

                return true;

            } catch (SQLException e) {
                connexion.rollback();
                System.out.println(
                    "Commande annulee : " + e.getMessage()
                );
                return false;

            } finally {
                connexion.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println(
                "Erreur de validation : " + e.getMessage()
            );
            return false;
        }
    }

    // Afficher l'historique des commandes d'un client
    public void afficherCommandesClient(int clientId) {

        String sql = "SELECT id, date_commande, statut, montant_total " +
                     "FROM commande WHERE client_id = ? " +
                     "ORDER BY date_commande DESC";

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement ps = connexion.prepareStatement(sql)) {

            ps.setInt(1, clientId);

            try (ResultSet rs = ps.executeQuery()) {

                System.out.println("\n===== HISTORIQUE DE MES COMMANDES =====");

                boolean trouve = false;

                while (rs.next()) {
                    trouve = true;

                    System.out.println("------------------------------");
                    System.out.println("Numero : " + rs.getInt("id"));
                    System.out.println("Date : " + rs.getTimestamp("date_commande"));
                    System.out.println("Statut : " + rs.getString("statut"));
                    System.out.println("Montant : " +
                        rs.getBigDecimal("montant_total") + " FCFA");
                }

                if (!trouve) {
                    System.out.println("Aucune commande trouvee.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Erreur historique : " + e.getMessage());
        }
    }



    // Afficher les details d'une commande
    public void afficherDetailsCommande(int commandeId, int clientId) {

        String sql = "SELECT sc.id AS sous_commande_id, " +
                     "v.nom_boutique, sc.statut, " +
                     "lc.nom_produit, lc.quantite, " +
                     "lc.prix_unitaire, lc.sous_total " +
                     "FROM commande c " +
                     "JOIN sous_commande sc ON sc.commande_id = c.id " +
                     "LEFT JOIN vendeur v ON v.id = sc.vendeur_id " +
                     "LEFT JOIN ligne_commande lc ON lc.sous_commande_id = sc.id " +
                     "WHERE c.id = ? AND c.client_id = ? " +
                     "ORDER BY sc.id, lc.id";

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement ps = connexion.prepareStatement(sql)) {

            ps.setInt(1, commandeId);
            ps.setInt(2, clientId);

            try (ResultSet rs = ps.executeQuery()) {

                boolean trouve = false;
                int derniereSousCommande = -1;

                System.out.println("\n===== DETAILS DE LA COMMANDE =====");

                while (rs.next()) {

                    trouve = true;

                    int sousCommandeId = rs.getInt("sous_commande_id");

                    if (sousCommandeId != derniereSousCommande) {

                        System.out.println("\n--- SOUS-COMMANDE " +
                            sousCommandeId + " ---");

                        System.out.println("Boutique : " +
                            rs.getString("nom_boutique"));

                        System.out.println("Statut : " +
                            rs.getString("statut"));

                        derniereSousCommande = sousCommandeId;
                    }

                    String nomProduit = rs.getString("nom_produit");

                    if (nomProduit != null) {
                        System.out.println("Produit : " + nomProduit);
                        System.out.println("Quantite : " +
                            rs.getInt("quantite"));
                        System.out.println("Prix unitaire : " +
                            rs.getBigDecimal("prix_unitaire") + " FCFA");
                        System.out.println("Sous-total : " +
                            rs.getBigDecimal("sous_total") + " FCFA");
                    }
                }

                if (!trouve) {
                    System.out.println(
                        "Commande introuvable ou inexistante pour ce client."
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Erreur details commande : " +
                e.getMessage());
        }
    }


    // Suivre une commande appartenant a un client
    public void suivreCommande(int commandeId, int clientId) {

        String sql = "SELECT id, date_commande, statut, montant_total " +
                     "FROM commande WHERE id = ? AND client_id = ?";

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement ps = connexion.prepareStatement(sql)) {

            ps.setInt(1, commandeId);
            ps.setInt(2, clientId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    System.out.println("\n===== SUIVI DE COMMANDE =====");
                    System.out.println("Numero : " + rs.getInt("id"));
                    System.out.println("Date : " + rs.getTimestamp("date_commande"));
                    System.out.println("Statut : " + rs.getString("statut"));
                    System.out.println("Montant total : " +
                        rs.getBigDecimal("montant_total") + " FCFA");
                } else {
                    System.out.println("Commande introuvable pour ce client.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Erreur suivi commande : " + e.getMessage());
        }
    }

}