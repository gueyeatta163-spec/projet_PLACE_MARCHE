package sn.isep.placemarche.ui;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

import sn.isep.placemarche.util.Connexion;
import sn.isep.placemarche.util.HashMotDePasse;

public class ReinitialiserMotDePasse {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("   REINITIALISATION DU MOT DE PASSE");
        System.out.println("================================");

        System.out.print("Nouvelle adresse e-mail : ");
        String email = scanner.nextLine();

        System.out.print("Nouveau mot de passe : ");
        String nouveauMotDePasse = scanner.nextLine();

        String sql = "UPDATE utilisateur SET mot_de_passe_hash = ? WHERE email = ?";

        try (Connection connexion = Connexion.obtenirConnexion();
             PreparedStatement statement = connexion.prepareStatement(sql)) {

            String hash = HashMotDePasse.hacher(nouveauMotDePasse);

            statement.setString(1, hash);
            statement.setString(2, email);

            int resultat = statement.executeUpdate();

            if (resultat > 0) {
                System.out.println("Mot de passe modifie avec succes !");
            } else {
                System.out.println("Aucun compte trouve avec cette adresse.");
            }

        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        scanner.close();
    }
}