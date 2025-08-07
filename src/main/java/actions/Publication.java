package actions;

import utilisateur.Utilisateur;

public class Publication {
    int identifiant = 0 ;
    int derniereIdentifiant = identifiant++;
    Utilisateur createurDeLaPublication;
    String contenue;

    public Publication(String contenue, Utilisateur createurDeLaPublication) {
        this.identifiant = this.derniereIdentifiant;
        this.contenue = contenue;
        this.createurDeLaPublication = createurDeLaPublication;
    }

    public String getContenue() {
        return contenue;
    }
}
