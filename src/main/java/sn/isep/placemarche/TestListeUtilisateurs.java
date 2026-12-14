package sn.isep.placemarche;

import sn.isep.placemarche.dao.UtilisateurDAO;
import sn.isep.placemarche.modele.Utilisateur;

public class TestListeUtilisateurs {
    public static void main(String[] args) {
        var utilisateurs = new UtilisateurDAO().listerTous();

        System.out.println("Nombre d'utilisateurs : " + utilisateurs.size());

        for (Utilisateur u : utilisateurs) {
            System.out.println(u.getId() + " - " + u.getNom() + " "
                    + u.getPrenom() + " - " + u.getEmail());
        }
    }
}
