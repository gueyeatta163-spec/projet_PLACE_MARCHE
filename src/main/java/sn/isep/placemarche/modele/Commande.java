package sn.isep.placemarche.modele;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Commande {

    private int id;
    private Client client;
    private LocalDateTime dateCommande;
    private String statut;
    private BigDecimal montantTotal;
    private List<SousCommande> sousCommandes;

    public Commande(int id, Client client) {
        this.id = id;
        this.client = client;
        this.dateCommande = LocalDateTime.now();
        this.statut = "EN_ATTENTE";
        this.montantTotal = BigDecimal.ZERO;
        this.sousCommandes = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public Client getClient() {
        return client;
    }

    public LocalDateTime getDateCommande() {
        return dateCommande;
    }

    public String getStatut() {
        return statut;
    }

    public BigDecimal getMontantTotal() {
        return montantTotal;
    }

    public List<SousCommande> getSousCommandes() {
        return sousCommandes;
    }

    public void ajouterSousCommande(SousCommande sousCommande) {
        sousCommandes.add(sousCommande);
        recalculerMontantTotal();
    }

    private void recalculerMontantTotal() {
        montantTotal = BigDecimal.ZERO;

        for (SousCommande sousCommande : sousCommandes) {
            montantTotal = montantTotal.add(sousCommande.getMontantTotal());
        }
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}