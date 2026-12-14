package sn.isep.placemarche.ui;

import java.util.List;
import java.util.Scanner;

import sn.isep.placemarche.dao.AvisDAO;
import sn.isep.placemarche.modele.Avis;

public class MenuAvis {

    public static void afficher(Scanner scanner, int clientId) {

        AvisDAO avisDAO = new AvisDAO();
        int choix;

        do {
            System.out.println("\n================================");
            System.out.println("          GESTION DES AVIS");
            System.out.println("================================");
            System.out.println("1. Deposer un avis");
            System.out.println("2. Consulter les avis d'un produit");
            System.out.println("3. Voir la note moyenne d'un produit");
            System.out.println("4. Retour");
            System.out.print("Votre choix : ");

            choix = scanner.nextInt();
            scanner.nextLine();

            switch (choix) {

                case 1:
                    System.out.println("\n===== DEPOSER UN AVIS =====");

                    System.out.print("Identifiant du produit : ");
                    int produitId = scanner.nextInt();

                    System.out.print("Note (1 a 5) : ");
                    int note = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Votre commentaire : ");
                    String commentaire = scanner.nextLine();

                    if (avisDAO.ajouterAvis(
                            clientId, produitId, note, commentaire)) {
                        System.out.println("Avis ajoute avec succes !");
                    } else {
                        System.out.println("Impossible d'ajouter l'avis.");
                    }
                    break;

                case 2:
                    System.out.println("\n===== CONSULTER LES AVIS =====");

                    System.out.print("Identifiant du produit : ");
                    int idProduitAvis = scanner.nextInt();
                    scanner.nextLine();

                    List<Avis> avisList =
                            avisDAO.listerAvisParProduit(idProduitAvis);

                    if (avisList.isEmpty()) {
                        System.out.println("Aucun avis pour ce produit.");
                    } else {
                        for (Avis avis : avisList) {
                            System.out.println("------------------------------");
                            System.out.println("Client : "
                                    + avis.getClient().getNom());
                            System.out.println("Note : "
                                    + avis.getNote() + "/5");
                            System.out.println("Commentaire : "
                                    + avis.getCommentaire());
                        }
                    }
                    break;

                case 3:
                    System.out.println("\n===== NOTE MOYENNE =====");

                    System.out.print("Identifiant du produit : ");
                    int idProduitMoyenne = scanner.nextInt();
                    scanner.nextLine();

                    double moyenne =
                            avisDAO.calculerNoteMoyenne(idProduitMoyenne);

                    System.out.printf("Note moyenne : %.2f/5%n", moyenne);
                    break;

                case 4:
                    System.out.println("Retour a l'espace client...");
                    break;

                default:
                    System.out.println("Choix invalide !");
            }

        } while (choix != 4);
    }
}