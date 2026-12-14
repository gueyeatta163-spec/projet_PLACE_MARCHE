package sn.isep.placemarche.ui;

import java.util.Scanner;
import sn.isep.placemarche.dao.PaiementDAO;

public class MenuPaiementAdmin {

    public static void afficher(Scanner scanner) {
        PaiementDAO paiementDAO = new PaiementDAO();
        int choix;

        do {
            System.out.println("\n===== GESTION DES PAIEMENTS =====");
            System.out.println("1. Afficher tous les paiements");
            System.out.println("2. Consulter les paiements d'une commande");
            System.out.println("3. Consulter les détails d'un paiement");
            System.out.println("4. Modifier le statut d'un paiement");
            System.out.println("0. Retour");
            System.out.print("Votre choix : ");

            choix = scanner.nextInt();
            scanner.nextLine();

            switch (choix) {
                case 1:
                    paiementDAO.afficherTousLesPaiements();
                    break;

                case 2:
                    System.out.print("ID de la commande : ");
                    int commandeId = scanner.nextInt();
                    scanner.nextLine();
                    paiementDAO.afficherPaiementsCommande(commandeId);
                    break;

                case 3:
                    System.out.print("ID du paiement : ");
                    int paiementId = scanner.nextInt();
                    scanner.nextLine();
                    paiementDAO.afficherDetailsPaiement(paiementId);
                    break;

                case 4:
                    System.out.print("ID du paiement : ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("Statuts disponibles :");
                    System.out.println("en_attente | paye | echoue | rembourse");
                    System.out.print("Nouveau statut : ");
                    String statut = scanner.nextLine().trim().toLowerCase();

                    if (statut.matches("en_attente|paye|echoue|rembourse")) {
                        paiementDAO.modifierStatutPaiement(id, statut);
                    } else {
                        System.out.println("Statut invalide.");
                    }
                    break;

                case 0:
                    System.out.println("Retour au menu administrateur.");
                    break;

                default:
                    System.out.println("Choix invalide.");
            }

        } while (choix != 0);
    }
}
