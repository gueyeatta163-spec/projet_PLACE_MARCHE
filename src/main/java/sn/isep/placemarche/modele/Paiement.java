package sn.isep.placemarche.modele;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Paiement {

    private int id;
    private Commande commande;
    private BigDecimal montant;
    private String modePaiement;
    private String statut;
    private LocalDateTime datePaiement;

    public Paiement(int id, Commande commande,
                    BigDecimal montant, String modePaiement) {

        this.id = id;
        this.commande = commande;
        this.montant = montant;
        this.modePaiement = modePaiement;
        this.statut = "EN_ATTENTE";
        this.datePaiement = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public Commande getCommande() {
        return commande;
    }

    public BigDecimal getMontant() {
        return montant;
    }

    public String getModePaiement() {
        return modePaiement;
    }

    public String getStatut() {
        return statut;
    }

    public LocalDateTime getDatePaiement() {
        return datePaiement;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}