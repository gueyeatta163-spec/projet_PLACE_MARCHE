package sn.isep.placemarche.ui;

import java.util.Scanner;
import sn.isep.placemarche.dao.CommissionDAO;

public class MenuCommissionAdmin {

    public static void afficher(Scanner scanner) {

        CommissionDAO commissionDAO = new CommissionDAO();
        int choix;

        do {
            System.out.println("\n================================");
            System.out.println("    GESTION DES COMMISSIONS");
            System.out.println("================================");
            System.out.println("1. Afficher toutes les commissions");
            System.out.println("2. Consulter les commissions d'un vendeur");
            System.out.println("3. Afficher le total des commissions");
            System.out.println("4. Afficher le total d'un vendeur");
            System.out.println("0. Retour au menu administrateur");
            System.out.println("================================");
            System.out.print("Votre choix : ");

            choix = scanner.nextInt();
            scanner.nextLine();

            switch (choix) {

                case 1:
                    commissionDAO.afficherToutesLesCommissions();
                    break;

                case 2:
                    System.out.print("ID du vendeur : ");
                    int vendeurId = scanner.nextInt();
                    scanner.nextLine();

                    commissionDAO.afficherCommissionsVendeur(vendeurId);
                    break;

                case 3:
                    commissionDAO.afficherTotalCommissions();
                    break;

                case 4:
                    System.out.print("ID du vendeur : ");
                    int idVendeur = scanner.nextInt();
                    scanner.nextLine();

                    commissionDAO.afficherTotalCommissionsVendeur(idVendeur);
                    break;

                case 0:
                    System.out.println("Retour au menu administrateur...");
                    break;

                default:
                    System.out.println("Choix invalide !");
            }

        } while (choix != 0);
    }
}