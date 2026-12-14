package sn.isep.placemarche;

import java.sql.Connection;
import sn.isep.placemarche.util.Connexion;

public class TestConnexion {

    public static void main(String[] args) {

        try (Connection connexion = Connexion.obtenirConnexion()) {

            if (connexion != null) {
                System.out.println("La base place_marche est accessible !");
            }

        } catch (Exception e) {
            System.out.println("Erreur pendant le test : " + e.getMessage());
        }
    }
}