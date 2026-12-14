package sn.isep.placemarche.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;

import sn.isep.placemarche.modele.Avis;
import sn.isep.placemarche.modele.Client;
import sn.isep.placemarche.modele.Produit;
import sn.isep.placemarche.util.Connexion;

public class AvisDAO {

    // AJOUTER UN AVIS
    public boolean ajouterAvis(int clientId, int produitId,
                               int note, String commentaire) {

        if (note < 1 || note > 5) {
            System.out.println("La note doit etre comprise entre 1 et 5.");
            return false;
        }

        String sql = """
            INSERT INTO avis (client_id, produit_id, note, commentaire)
            VALUES (?, ?, ?, ?)
        """;

        try (Connection connexion = Connexion.obtenirConnexion()) {

            if (connexion == null) {
                return false;
            }

            try (PreparedStatement statement = connexion.prepareStatement(sql)) {

                statement.setInt(1, clientId);
                statement.setInt(2, produitId);
                statement.setInt(3, note);
                statement.setString(4, commentaire);

                return statement.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Erreur lors de l'ajout : " + e.getMessage());
            return false;
        }
    }

    // AFFICHER LES AVIS D'UN PRODUIT
    public List<Avis> listerAvisParProduit(int produitId) {

        List<Avis> avisList = new ArrayList<>();

        String sql = """
            SELECT a.id, a.client_id, a.produit_id,
                   a.note, a.commentaire,
                   u.nom AS nom_client,
                   u.prenom AS prenom_client,
                   u.email,
                   c.adresse, c.telephone,
                   p.nom AS nom_produit
            FROM avis a
            INNER JOIN client c ON a.client_id = c.id
            INNER JOIN utilisateur u ON c.id = u.id
            INNER JOIN produit p ON a.produit_id = p.id
            WHERE a.produit_id = ?
            ORDER BY a.date_avis DESC
        """;

        try (Connection connexion = Connexion.obtenirConnexion()) {

            if (connexion == null) {
                return avisList;
            }

            try (PreparedStatement statement = connexion.prepareStatement(sql)) {

                statement.setInt(1, produitId);

                try (ResultSet resultat = statement.executeQuery()) {

                    while (resultat.next()) {

                        Client client = new Client(
                            resultat.getInt("client_id"),
                            resultat.getString("nom_client"),
                            resultat.getString("prenom_client"),
                            resultat.getString("email"),
                            "",
                            resultat.getString("adresse"),
                            resultat.getString("telephone")
                        );

                        Produit produit = new Produit(
                            resultat.getInt("produit_id"),
                            resultat.getString("nom_produit"),
                            "",
                            BigDecimal.ZERO,
                            ""
                        );

                        Avis avis = new Avis(
                            resultat.getInt("id"),
                            client,
                            produit,
                            resultat.getInt("note"),
                            resultat.getString("commentaire")
                        );

                        avisList.add(avis);
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Erreur lors de l'affichage : " + e.getMessage());
        }

        return avisList;
    }

    // CALCULER LA NOTE MOYENNE
    public double calculerNoteMoyenne(int produitId) {

        String sql = """
            SELECT AVG(note) AS moyenne
            FROM avis
            WHERE produit_id = ?
        """;

        try (Connection connexion = Connexion.obtenirConnexion()) {

            if (connexion == null) {
                return 0;
            }

            try (PreparedStatement statement = connexion.prepareStatement(sql)) {

                statement.setInt(1, produitId);

                try (ResultSet resultat = statement.executeQuery()) {

                    if (resultat.next()) {
                        return resultat.getDouble("moyenne");
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Erreur de calcul : " + e.getMessage());
        }

        return 0;
    }
}