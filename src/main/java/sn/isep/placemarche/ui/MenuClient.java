package sn.isep.placemarche.ui;

import java.util.List;
import java.util.Scanner;

import sn.isep.placemarche.dao.OffreDAO;
import sn.isep.placemarche.dao.PanierDAO;
import sn.isep.placemarche.dao.CommandeDAO;
import sn.isep.placemarche.ui.MenuAvis;
import sn.isep.placemarche.modele.Offre;

public class MenuClient {

    public static void afficher(Scanner scanner) {
        afficher(scanner, -1);
    }

    public static void afficher(Scanner scanner, int clientId) {

        OffreDAO offreDAO = new OffreDAO();
        PanierDAO panierDAO = new PanierDAO();
        CommandeDAO commandeDAO = new CommandeDAO();

        int panierId = -1;

        if (clientId > 0) {
            panierId = panierDAO.obtenirOuCreerPanier(clientId);

            if (panierId > 0) {
                System.out.println("Votre panier est pret.");
            } else {
                System.out.println("Impossible de creer votre panier.");
            }
        }

        int choix;

        do {
            System.out.println("\n================================");
            System.out.println("          ESPACE CLIENT");
            System.out.println("================================");

            if (clientId > 0) {
                System.out.println("Identifiant client : " + clientId);
            }

            System.out.println("1. Consulter les offres disponibles");
            System.out.println("2. Ajouter une offre au panier");
            System.out.println("3. Consulter mon panier");
            System.out.println("4. Modifier la quantite d'un article");
            System.out.println("5. Valider ma commande");
            System.out.println("7. Historique de mes commandes");
            System.out.println("9. Consulter les details d'une commande");
            System.out.println("10. Suivre une commande");
            System.out.println("11. Gerer les avis sur les produits");
            System.out.println("8. Retour");
            System.out.print("Votre choix : ");

            choix = scanner.nextInt();
            scanner.nextLine();

            switch (choix) {

                case 1:
                    System.out.println("\n===== OFFRES DISPONIBLES =====");

                    List<Offre> offres = offreDAO.listerDisponibles();

                    if (offres.isEmpty()) {
                        System.out.println("Aucune offre disponible.");
                    } else {
                        for (Offre offre : offres) {
                            System.out.println("------------------------------");
                            System.out.println("ID offre : " + offre.getId());
                            System.out.println("Produit : " +
                                offre.getProduit().getNom());
                            System.out.println("Description : " +
                                offre.getProduit().getDescription());
                            System.out.println("Boutique : " +
                                offre.getVendeur().getNomBoutique());
                            System.out.println("Prix : " +
                                offre.getPrix() + " FCFA");
                            System.out.println("Stock : " +
                                offre.getStock());
                        }
                        System.out.println("------------------------------");
                    }
                    break;

                case 2:
                    if (clientId <= 0 || panierId <= 0) {
                        System.out.println("Connectez-vous avec un compte client.");
                        break;
                    }

                    System.out.println("\n===== AJOUTER AU PANIER =====");

                    System.out.print("ID de l'offre : ");
                    int offreId = scanner.nextInt();

                    System.out.print("Quantite souhaitee : ");
                    int quantite = scanner.nextInt();
                    scanner.nextLine();

                    panierDAO.ajouterLigne(panierId, offreId, quantite);
                    break;

                case 3:
                    if (panierId <= 0) {
                        System.out.println("Aucun panier disponible.");
                    } else {
                        panierDAO.afficherPanier(panierId);
                    }
                    break;

                case 4:
                    if (clientId <= 0 || panierId <= 0) {
                        System.out.println("Connectez-vous avec un compte client.");
                        break;
                    }

                    System.out.println("\n===== MODIFIER LA QUANTITE =====");

                    System.out.print("ID de l'offre : ");
                    int idOffre = scanner.nextInt();

                    System.out.print("Nouvelle quantite : ");
                    int nouvelleQuantite = scanner.nextInt();
                    scanner.nextLine();

                    panierDAO.modifierQuantite(
                        panierId, idOffre, nouvelleQuantite
                    );
                    break;

                case 5:
                    if (clientId <= 0 || panierId <= 0) {
                        System.out.println("Connectez-vous avec un compte client.");
                        break;
                    }

                    System.out.println("\n===== VALIDATION DE COMMANDE =====");
                    panierDAO.afficherPanier(panierId);

                    System.out.print(
                        "Confirmer la validation de votre commande (O/N) ? "
                    );
                    String confirmation = scanner.nextLine();

                    if (confirmation.equalsIgnoreCase("O")) {
                        commandeDAO.validerCommande(clientId, panierId);
                    } else {
                        System.out.println("Validation annulee.");
                    }
                    break;

                case 7:
                    if (clientId <= 0) {
                        System.out.println("Connectez-vous avec un compte client.");
                    } else {
                        System.out.println("\n===== HISTORIQUE DE MES COMMANDES =====");
                        commandeDAO.afficherCommandesClient(clientId);
                    }
                    break;

                case 9:
                    if (clientId <= 0) {
                        System.out.println("Connectez-vous avec un compte client.");
                    } else {
                        System.out.print("Identifiant de la commande : ");
                        int commandeId = scanner.nextInt();
                        scanner.nextLine();

                        commandeDAO.afficherDetailsCommande(
                            commandeId, clientId
                        );
                    }
                    break;

                case 10:
                    if (clientId <= 0) {
                        System.out.println("Connectez-vous avec un compte client.");
                    } else {
                        System.out.print("Identifiant de la commande : ");
                        int idCommandeSuivi = scanner.nextInt();
                        scanner.nextLine();

                        commandeDAO.suivreCommande(
                            idCommandeSuivi, clientId
                        );
                    }
                    break;

                case 11:
                    if (clientId <= 0) {
                        System.out.println("Connectez-vous avec un compte client.");
                    } else {
                        MenuAvis.afficher(scanner, clientId);
                    }
                    break;

                case 8:
                    System.out.println("Retour...");
                    break;

                default:
                    System.out.println("Choix invalide !");
            }

        } while (choix != 8);
    }
}