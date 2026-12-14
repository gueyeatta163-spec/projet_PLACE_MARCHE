package sn.isep.placemarche.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connexion {

    private static final String URL =
            "jdbc:mysql://localhost:3306/place_marche";

    private static final String UTILISATEUR = "root";
    private static final String MOT_DE_PASSE = "Atta1234";

    public static Connection obtenirConnexion() {
        try {
            Connection connexion = DriverManager.getConnection(
                    URL, UTILISATEUR, MOT_DE_PASSE
            );

            System.out.println("Connexion à MySQL réussie !");
            return connexion;

        } catch (SQLException e) {
            System.out.println("Erreur de connexion : " + e.getMessage());
            return null;
        }
    }
}