package utilisateur;

import actions.Commentaire;
import actions.Publication;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Utilisateur {
    int identifiant ;
    int derniereIdentifiant = identifiant++;
    String nom;
    String email;
    LocalDateTime date_de_creation;
    List<Publication> mesPublications = new ArrayList<>();
    List<Commentaire> mesCommentaires = new ArrayList<>();

    public Utilisateur(int identifiant, String nom, String email) {
        this.identifiant = derniereIdentifiant;
        this.nom = nom;
        this.email = email;
        this.date_de_creation = LocalDateTime.now();
    }

    public List<Publication> getMesPublications() {
        return mesPublications;
    }

    public List<Commentaire> getMesCommentaires() {
        return mesCommentaires;
    }

    public int getIdentifiant () {
        return identifiant;
    }

    public void creerPublication(String contenue, Utilisateur createurDeLaPublication) {
        Publication publication = new Publication(contenue, createurDeLaPublication);
        if (createurDeLaPublication.getIdentifiant() == this.identifiant) {
            mesPublications.add(publication);
        } else {
            System.out.println("Vous ne pouvez pas publier en tant que d'autre personne à par vous !!!");
        }

    }

    public void commenterPublication(String contenue, Utilisateur commentateur, int identifiant_publication_commentee) {
        Commentaire commentaire = new Commentaire(commentateur, contenue, identifiant_publication_commentee);
        if (commentateur.getIdentifiant() == this.identifiant) {
            mesCommentaires.add(commentaire);
        } else {
            System.out.println("Vous ne pouvez pas commenter en tant que d'autre personne à par vous !!!");
        }
    }
}


