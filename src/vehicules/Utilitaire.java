package vehicules;

import clients.Client;
import interfaces.Maintenable;

/**
 * Véhicule utilitaire de la flotte, destiné au transport de marchandises.
 * <p>
 * Un utilitaire est caractérisé par son volume de chargement et sa capacité
 * de charge maximale. Sa location inclut un forfait de 20 € en plus du tarif journalier.
 *
 * @author Theo Modicom
 * @version 1.0
 */
public class Utilitaire extends Vehicule implements Maintenable {
    /** Volume de chargement, en m³. */
    private double volumeChargement;
    /** Charge maximale transportable, en kg. */
    private double capaciteCharge;
    /** Kilométrage auquel le prochain entretien est prévu. */
    private int kmProchainEntretien;

    /**
     * Crée un véhicule utilitaire.
     *
     * @param immat    immatriculation
     * @param marque   marque
     * @param modele   modèle
     * @param tarif    tarif journalier, en euros
     * @param volume   volume de chargement, en m³
     * @param capacite capacité de charge, en kg
     */
    public Utilitaire(String immat, String marque, String
            modele, double tarif, double volume, double
                              capacite){
        super(immat,marque,modele,tarif);
        this.volumeChargement = volume;
        this.capaciteCharge = capacite;
    }

    /**
     * {@inheritDoc}
     *
     * @return {@code "Utilitaire"}
     */
    @Override
    public String getCategorie() {
        return "Utilitaire";
    }

    /**
     * Indique si l'utilitaire peut transporter une charge donnée.
     *
     * @param poidsKg poids de la charge, en kg
     * @return {@code true} si le poids ne dépasse pas la capacité de charge
     */
    public boolean peutTransporter(double poidsKg){
        return poidsKg <= capaciteCharge;
    }

    /**
     * Calcule le tarif de location : tarif journalier × nombre de jours + forfait de 20 €.
     *
     * @param nbJours durée de la location, en jours
     * @return le montant de la location, en euros
     */
    @Override
    public double calculerTarifLocation(int nbJours){
        double total = tarifJournalier * nbJours + 20;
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
     * Effectue l'entretien de l'utilitaire et journalise l'opération.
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
