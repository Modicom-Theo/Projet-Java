package clients;

import vehicules.Vehicule;
import java.util.ArrayList;

/**
 * Client de l'agence de location.
 * <p>
 * Un client est identifié de manière unique par son numéro de permis.
 * Cette classe sert de base aux clients {@link Particulier} et {@link Entreprise},
 * qui redéfinissent le taux de remise accordé.
 *
 * @author Theo Modicom
 * @version 1.0
 */
public class Client {
    /** Nom, prénom, numéro de permis (identifiant unique) et téléphone du client. */
    private String nom,prenom,numeroPermis,telephone;
    /** Année de naissance du client. */
    private int anneeNaissance;
    /** Nombre total de clients créés depuis le lancement du programme. */
    private static int compteurClients=0;

    private String getNom(){return nom;}
    private String getPrenom(){return prenom;}

    /**
     * Retourne le numéro de permis du client.
     *
     * @return le numéro de permis
     */
    public String getNumeroPermis(){return numeroPermis;}
    private String getTelephone(){return telephone;}
    private int getcomteurClients(){return compteurClients;}

    /**
     * Modifie le nom du client.
     *
     * @param n le nouveau nom
     */
    public void setNom(String n){nom=n;}

    /**
     * Constructeur par défaut : initialise un client avec des valeurs « N/A »
     * et l'année de naissance 2000.
     */
    public Client(){
        System.out.println("Constructeur par défaut appelé");
        this.nom = "N/A";
        this.prenom = "N/A";
        this.numeroPermis = "N/A";
        this.telephone = "N/A";
        this.anneeNaissance = 2000;
        compteurClients++;
    }

    /**
     * Constructeur d'initialisation.
     *
     * @param nom            nom du client
     * @param prenom         prénom du client
     * @param numeroPermis   numéro de permis de conduire
     * @param telephone      numéro de téléphone
     * @param anneeNaissance année de naissance
     */
    public Client(String nom,String prenom,String numeroPermis,String telephone,int anneeNaissance){
        System.out.println("Constructeur d'initialisation appelé");
        this.nom = nom;
        this.prenom = prenom;
        this.numeroPermis = numeroPermis;
        this.telephone = telephone;
        this.anneeNaissance = anneeNaissance;
        compteurClients++;
    }

    /**
     * Constructeur de copie. Si {@code c} est {@code null}, le client est
     * initialisé avec les valeurs par défaut.
     *
     * @param c le client à copier
     */
    public Client(Client c){
        System.out.println("Constructeur de copie appelé");
        if (c != null) {
            this.nom = c.nom;
            this.prenom = c.prenom;
            this.numeroPermis = c.numeroPermis;
            this.telephone = c.telephone;
            this.anneeNaissance = c.anneeNaissance;
            compteurClients++;
        } else {
            this.nom = "N/A";
            this.prenom = "N/A";
            this.numeroPermis = "N/A";
            this.telephone = "N/A";
            this.anneeNaissance = 2000;
            compteurClients++;
        }
    }

    /**
     * Retourne une représentation textuelle du client
     * (nom, prénom, permis, téléphone et année de naissance).
     *
     * @return la description du client
     */
    @Override
    public String toString() {
        return String.format("%s %s %s - %s - %d",
                nom, prenom, numeroPermis, telephone, anneeNaissance);
    }

    /**
     * Compare ce client à un autre objet. Deux clients de même classe
     * sont égaux s'ils ont le même numéro de permis.
     *
     * @param obj l'objet à comparer
     * @return {@code true} si les deux clients ont le même numéro de permis
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Client autre = (Client) obj;
        return this.numeroPermis.equals(autre.numeroPermis);
    }

    /**
     * Retourne le taux de remise accordé au client sur ses locations.
     *
     * @return le taux de remise, entre 0 et 1 (0 pour un client standard)
     */
    public double calculerRemise() {
        return 0.0;
    }

    /**
     * Calcule l'âge du client pour une année donnée.
     *
     * @param anneeCourante l'année de référence
     * @return l'âge du client, en années
     */
    public int calculerAge(int anneeCourante){
        return anneeCourante-anneeNaissance;
    }

    /**
     * Affiche l'ensemble des informations du client sur la sortie standard.
     */
    public void afficherInfos() {
        System.out.println("Client{nom='" + nom
                + "', prenom='" + prenom
                + "', numeroPermis='" + numeroPermis
                + "', telephone='" + telephone
                + "', anneeNaissance=" + anneeNaissance + "}");
    }

    /**
     * Retourne le nombre total de clients créés.
     *
     * @return le nombre de clients instanciés
     */
    public static int getCompteurClients(){
        return compteurClients;
    }
}
