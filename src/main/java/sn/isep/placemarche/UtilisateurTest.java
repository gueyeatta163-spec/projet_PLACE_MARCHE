package sn.isep.placemarche;

import sn.isep.placemarche.dao.UtilisateurDAO;
import sn.isep.placemarche.modele.Utilisateur;

public class UtilisateurTest {

    public static void main(String[] args) {

        UtilisateurDAO dao = new UtilisateurDAO();

        // Créer un utilisateur temporaire
        Utilisateur utilisateur = new Utilisateur(
            "Test",
            "Suppression",
            "test.suppression@example.com",
            "HASH_TEMPORAIRE"
        );

        // Ajouter l'utilisateur
        boolean ajoute = dao.ajouter(utilisateur, "CLIENT");

        if (ajoute) {

            System.out.println("Utilisateur temporaire ajouté !");

            // Retrouver son identifiant grâce à son email
            for (Utilisateur u : dao.listerTous()) {

                if (u.getEmail().equals("test.suppression@example.com")) {

                    // Supprimer uniquement cet utilisateur temporaire
                    boolean supprime = dao.supprimer(u.getId());

                    if (supprime) {
                        System.out.println("Utilisateur temporaire supprimé avec succès !");
                    } else {
                        System.out.println("Échec de la suppression.");
                    }

                    break;
                }
            }

        } else {
            System.out.println("Échec de l'ajout temporaire.");
        }
    }
}