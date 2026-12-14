package sn.isep.placemarche.modele;

import java.util.ArrayList;
import java.util.List;

public class Panier {

    private int id;
    private Client client;
    private List<LignePanier> lignes;

    public Panier(int id, Client client) {
        this.id = id;
        this.client = client;
        this.lignes = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public Client getClient() {
        return client;
    }

    public List<LignePanier> getLignes() {
        return lignes;
    }

    public void ajouterLigne(LignePanier ligne) {
        lignes.add(ligne);
    }

    public void vider() {
        lignes.clear();
    }
}