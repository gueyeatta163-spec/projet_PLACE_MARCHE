package sn.isep.placemarche.ui;

import java.util.Scanner;
import sn.isep.placemarche.dao.ProduitDAO;
import sn.isep.placemarche.modele.Produit;

public class MenuProduit {

    // Lancement autonome
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        afficher(scanner);
    }

    // Affichage depuis le menu administrateur
    public static void afficher(Scanner scanner) {

        ProduitDAO produitDAO = new ProduitDAO();
        int choix;

        do {
            System.out.println("\n================================");
            System.out.println("       PLACE_MARCHE");
            System.out.println("   GESTION DES PRODUITS");
            System.out.println("================================");
            System.out.println("1. Ajouter un produit");
            System.out.println("2. Afficher tous les produits");
            System.out.println("3. Rechercher un produit");
            System.out.println("4. Modifier un produit");
            System.out.println("5. Supprimer un produit");
            System.out.println("6. Retour");
            System.out.println("================================");
            System.out.print("Votre choix : ");

            choix = scanner.nextInt();
            scanner.nextLine();

            switch (choix) {

                case 1:
                    System.out.println("\n--- AJOUTER UN PRODUIT ---");
                    System.out.print("Nom du produit : ");
                    String nom = scanner.nextLine();

                    System.out.print("Description : ");
                    String description = scanner.nextLine();

                    System.out.print("ID de la categorie : ");
                    int categorieId = scanner.nextInt();
                    scanner.nextLine();

                    if (produitDAO.ajouterProduit(nom, description, categorieId)) {
                        System.out.println("Produit ajoute avec succes !");
                    } else {
                        System.out.println("Echec de l'ajout du produit.");
                    }
                    break;

                case 2:
                    System.out.println("\n===== LISTE DES PRODUITS =====");

                    for (Produit produit : produitDAO.listerTous()) {
                        System.out.println("ID : " + produit.getId());
                        System.out.println("Nom : " + produit.getNom());
                        System.out.println("Description : " + produit.getDescription());
                        System.out.println("Categorie : " + produit.getCategorie());
                        System.out.println("-----------------------------");
                    }
                    break;

                case 3:
                    System.out.println("\n--- RECHERCHER UN PRODUIT ---");
                    System.out.print("ID du produit : ");
                    int idRecherche = scanner.nextInt();
                    scanner.nextLine();

                    Produit produitTrouve = produitDAO.rechercherParId(idRecherche);

                    if (produitTrouve != null) {
                        System.out.println("ID : " + produitTrouve.getId());
                        System.out.println("Nom : " + produitTrouve.getNom());
                        System.out.println("Description : " + produitTrouve.getDescription());
                        System.out.println("Categorie : " + produitTrouve.getCategorie());
                    } else {
                        System.out.println("Aucun produit trouve.");
                    }
                    break;

                case 4:
                    System.out.println("\n--- MODIFIER UN PRODUIT ---");
                    System.out.print("ID du produit a modifier : ");
                    int idModification = scanner.nextInt();
                    scanner.nextLine();

                    Produit produitAModifier = produitDAO.rechercherParId(idModification);

                    if (produitAModifier == null) {
                        System.out.println("Produit introuvable !");
                        break;
                    }

                    System.out.println("Produit actuel : " + produitAModifier.getNom());

                    System.out.print("Nouveau nom : ");
                    String nouveauNom = scanner.nextLine();

                    System.out.print("Nouvelle description : ");
                    String nouvelleDescription = scanner.nextLine();

                    System.out.print("Nouvel ID de categorie : ");
                    int nouvelleCategorieId = scanner.nextInt();
                    scanner.nextLine();

                    if (produitDAO.modifierProduit(idModification, nouveauNom,
                            nouvelleDescription, nouvelleCategorieId)) {
                        System.out.println("Produit modifie avec succes !");
                    } else {
                        System.out.println("Echec de la modification.");
                    }
                    break;

                case 5:
                    System.out.println("\n--- SUPPRIMER UN PRODUIT ---");
                    System.out.print("ID du produit a supprimer : ");
                    int idSuppression = scanner.nextInt();
                    scanner.nextLine();

                    Produit produitASupprimer = produitDAO.rechercherParId(idSuppression);

                    if (produitASupprimer == null) {
                        System.out.println("Produit introuvable !");
                        break;
                    }

                    System.out.println("Produit : " + produitASupprimer.getNom());
                    System.out.print("Confirmer la suppression ? (O/N) : ");
                    String confirmation = scanner.nextLine();

                    if (confirmation.equalsIgnoreCase("O")) {
                        if (produitDAO.supprimerProduit(idSuppression)) {
                            System.out.println("Produit supprime avec succes !");
                        } else {
                            System.out.println("Echec de la suppression. Le produit est peut-etre utilise ailleurs.");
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