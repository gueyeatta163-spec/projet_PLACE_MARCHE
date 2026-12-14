package sn.isep.placemarche.ui;

import java.math.BigDecimal;
import java.util.Scanner;

import sn.isep.placemarche.dao.OffreDAO;
import sn.isep.placemarche.modele.Offre;

public class MenuOffre {

    public static void main(String[] args) {
        afficher(new Scanner(System.in));
    }

    public static void afficher(Scanner scanner) {
        OffreDAO offreDAO = new OffreDAO();
        int choix;

        do {
            System.out.println("\n================================");
            System.out.println("        PLACE_MARCHE");
            System.out.println("     GESTION DES OFFRES");
            System.out.println("================================");
            System.out.println("1. Ajouter une offre");
            System.out.println("2. Afficher toutes les offres");
            System.out.println("3. Rechercher une offre");
            System.out.println("4. Modifier une offre");
            System.out.println("5. Supprimer une offre");
            System.out.println("6. Retour");
            System.out.println("================================");
            System.out.print("Votre choix : ");

            choix = scanner.nextInt();
            scanner.nextLine();

            switch (choix) {

                case 1:
                    System.out.println("\n--- AJOUTER UNE OFFRE ---");

                    System.out.print("ID du produit : ");
                    int produitId = scanner.nextInt();

                    System.out.print("ID du vendeur : ");
                    int vendeurId = scanner.nextInt();

                    System.out.print("Prix de l'offre : ");
                    BigDecimal prix = scanner.nextBigDecimal();

                    System.out.print("Stock disponible : ");
                    int stock = scanner.nextInt();
                    scanner.nextLine();

                    if (prix.compareTo(BigDecimal.ZERO) <= 0 || stock < 0) {
                        System.out.println("Le prix doit etre positif et le stock ne doit pas etre negatif.");
                    } else if (offreDAO.ajouterOffre(produitId, vendeurId, prix, stock)) {
                        System.out.println("Offre ajoutee avec succes !");
                    } else {
                        System.out.println("Echec de l'ajout de l'offre.");
                    }
                    break;

                case 2:
                    System.out.println("\n===== LISTE DES OFFRES =====");

                    for (Offre offre : offreDAO.listerToutes()) {
                        System.out.println("ID : " + offre.getId());
                        System.out.println("Prix : " + offre.getPrix() + " FCFA");
                        System.out.println("Stock : " + offre.getStock());
                        System.out.println("-----------------------------");
                    }
                    break;

                case 3:
                    System.out.println("\n--- RECHERCHER UNE OFFRE ---");
                    System.out.print("ID de l'offre : ");
                    int idRecherche = scanner.nextInt();
                    scanner.nextLine();

                    Offre offreTrouvee = offreDAO.rechercherParId(idRecherche);

                    if (offreTrouvee != null) {
                        System.out.println("ID : " + offreTrouvee.getId());
                        System.out.println("Prix : " + offreTrouvee.getPrix() + " FCFA");
                        System.out.println("Stock : " + offreTrouvee.getStock());
                    } else {
                        System.out.println("Aucune offre trouvee.");
                    }
                    break;

                case 4:
                    System.out.println("\n--- MODIFIER UNE OFFRE ---");
                    System.out.print("ID de l'offre a modifier : ");
                    int idModification = scanner.nextInt();
                    scanner.nextLine();

                    Offre offreAModifier = offreDAO.rechercherParId(idModification);

                    if (offreAModifier == null) {
                        System.out.println("Offre introuvable !");
                        break;
                    }

                    System.out.println("Prix actuel : " + offreAModifier.getPrix());
                    System.out.println("Stock actuel : " + offreAModifier.getStock());

                    System.out.print("Nouveau prix : ");
                    BigDecimal nouveauPrix = scanner.nextBigDecimal();

                    System.out.print("Nouveau stock : ");
                    int nouveauStock = scanner.nextInt();
                    scanner.nextLine();

                    if (nouveauPrix.compareTo(BigDecimal.ZERO) <= 0 || nouveauStock < 0) {
                        System.out.println("Le prix doit etre positif et le stock ne doit pas etre negatif.");
                    } else if (offreDAO.modifierOffre(idModification, nouveauPrix, nouveauStock)) {
                        System.out.println("Offre modifiee avec succes !");
                    } else {
                        System.out.println("Echec de la modification.");
                    }
                    break;

                case 5:
                    System.out.println("\n--- SUPPRIMER UNE OFFRE ---");
                    System.out.print("ID de l'offre a supprimer : ");
                    int idSuppression = scanner.nextInt();
                    scanner.nextLine();

                    Offre offreASupprimer = offreDAO.rechercherParId(idSuppression);

                    if (offreASupprimer == null) {
                        System.out.println("Offre introuvable !");
                        break;
                    }

                    System.out.println("Prix : " + offreASupprimer.getPrix());
                    System.out.print("Confirmer la suppression ? (O/N) : ");
                    String confirmation = scanner.nextLine();

                    if (confirmation.equalsIgnoreCase("O")) {
                        if (offreDAO.supprimerOffre(idSuppression)) {
                            System.out.println("Offre supprimee avec succes !");
                        } else {
                            System.out.println("Echec de la suppression.");
                        }
                    } else {
                        System.out.println("Suppression annulee.");
                    }
                    break;

                case 6:
                    System.out.println("Retour au menu precedent...");
                    break;

                default:
                    System.out.println("Choix invalide !");
            }

        } while (choix != 6);
    }
}