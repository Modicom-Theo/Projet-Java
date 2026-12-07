package vehicules;

import interfaces.Assurable;
import interfaces.Reservable;
import java.util.ArrayList;

/**
 * Classe abstraite représentant un véhicule de la flotte de l'agence de location.
 * <p>
 * Un véhicule est identifié de manière unique par son immatriculation. Il possède
 * une marque, un modèle, un kilométrage, un tarif journalier et un {@link EtatVehicule état}.
 * Chaque sous-classe concrète doit fournir sa catégorie et sa propre règle de calcul
 * du tarif de location.
 *
 * @author Theo Modicom
 * @version 1.0
 * @see Voiture
 * @see Utilitaire
 * @see Moto
 */
public abstract class Vehicule implements Assurable, Reservable {
    /** Immatriculation (identifiant unique), marque et modèle du véhicule. */
    protected String immatriculation, marque,modele;
    /** Kilométrage actuel du véhicule, en km. */
    protected int kilometrage;
    /** Tarif de location pour une journée, en euros. */
    protected double tarifJournalier;
    /** Nombre total de véhicules créés depuis le lancement du programme. */
    private static int compteurVehicules=0;
    /** Devise utilisée pour l'affichage des tarifs. */
    public static final String DEVISE = "EUR";
    /** État courant du véhicule (disponible par défaut). */
    protected EtatVehicule etat = EtatVehicule.DISPONIBLE;

    /**
     * Retourne l'immatriculation du véhicule.
     *
     * @return l'immatriculation
     */
    public String getImmatriculation(){return immatriculation;}
    private String getMarque(){return marque;}
    private String getModele(){return modele;}
    private int getcompteurVehicules(){return compteurVehicules;}

    /**
     * Retourne la catégorie du véhicule (ex. « Voiture », « Moto »).
     *
     * @return le libellé de la catégorie
     */
    public abstract String getCategorie();

    /**
     * Retourne l'état courant du véhicule.
     *
     * @return l'état du véhicule
     */
    public EtatVehicule getEtat(){return etat;}

    /**
     * Indique si le véhicule est disponible.
     *
     * @return {@code true} si l'état est {@link EtatVehicule#DISPONIBLE}
     */
    public boolean isDisponible(){return etat == EtatVehicule.DISPONIBLE;}

    /**
     * Modifie la marque du véhicule.
     *
     * @param m la nouvelle marque
     */
    public void setMarque(String m){marque = m;}

    /**
     * Modifie le modèle du véhicule.
     *
     * @param mo le nouveau modèle
     */
    public void setModele(String mo){modele = mo;}

    /**
     * Modifie le kilométrage du véhicule.
     *
     * @param kilometrage le nouveau kilométrage, en km
     * @throws IllegalArgumentException si le kilométrage est négatif
     */
    public void setKilometrage(int kilometrage){
        if (kilometrage < 0){
            throw new IllegalArgumentException(
                    "Le Kilometrage ne peut pas etre négatif : " + kilometrage
            );
        }
        this.kilometrage = kilometrage;
    }

    /**
     * Modifie le tarif journalier du véhicule.
     *
     * @param tarifJournalier le nouveau tarif journalier, en euros
     * @throws IllegalArgumentException si le tarif est négatif
     */
    public void setTarifJournalier(double tarifJournalier) {
        if (tarifJournalier < 0) {
            throw new IllegalArgumentException(
                    "Le tarif journalier ne peut pas etre négatif : " + tarifJournalier);
        }
        this.tarifJournalier = tarifJournalier;
    }

    /**
     * Modifie l'état du véhicule.
     *
     * @param etat le nouvel état
     * @throws IllegalArgumentException si l'état est {@code null}
     */
    public void setEtat(EtatVehicule etat){
        if (etat == null) {
            throw new IllegalArgumentException("L'état ne peut pas être null");
        }
        this.etat = etat;
    }

    /**
     * Retourne une représentation textuelle du véhicule
     * (immatriculation, marque, modèle, kilométrage, tarif et état).
     *
     * @return la description du véhicule
     */
    @Override
    public String toString() {
        return String.format("[%s] %s %s - %d km - %.2f %s/jour - %s",
                immatriculation, marque, modele, kilometrage, tarifJournalier, DEVISE, etat);
    }

    /**
     * Compare ce véhicule à un autre objet. Deux véhicules de même classe
     * sont égaux s'ils ont la même immatriculation.
     *
     * @param obj l'objet à comparer
     * @return {@code true} si les deux véhicules ont la même immatriculation
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Vehicule autre = (Vehicule) obj;
        return this.immatriculation.equals(autre.immatriculation);
    }

    /**
     * Constructeur par défaut : initialise un véhicule avec des valeurs
     * « N/A », un kilométrage et un tarif nuls, et l'état disponible.
     */
    public Vehicule(){
        System.out.println("Constructeur par défaut appelé");
        this.immatriculation = "N/A";
        this.marque = "N/A";
        this.modele = "N/A";
        this.kilometrage = 0;
        this.tarifJournalier = 0.0;
        this.etat = EtatVehicule.DISPONIBLE;
        compteurVehicules++;
    }

    /**
     * Constructeur d'initialisation. Le kilométrage est initialisé à 0
     * et l'état à {@link EtatVehicule#DISPONIBLE}.
     *
     * @param immatriculation immatriculation du véhicule
     * @param marque          marque du véhicule
     * @param modele          modèle du véhicule
     * @param tarifJournalier tarif de location journalier, en euros
     */
    public Vehicule(String immatriculation,String marque,String modele,double tarifJournalier){
        System.out.println("Constructeur d'initialisation appelé");
        this.immatriculation = immatriculation;
        this.marque = marque;
        this.modele = modele;
        this.tarifJournalier = tarifJournalier;
        this.kilometrage = 0;
        this.etat = EtatVehicule.DISPONIBLE;
        compteurVehicules++;
    }

    /**
     * Constructeur de copie. Si {@code v} est {@code null}, le véhicule est
     * initialisé avec les valeurs par défaut.
     *
     * @param v le véhicule à copier
     */
    protected Vehicule(Vehicule v){
        System.out.println("Constructeur de copie appelé");
        if (v != null) {
            this.immatriculation = v.immatriculation;
            this.marque = v.marque;
            this.modele = v.modele;
            this.kilometrage = v.kilometrage;
            this.tarifJournalier = v.tarifJournalier;
            this.etat = v.etat;
            compteurVehicules++;
        } else {
            this.immatriculation = "N/A";
            this.marque = "N/A";
            this.modele = "N/A";
            this.kilometrage = 0;
            this.tarifJournalier = 0.0;
            this.etat = EtatVehicule.DISPONIBLE;
            compteurVehicules++;
        }
    }

    /**
     * Fait rouler le véhicule : ajoute la distance parcourue au kilométrage.
     *
     * @param km distance parcourue, en km
     */
    public void rouler(int km){
        this.kilometrage += km;
    }

    /**
     * Affiche l'ensemble des informations du véhicule sur la sortie standard.
     */
    public void afficherInfos(){
        System.out.println("Vehicule{immatriculation='" + immatriculation
                + "', marque='" + marque
                + "', modele='" + modele
                + "', km=" + kilometrage
                + ", tarif=" + tarifJournalier
                + ", etat=" + etat + "}");
    }

    /**
     * Retourne le nombre total de véhicules créés.
     *
     * @return le nombre de véhicules instanciés
     */
    public static int getCompteurVehicules(){
        return compteurVehicules;
    }

    /**
     * Calcule le prix d'une location pour un nombre de jours donné,
     * selon les règles propres à la catégorie du véhicule.
     *
     * @param nbJours durée de la location, en jours
     * @return le montant de la location, en euros
     */
    public abstract double calculerTarifLocation(int nbJours);


    /**
     * Affiche un message de journalisation préfixé par la catégorie
     * et l'immatriculation du véhicule.
     *
     * @param action description de l'action à journaliser
     */
    protected void journaliser(String action){
        System.out.println("[LOG]" + this.getCategorie() + " " + this.immatriculation + " : " + action);
    }
}
