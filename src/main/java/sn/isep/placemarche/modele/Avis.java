package sn.isep.placemarche.modele;

import java.time.LocalDateTime;

public class Avis {

    private int id;
    private Client client;
    private Produit produit;
    private int note;
    private String commentaire;
    private LocalDateTime dateAvis;

    public Avis(int id, Client client, Produit produit,
                int note, String commentaire) {

        if (note < 1 || note > 5) {
            throw new IllegalArgumentException(
                "La note doit être comprise entre 1 et 5."
            );
        }

        this.id = id;
        this.client = client;
        this.produit = produit;
        this.note = note;
        this.commentaire = commentaire;
        this.dateAvis = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public Client getClient() {
        return client;
    }

    public Produit getProduit() {
        return produit;
    }

    public int getNote() {
        return note;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public LocalDateTime getDateAvis() {
        return dateAvis;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    public void setNote(int note) {
        if (note < 1 || note > 5) {
            throw new IllegalArgumentException(
                "La note doit être comprise entre 1 et 5."
            );
        }

        this.note = note;
    }
}