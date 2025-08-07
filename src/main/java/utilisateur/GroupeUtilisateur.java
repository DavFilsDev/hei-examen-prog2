package utilisateur;

import actions.Commentaire;
import actions.Publication;

import java.util.ArrayList;
import java.util.List;

public class GroupeUtilisateur {
    String nom;
    Utilisateur administrateur;
    List<Utilisateur> listeUtilisateur = new ArrayList<>();
    List<Publication> listePublication = new ArrayList<>();
    List<Commentaire> listeCommentaire = new ArrayList<>();

    public GroupeUtilisateur(String nom, Utilisateur administrateur, List<Utilisateur> listeUtilisateur, List<Publication> listePublication, List<Commentaire> listeCommentaire) {
        this.nom = nom;
        this.administrateur = administrateur;
        this.listeUtilisateur = listeUtilisateur;
        this.listePublication = listePublication;
        this.listeCommentaire = listeCommentaire;
    }

    public List<Publication> recherchePublication(String mot_cle){
        List<Publication> resultat = new ArrayList<>();

        for (Publication pub : listePublication) {
            if(pub.getContenue().contains(mot_cle)){
                resultat.add(pub);
            }
        }
        return resultat;
    }

    public boolean estIlMembre(Utilisateur utilisateurAVerifie) {
        for (Utilisateur utilisateur : listeUtilisateur) {
            if (utilisateurAVerifie.getIdentifiant().equals(utilisateur.getIdentifiant())) {
                return true;
            }
        }
        return false;
    }
    public int Compte_Utilisateur() {
        return listeUtilisateur.size();
    }

}
