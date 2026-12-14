package sn.isep.placemarche.ui;

import java.util.Scanner;
import sn.isep.placemarche.dao.UtilisateurDAO;
import sn.isep.placemarche.modele.Utilisateur;

public class ConnexionUtilisateur {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        UtilisateurDAO dao = new UtilisateurDAO();

        System.out.println("\n================================");
        System.out.println("       PLACE_MARCHE");
        System.out.println("       CONNEXION");
        System.out.println("================================");

        System.out.print("Email : ");
        String email = scanner.nextLine();

        System.out.print("Mot de passe : ");
        String motDePasse = scanner.nextLine();

        String role = dao.authentifier(email, motDePasse);

        if (role == null) {
            System.out.println("Email ou mot de passe incorrect.");
        } else {

            Utilisateur utilisateur =
                dao.authentifierUtilisateur(email, motDePasse);

            if (utilisateur == null) {
                System.out.println("Impossible de recuperer le compte.");
            } else {

                System.out.println("\nConnexion reussie !");

                switch (role.toUpperCase()) {

                    case "CLIENT":
                        System.out.println("Bienvenue dans l'espace CLIENT.");
                        MenuClient.afficher(scanner, utilisateur.getId());
                        break;

                    case "VENDEUR":
                        System.out.println("Bienvenue dans l'espace VENDEUR.");
                        MenuOffre.afficher(scanner);
                        break;

                    case "ADMINISTRATEUR":
                        System.out.println("Bienvenue dans l'espace ADMINISTRATEUR.");
                        MenuAdministrateur.afficher(scanner);
                        break;

                    default:
                        System.out.println("Role inconnu.");
                }
            }
        }

        scanner.close();
    }
}