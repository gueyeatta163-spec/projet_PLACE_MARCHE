package sn.isep.placemarche.modele;

import java.math.BigDecimal;

public class LignePanier {

    private Offre offre;
    private int quantite;
    private BigDecimal prixUnitaire;

    public LignePanier(Offre offre, int quantite) {
        if (offre == null) {
            throw new IllegalArgumentException("L'offre est obligatoire.");
        }

        if (quantite <= 0) {
            throw new IllegalArgumentException("La quantité doit être positive.");
        }

        if (offre.getStock() < quantite) {
            throw new IllegalArgumentException("Stock insuffisant.");
        }

        this.offre = offre;
        this.quantite = quantite;
        this.prixUnitaire = offre.getPrix();
    }

    public Offre getOffre() {
        return offre;
    }

    public int getQuantite() {
        return quantite;
    }

    public BigDecimal getPrixUnitaire() {
        return prixUnitaire;
    }

    public BigDecimal getSousTotal() {
        return prixUnitaire.multiply(BigDecimal.valueOf(quantite));
    }

    public void setQuantite(int quantite) {
        if (quantite <= 0) {
            throw new IllegalArgumentException("La quantité doit être positive.");
        }

        if (offre.getStock() < quantite) {
            throw new IllegalArgumentException("Stock insuffisant.");
        }

        this.quantite = quantite;
    }
}