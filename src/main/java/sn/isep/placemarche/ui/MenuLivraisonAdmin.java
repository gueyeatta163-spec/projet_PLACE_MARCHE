package sn.isep.placemarche.ui;

import java.util.Scanner;
import sn.isep.placemarche.dao.LivraisonDAO;

public class MenuLivraisonAdmin {

    public static void afficher(Scanner scanner) {

        LivraisonDAO livraisonDAO = new LivraisonDAO();
        int choix;

        do {
            System.out.println("\n===== GESTION DES LIVRAISONS =====");
            System.out.println("1. Afficher toutes les livraisons");
            System.out.println("2. Consulter les details d'une livraison");
            System.out.println("3. Modifier le statut d'une livraison");
            System.out.println("4. Modifier les informations du transport");
            System.out.println("0. Retour");
            System.out.print("Votre choix : ");

            try {
                choix = Integer.parseInt(scanner.nextLine());

                switch (choix) {

                    case 1:
                        livraisonDAO.afficherToutesLesLivraisons();
                        break;

                    case 2:
                        System.out.print("ID de la livraison : ");
                        int idDetails = Integer.parseInt(scanner.nextLine());
                        livraisonDAO.afficherDetailsLivraison(idDetails);
                        break;

                    case 3:
                        System.out.print("ID de la livraison : ");
                        int idStatut = Integer.parseInt(scanner.nextLine());

                        System.out.println("Statuts disponibles :");
                        System.out.println("en_preparation");
                        System.out.println("expediee");
                        System.out.println("en_transit");
                        System.out.println("livree");
                        System.out.println("annulee");

                        System.out.print("Nouveau statut : ");
                        String statut = scanner.nextLine().trim().toLowerCase();

                        if (statut.matches(
                                "en_preparation|expediee|en_transit|livree|annulee")) {
                            livraisonDAO.modifierStatutLivraison(idStatut, statut);
                        } else {
                            System.out.println("Statut invalide.");
                        }
                        break;

                    case 4:
                        System.out.print("ID de la livraison : ");
                        int idTransport = Integer.parseInt(scanner.nextLine());

                        System.out.print("Nom du transporteur : ");
                        String transporteur = scanner.nextLine();

                        System.out.print("Numero de suivi : ");
                        String numeroSuivi = scanner.nextLine();

                        livraisonDAO.modifierInformationsTransport(
                                idTransport, transporteur, numeroSuivi);
                        break;

                    case 0:
                        System.out.println("Retour au menu administrateur.");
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