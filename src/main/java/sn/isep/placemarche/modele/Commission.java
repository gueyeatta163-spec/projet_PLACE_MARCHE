package sn.isep.placemarche.modele;

import java.math.BigDecimal;

public class Commission {

    private int id;
    private SousCommande sousCommande;
    private BigDecimal taux;
    private BigDecimal montant;

    public Commission(int id, SousCommande sousCommande, BigDecimal taux) {

        if (sousCommande == null) {
            throw new IllegalArgumentException("La sous-commande est obligatoire.");
        }

        if (taux == null || taux.compareTo(BigDecimal.ZERO) < 0
                || taux.compareTo(BigDecimal.ONE) > 0) {
            throw new IllegalArgumentException("Le taux doit être compris entre 0 et 1.");
        }

        this.id = id;
        this.sousCommande = sousCommande;
        this.taux = taux;
        calculerMontant();
    }

    public int getId() {
        return id;
    }

    public SousCommande getSousCommande() {
        return sousCommande;
    }

    public BigDecimal getTaux() {
        return taux;
    }

    public BigDecimal getMontant() {
        return montant;
    }

    public void calculerMontant() {
        montant = sousCommande.getMontantTotal().multiply(taux);
    }
}