package sn.isep.placemarche.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import sn.isep.placemarche.modele.Utilisateur;
import sn.isep.placemarche.util.Connexion;
import sn.isep.placemarche.util.HashMotDePasse;

public class UtilisateurDAO {

    // Ajouter un utilisateur
    public boolean ajouter(Utilisateur utilisateur, String role) {

        String sql = "INSERT INTO utilisateur "
                   + "(nom, prenom, email, mot_de_passe_hash, role) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setString(1, utilisateur.getNom());
            statement.setString(2, utilisateur.getPrenom());
            statement.setString(3, utilisateur.getEmail());

            // Hacher le mot de passe avant l'enregistrement
            statement.setString(4,
                HashMotDePasse.hacher(utilisateur.getMotDePasse()));

            statement.setString(5, role);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erreur lors de l'ajout : " + e.getMessage());
            return false;
        }
    }

    // Rechercher un utilisateur par ID
    public Utilisateur rechercherParId(int id) {

        String sql = "SELECT * FROM utilisateur WHERE id = ?";

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet resultat = statement.executeQuery()) {

                if (resultat.next()) {
                    return new Utilisateur(
                        resultat.getInt("id"),
                        resultat.getString("nom"),
                        resultat.getString("prenom"),
                        resultat.getString("email"),
                        resultat.getString("mot_de_passe_hash")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Erreur de recherche : " + e.getMessage());
        }

        return null;
    }

    // Afficher tous les utilisateurs
    public List<Utilisateur> listerTous() {

        List<Utilisateur> utilisateurs = new ArrayList<>();

        String sql = "SELECT * FROM utilisateur";

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement statement = connexion.prepareStatement(sql);
             ResultSet resultat = statement.executeQuery()) {

            while (resultat.next()) {

                Utilisateur utilisateur = new Utilisateur(
                    resultat.getInt("id"),
                    resultat.getString("nom"),
                    resultat.getString("prenom"),
                    resultat.getString("email"),
                    resultat.getString("mot_de_passe_hash")
                );

                utilisateurs.add(utilisateur);
            }

        } catch (SQLException e) {
            System.out.println("Erreur lors de l'affichage : " + e.getMessage());
        }

        return utilisateurs;
    }

    // Modifier un utilisateur
    public boolean modifier(Utilisateur utilisateur, String role) {

        String sql = "UPDATE utilisateur SET "
                   + "nom = ?, prenom = ?, email = ?, "
                   + "mot_de_passe_hash = ?, role = ? "
                   + "WHERE id = ?";

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setString(1, utilisateur.getNom());
            statement.setString(2, utilisateur.getPrenom());
            statement.setString(3, utilisateur.getEmail());

            // Hacher le nouveau mot de passe
            statement.setString(4,
                HashMotDePasse.hacher(utilisateur.getMotDePasse()));

            statement.setString(5, role);
            statement.setInt(6, utilisateur.getId());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erreur lors de la modification : " + e.getMessage());
            return false;
        }
    }

    // Supprimer un utilisateur par son ID
    public boolean supprimer(int id) {

        String sql = "DELETE FROM utilisateur WHERE id = ?";

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setInt(1, id);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erreur lors de la suppression : " + e.getMessage());
            return false;
        }
    }

    // Authentifier un utilisateur avec son email et son mot de passe
    public String authentifier(String email, String motDePasse) {

        String sql = "SELECT mot_de_passe_hash, role FROM utilisateur WHERE email = ?";

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setString(1, email);

            try (ResultSet resultat = statement.executeQuery()) {

                if (resultat.next()) {
                    String hash = resultat.getString("mot_de_passe_hash");
                    String role = resultat.getString("role");

                    if (HashMotDePasse.verifier(motDePasse, hash)) {
                        return role;
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Erreur de connexion : " + e.getMessage());
        }

        return null;
    }


    // Authentifier un utilisateur et recuperer ses informations
    public Utilisateur authentifierUtilisateur(String email, String motDePasse) {

        String sql = "SELECT id, nom, prenom, email, mot_de_passe_hash "
                   + "FROM utilisateur WHERE email = ?";

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement statement = connexion.prepareStatement(sql)) {

            statement.setString(1, email);

            try (ResultSet resultat = statement.executeQuery()) {

                if (resultat.next()) {
                    String hash = resultat.getString("mot_de_passe_hash");

                    if (HashMotDePasse.verifier(motDePasse, hash)) {
                        return new Utilisateur(
                            resultat.getInt("id"),
                            resultat.getString("nom"),
                            resultat.getString("prenom"),
                            resultat.getString("email"),
                            hash
                        );
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Erreur d'authentification : " + e.getMessage());
        }

        return null;
    }}