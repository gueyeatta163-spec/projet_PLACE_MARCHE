package sn.isep.placemarche.modele;

import java.time.LocalDateTime;

public class Livraison {

    private int id;
    private SousCommande sousCommande;
    private String adresseLivraison;
    private String transporteur;
    private String numeroSuivi;
    private String statut;
    private LocalDateTime dateExpedition;

    public Livraison(int id, SousCommande sousCommande,
                     String adresseLivraison, String transporteur) {

        this.id = id;
        this.sousCommande = sousCommande;
        this.adresseLivraison = adresseLivraison;
        this.transporteur = transporteur;
        this.statut = "EN_PREPARATION";
    }

    public int getId() {
        return id;
    }

    public SousCommande getSousCommande() {
        return sousCommande;
    }

    public String getAdresseLivraison() {
        return adresseLivraison;
    }

    public String getTransporteur() {
        return transporteur;
    }

    public String getNumeroSuivi() {
        return numeroSuivi;
    }

    public String getStatut() {
        return statut;
    }

    public LocalDateTime getDateExpedition() {
        return dateExpedition;
    }

    public void setNumeroSuivi(String numeroSuivi) {
        this.numeroSuivi = numeroSuivi;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public void expedier() {
        this.statut = "EXPEDIEE";
        this.dateExpedition = LocalDateTime.now();
    }
}