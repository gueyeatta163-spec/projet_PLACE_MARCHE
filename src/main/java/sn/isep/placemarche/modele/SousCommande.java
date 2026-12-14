package sn.isep.placemarche.modele;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class SousCommande {

    private int id;
    private Vendeur vendeur;
    private List<LignePanier> lignes;
    private BigDecimal montantTotal;
    private String statut;

    public SousCommande(int id, Vendeur vendeur) {
        this.id = id;
        this.vendeur = vendeur;
        this.lignes = new ArrayList<>();
        this.montantTotal = BigDecimal.ZERO;
        this.statut = "EN_ATTENTE";
    }

    public int getId() {
        return id;
    }

    public Vendeur getVendeur() {
        return vendeur;
    }

    public List<LignePanier> getLignes() {
        return lignes;
    }

    public BigDecimal getMontantTotal() {
        return montantTotal;
    }

    public String getStatut() {
        return statut;
    }

    public void ajouterLigne(LignePanier ligne) {
        lignes.add(ligne);
        recalculerMontantTotal();
    }

    private void recalculerMontantTotal() {
        montantTotal = BigDecimal.ZERO;

        for (LignePanier ligne : lignes) {
            montantTotal = montantTotal.add(ligne.getSousTotal());
        }
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}