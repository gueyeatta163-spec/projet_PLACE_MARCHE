package sn.isep.placemarche.ui;

import java.util.Scanner;
import sn.isep.placemarche.dao.CommandeAdminDAO;

public class MenuCommandeAdmin {

    public static void afficher(Scanner scanner) {

        CommandeAdminDAO dao = new CommandeAdminDAO();
        int choix;

        do {
            System.out.println("\n================================");
            System.out.println("    GESTION DES COMMANDES");
            System.out.println("================================");
            System.out.println("1. Afficher toutes les commandes");
            System.out.println("2. Consulter les details d'une commande");
            System.out.println("3. Modifier le statut d'une commande");
            System.out.println("0. Retour");
            System.out.println("================================");
            System.out.print("Votre choix : ");

            try {
                choix = Integer.parseInt(scanner.nextLine());

                switch (choix) {

                    case 1:
                        dao.afficherToutesLesCommandes();
                        break;

                    case 2:
                        System.out.print("Numero de commande : ");
                        int idDetails = Integer.parseInt(scanner.nextLine());
                        dao.afficherDetailsCommande(idDetails);
                        break;

                    case 3:
                        System.out.print("Numero de commande : ");
                        int idCommande = Integer.parseInt(scanner.nextLine());

                        System.out.println("Nouveaux statuts possibles :");
                        System.out.println("en_attente");
                        System.out.println("en_preparation");
                        System.out.println("expediee");
                        System.out.println("livree");
                        System.out.println("annulee");
                        System.out.print("Nouveau statut : ");

                        String statut = scanner.nextLine().trim();

                        if (statut.matches(
                                "en_attente|en_preparation|expediee|livree|annulee")) {
                            dao.modifierStatut(idCommande, statut);
                        } else {
                            System.out.println("Statut invalide.");
                        }
                        break;

                    case 0:
                        System.out.println("Retour a l'espace administrateur.");
                        break;

                    default:
                        System.out.println("Choix invalide.");
                }

            } catch (NumberFormatException e) {
                choix = -1;
                System.out.println("Veuillez saisir un nombre valide.");
            }

        } while (choix != 0);
    }
}