package vehicules;

import clients.Client;
import interfaces.Maintenable;

/**
 * Voiture de tourisme de la flotte de location.
 * <p>
 * Une voiture est caractérisée par son nombre de places, son type de carburant
 * et son type de boîte de vitesses. Une remise de 10 % est appliquée pour
 * toute location d'au moins 7 jours.
 *
 * @author Theo Modicom
 * @version 1.0
 * @see VehiculeLuxe
 */
public class Voiture extends Vehicule implements Maintenable {
    /** Nombre de places assises. */
    private int nombrePlaces;
    /** Type de carburant (Essence, Diesel, Electrique...). */
    private String typeCarburant;
    /** {@code true} si la voiture possède une boîte automatique. */
    private boolean boiteAutomatique;
    /** Kilométrage auquel le prochain entretien est prévu. */
    private int kmProchainEntretien;

    /**
     * Crée une voiture.
     *
     * @param immat     immatriculation
     * @param marque    marque
     * @param modele    modèle
     * @param tarif     tarif journalier, en euros
     * @param places    nombre de places
     * @param carburant type de carburant
     * @param auto      {@code true} pour une boîte automatique
     */
    public Voiture(String immat, String marque, String
                           modele, double tarif, int places, String carburant,
                   boolean auto){
        super(immat, marque, modele, tarif);
        this.nombrePlaces = places;
        this.typeCarburant = carburant;
        this.boiteAutomatique = auto;
    }

    /**
     * Retourne une représentation textuelle de la voiture, complétée par
     * le nombre de places, le carburant et le type de boîte.
     *
     * @return la description de la voiture
     */
    @Override
    public String toString() {
        return String.format("[%s] %s %s - %d km - %.2f %s/jour - %s - %d %s %b",
                immatriculation, marque, modele, kilometrage, tarifJournalier, DEVISE,
                etat,nombrePlaces ,typeCarburant ,boiteAutomatique);
    }

    /**
     * {@inheritDoc}
     *
     * @return {@code "Voiture"}
     */
    @Override
    public String getCategorie() {
        return "Voiture";
    }

    /**
     * Calcule le tarif de location : tarif journalier × nombre de jours,
     * avec une remise de 10 % à partir de 7 jours.
     *
     * @param nbJours durée de la location, en jours
     * @return le montant de la location, en euros
     */
    @Override
    public double calculerTarifLocation(int nbJours){
        double total = tarifJournalier * nbJours;
        if (nbJours >= 7) {
            total *= 0.9;
        }
        journaliser("location de " + nbJours + " jour(s) = " + total + " EUR");
        return total;
    }

    /**
     * {@inheritDoc}
     * <p>Non implémenté pour l'instant : retourne toujours 0.
     */
    @Override
    public double calculerPrimeAssurance() {
        return 0;
    }

    /**
     * {@inheritDoc}
     * <p>Non implémenté pour l'instant : retourne toujours {@code false}.
     */
    @Override
    public boolean estAssure() {
        return false;
    }

    /**
     * {@inheritDoc}
     * <p>Non implémenté pour l'instant : sans effet.
     */
    @Override
    public void souscrireAssurance(double montantFranchise) {

    }

    /** {@inheritDoc} */
    @Override
    public void planifierEntretien(int kmProchainEntretien) {
        this.kmProchainEntretien = kmProchainEntretien;
    }

    /** {@inheritDoc} */
    @Override
    public boolean necessiteEntretien() {
        return kilometrage >= kmProchainEntretien;
    }

    /**
     * Effectue l'entretien de la voiture et journalise l'opération.
     */
    @Override
    public void effectuerEntretien() {
        journaliser("entretien effectué à " + kilometrage + " km");
    }

    /**
     * {@inheritDoc}
     * <p>Non implémenté pour l'instant : retourne toujours {@code false}.
     */
    @Override
    public boolean estDisponiblePourReservation() {
        return false;
    }

    /**
     * {@inheritDoc}
     * <p>Non implémenté pour l'instant : sans effet.
     */
    @Override
    public void reserver(Client client, int dureeJours) {

    }

    /**
     * {@inheritDoc}
     * <p>Non implémenté pour l'instant : sans effet.
     */
    @Override
    public void libererReservation() {

    }
}
