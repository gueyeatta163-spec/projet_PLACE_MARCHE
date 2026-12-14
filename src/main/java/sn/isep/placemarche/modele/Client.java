package sn.isep.placemarche.modele;

public class Client extends Utilisateur {

    private String adresse;
    private String telephone;

    public Client(int id, String nom, String prenom, String email,
                  String motDePasse, String adresse, String telephone) {

        super(id, nom, prenom, email, motDePasse);

        this.adresse = adresse;
        this.telephone = telephone;
    }

    public String getAdresse() {
        return adresse;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }
}