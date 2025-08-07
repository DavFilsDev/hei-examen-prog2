package utilisateur;

import actions.Commentaire;
import actions.Publication;

import java.util.Date;

public class Administrateur extends Utilisateur {
    public Administrateur(int identifiant, String nom, String email) {
        super(identifiant, nom, email);
    }

    public void supprimerPublication(Publication publication) {

    }

    public void supprimerCommentaire(Commentaire commentaire) {

    }

    public void supprimerUtilisateur(Utilisateur utilisateur) {

    }
}
