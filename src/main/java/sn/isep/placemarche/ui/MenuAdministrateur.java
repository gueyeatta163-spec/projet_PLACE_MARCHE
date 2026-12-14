package sn.isep.placemarche.ui;

import java.util.Scanner;

public class MenuAdministrateur {

    public static void afficher(Scanner scanner) {

        int choix;

        do {
            System.out.println("\n===== MENU ADMINISTRATEUR =====");
            System.out.println("1. Gestion des utilisateurs");
            System.out.println("2. Gestion des produits");
            System.out.println("3. Gestion des offres");
            System.out.println("4. Gestion des commandes");
            System.out.println("5. Gestion des paiements");
            System.out.println("6. Gestion des livraisons");
            System.out.println("7. Gestion des commissions");
            System.out.println("0. Deconnexion");

            System.out.print("Votre choix : ");

            choix = scanner.nextInt();
            scanner.nextLine();

            switch (choix) {

                case 1:
                    MenuUtilisateur.afficher(scanner);
                    break;

                case 2:
                    MenuProduit.afficher(scanner);
                    break;

                case 3:
                    MenuOffre.afficher(scanner);
                    break;

                case 4:
                    MenuCommandeAdmin.afficher(scanner);
                    break;

                case 5:
                    MenuPaiementAdmin.afficher(scanner);
                    break;

                case 6:
                    MenuLivraisonAdmin.afficher(scanner);
                    break;

                case 7:
                    MenuCommissionAdmin.afficher(scanner);
                    break;

                case 0:
                    System.out.println("Deconnexion...");
                    break;

                default:
                    System.out.println("Choix invalide.");
            }

        } while (choix != 0);
    }
}