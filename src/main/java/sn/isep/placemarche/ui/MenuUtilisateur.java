package sn.isep.placemarche.ui;

import java.util.Scanner;

import sn.isep.placemarche.dao.UtilisateurDAO;
import sn.isep.placemarche.modele.Utilisateur;

public class MenuUtilisateur {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        afficher(scanner);
        scanner.close();
    }

    public static void afficher(Scanner scanner) {

        UtilisateurDAO dao = new UtilisateurDAO();
        int choix = 0;

        do {
            System.out.println("\n================================");
            System.out.println("          PLACE_MARCHE");
            System.out.println("     GESTION DES UTILISATEURS");
            System.out.println("================================");
            System.out.println("1. Ajouter un utilisateur");
            System.out.println("2. Afficher les utilisateurs");
            System.out.println("3. Rechercher un utilisateur");
            System.out.println("4. Modifier un utilisateur");
            System.out.println("5. Supprimer un utilisateur");
            System.out.println("6. Quitter");
            System.out.println("================================");
            System.out.print("Votre choix : ");

            String saisie = scanner.nextLine();

            try {
                choix = Integer.parseInt(saisie);
            } catch (NumberFormatException e) {
                choix = 0;
            }

            switch (choix) {

                case 1:
                    ajouterUtilisateur(scanner, dao);
                    break;

                case 2:
                    afficherUtilisateurs(dao);
                    break;

                case 3:
                    rechercherUtilisateur(scanner, dao);
                    break;

                case 4:
                    modifierUtilisateur(scanner, dao);
                    break;

                case 5:
                    supprimerUtilisateur(scanner, dao);
                    break;

                case 6:
                    System.out.println("Retour au menu precedent.");
                    break;

                default:
                    System.out.println("Choix invalide !");
            }

        } while (choix != 6);
    }

    private static void ajouterUtilisateur(
            Scanner scanner, UtilisateurDAO dao) {

        System.out.println("\n===== AJOUT D'UN UTILISATEUR =====");

        System.out.print("Nom : ");
        String nom = scanner.nextLine();

        System.out.print("Prenom : ");
        String prenom = scanner.nextLine();

        System.out.print("Email : ");
        String email = scanner.nextLine();

        System.out.print("Mot de passe : ");
        String motDePasse = scanner.nextLine();

        String role = choisirRole(scanner);

        if (role == null || nom.isBlank() || prenom.isBlank()
                || email.isBlank() || motDePasse.isBlank()) {
            System.out.println("Informations invalides. Ajout annule.");
            return;
        }

        Utilisateur utilisateur =
                new Utilisateur(nom, prenom, email, motDePasse);

        if (dao.ajouter(utilisateur, role)) {
            System.out.println("Utilisateur ajoute avec succes !");
        } else {
            System.out.println("Echec de l'ajout.");
        }
    }

    private static void afficherUtilisateurs(UtilisateurDAO dao) {

        System.out.println("\n===== LISTE DES UTILISATEURS =====");

        var utilisateurs = dao.listerTous();

        if (utilisateurs.isEmpty()) {
            System.out.println("Aucun utilisateur trouve.");
            return;
        }

        for (Utilisateur utilisateur : utilisateurs) {
            System.out.println("------------------------------");
            System.out.println("ID : " + utilisateur.getId());
            System.out.println("Nom : " + utilisateur.getNom());
            System.out.println("Prenom : " + utilisateur.getPrenom());
            System.out.println("Email : " + utilisateur.getEmail());
        }
    }

    private static void rechercherUtilisateur(
            Scanner scanner, UtilisateurDAO dao) {

        System.out.println("\n===== RECHERCHER UN UTILISATEUR =====");

        int id = lireEntier(scanner, "ID de l'utilisateur : ");

        Utilisateur utilisateur = dao.rechercherParId(id);

        if (utilisateur == null) {
            System.out.println("Utilisateur introuvable.");
            return;
        }

        System.out.println("ID : " + utilisateur.getId());
        System.out.println("Nom : " + utilisateur.getNom());
        System.out.println("Prenom : " + utilisateur.getPrenom());
        System.out.println("Email : " + utilisateur.getEmail());
    }

    private static void modifierUtilisateur(
            Scanner scanner, UtilisateurDAO dao) {

        System.out.println("\n===== MODIFIER UN UTILISATEUR =====");

        int id = lireEntier(scanner, "ID de l'utilisateur : ");

        Utilisateur utilisateur = dao.rechercherParId(id);

        if (utilisateur == null) {
            System.out.println("Utilisateur introuvable.");
            return;
        }

        System.out.println("Nom actuel : " + utilisateur.getNom());
        System.out.print("Nouveau nom : ");
        String nom = scanner.nextLine();

        System.out.println("Prenom actuel : " + utilisateur.getPrenom());
        System.out.print("Nouveau prenom : ");
        String prenom = scanner.nextLine();

        System.out.println("Email actuel : " + utilisateur.getEmail());
        System.out.print("Nouvel email : ");
        String email = scanner.nextLine();

        System.out.print("Nouveau mot de passe : ");
        String motDePasse = scanner.nextLine();

        String role = choisirRole(scanner);

        if (nom.isBlank() || prenom.isBlank()
                || email.isBlank() || motDePasse.isBlank()
                || role == null) {
            System.out.println("Informations invalides. Modification annulee.");
            return;
        }

        utilisateur.setNom(nom);
        utilisateur.setPrenom(prenom);
        utilisateur.setEmail(email);
        utilisateur.setMotDePasse(motDePasse);

        if (dao.modifier(utilisateur, role)) {
            System.out.println("Utilisateur modifie avec succes !");
        } else {
            System.out.println("Echec de la modification.");
        }
    }

    private static void supprimerUtilisateur(
            Scanner scanner, UtilisateurDAO dao) {

        System.out.println("\n===== SUPPRIMER UN UTILISATEUR =====");

        int id = lireEntier(scanner, "ID de l'utilisateur : ");

        Utilisateur utilisateur = dao.rechercherParId(id);

        if (utilisateur == null) {
            System.out.println("Utilisateur introuvable.");
            return;
        }

        System.out.println("Nom : " + utilisateur.getNom());
        System.out.println("Prenom : " + utilisateur.getPrenom());
        System.out.println("Email : " + utilisateur.getEmail());

        System.out.print("Confirmer la suppression ? (O/N) : ");
        String confirmation = scanner.nextLine();

        if (confirmation.equalsIgnoreCase("O")) {

            if (dao.supprimer(id)) {
                System.out.println("Utilisateur supprime avec succes !");
            } else {
                System.out.println("Echec de la suppression.");
            }

        } else {
            System.out.println("Suppression annulee.");
        }
    }

    private static String choisirRole(Scanner scanner) {

        System.out.println("\nChoisir un role :");
        System.out.println("1. CLIENT");
        System.out.println("2. VENDEUR");
        System.out.println("3. ADMINISTRATEUR");
        System.out.print("Votre choix : ");

        String choix = scanner.nextLine();

        switch (choix) {
            case "1":
                return "CLIENT";
            case "2":
                return "VENDEUR";
            case "3":
                return "ADMINISTRATEUR";
            default:
                System.out.println("Role invalide.");
                return null;
        }
    }

    private static int lireEntier(Scanner scanner, String message) {

        while (true) {
            System.out.print(message);
            String saisie = scanner.nextLine();

            try {
                int valeur = Integer.parseInt(saisie);

                if (valeur > 0) {
                    return valeur;
                }

            } catch (NumberFormatException e) {
                // Demander une nouvelle saisie.
            }

            System.out.println("Veuillez saisir un ID valide.");
        }
    }
}