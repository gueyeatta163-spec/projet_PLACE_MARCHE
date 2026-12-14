package sn.isep.placemarche.modele;

public class Vendeur extends Utilisateur {

    private String nomBoutique;
    private String adresseBoutique;
    private boolean approuve;

    public Vendeur(int id, String nom, String prenom, String email,
                   String motDePasse, String nomBoutique,
                   String adresseBoutique) {

        super(id, nom, prenom, email, motDePasse);

        this.nomBoutique = nomBoutique;
        this.adresseBoutique = adresseBoutique;
        this.approuve = false;
    }

    public String getNomBoutique() {
        return nomBoutique;
    }

    public String getAdresseBoutique() {
        return adresseBoutique;
    }

    public boolean isApprouve() {
        return approuve;
    }

    public void setNomBoutique(String nomBoutique) {
        this.nomBoutique = nomBoutique;
    }

    public void setAdresseBoutique(String adresseBoutique) {
        this.adresseBoutique = adresseBoutique;
    }

    public void setApprouve(boolean approuve) {
        this.approuve = approuve;
    }
}