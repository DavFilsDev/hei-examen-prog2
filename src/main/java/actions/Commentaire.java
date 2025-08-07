package actions;

import utilisateur.Utilisateur;

public class Commentaire {
    int identifiant;
    int derniereIdentifiant = identifiant++;
    Utilisateur commentateur;
    String contenue;
    int identifiant_publication_commentee;

    public Commentaire(Utilisateur commentateur, String contenue, int identifiant_publication_commentee) {
        this.identifiant = derniereIdentifiant ;
        this.commentateur = commentateur;
        this.contenue = contenue;
        this.identifiant_publication_commentee = identifiant_publication_commentee;
    }
}
