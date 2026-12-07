package vehicules;

import clients.Client;
import interfaces.Maintenable;

/**
 * Moto de la flotte de location.
 * <p>
 * Une moto est caractérisée par sa cylindrée, qui détermine le permis requis.
 * Elle est assurable, réservable et nécessite un entretien tous les
 * {@link Maintenable#KM_ENTRE_ENTRETIENS} km.
 *
 * @author Theo Modicom
 * @version 1.0
 */
public class Moto extends Vehicule implements Maintenable {
    /** Cylindrée du moteur, en cm³. */
    private int cylindree;
    /** Kilométrage auquel le prochain entretien est prévu. */
    private int kmProchainEntretien = KM_ENTRE_ENTRETIENS;
    /** Montant de la franchise d'assurance, en euros. */
    private double franchise;
    /** Indique si une assurance a été souscrite. */
    private boolean assure = false;

    /**
     * Crée une moto.
     *
     * @param immat     immatriculation
     * @param marque    marque
     * @param modele    modèle
     * @param tarif     tarif journalier, en euros
     * @param cylindree cylindrée, en cm³
     */
    public Moto(String immat, String marque, String
            modele, double tarif, int cylindree) {
        super(immat, marque, modele, tarif);
        this.cylindree = cylindree;
    }

    /**
     * Indique si la conduite de cette moto nécessite un permis A2 ou A.
     *
     * @return {@code true} si la cylindrée dépasse 125 cm³
     */
    public boolean necessitePermisA2OuA() {
        return this.cylindree > 125;
    }

    /**
     * {@inheritDoc}
     *
     * @return {@code "Moto"}
     */
    @Override
    public String getCategorie() {
        return "Moto";
    }

    /**
     * Calcule le tarif de location : tarif journalier × nombre de jours.
     *
     * @param nbJours durée de la location, en jours
     * @return le montant de la location, en euros
     */
    @Override
    public double calculerTarifLocation(int nbJours){
        double total = tarifJournalier * nbJours;
        journaliser("location de " + nbJours + " jour(s) = " + total + " EUR");
        return total;
    }

    /**
     * Calcule la prime d'assurance : {@link #TAUX_BASE_ASSURANCE} × tarif journalier.
     *
     * @return le montant de la prime, en euros
     */
    @Override
    public double calculerPrimeAssurance() {
        return TAUX_BASE_ASSURANCE * tarifJournalier;
    }

    /** {@inheritDoc} */
    @Override
    public boolean estAssure() {
        return assure;
    }

    /**
     * Souscrit une assurance pour la moto et enregistre la franchise.
     *
     * @param montantFranchise montant de la franchise, en euros
     */
    @Override
    public void souscrireAssurance(double montantFranchise) {
        this.franchise = montantFranchise;
        this.assure = true;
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
     * Effectue l'entretien : la moto passe en maintenance, l'opération est
     * journalisée, le prochain entretien est replanifié dans
     * {@link #KM_ENTRE_ENTRETIENS} km, puis la moto redevient disponible.
     */
    @Override
    public void effectuerEntretien() {
        etat = EtatVehicule.EN_MAINTENANCE;
        journaliser("entretien effectué à " + kilometrage + " km");
        kmProchainEntretien = kilometrage + KM_ENTRE_ENTRETIENS;
        etat = EtatVehicule.DISPONIBLE;
    }

    /**
     * {@inheritDoc}
     *
     * @return {@code true} si la moto est dans l'état {@link EtatVehicule#DISPONIBLE}
     */
    @Override
    public boolean estDisponiblePourReservation() {
        return etat == EtatVehicule.DISPONIBLE;
    }

    /**
     * Réserve la moto : son état passe à {@link EtatVehicule#LOUE}.
     *
     * @param client     le client qui réserve
     * @param dureeJours durée de la réservation, en jours
     * @throws IllegalStateException si la moto n'est pas disponible
     */
    @Override
    public void reserver(Client client, int dureeJours) {
        if (!estDisponiblePourReservation()) {
            throw new IllegalStateException(
                    "Moto " + getCategorie() + " indisponible (état : " + etat + ")");
        }
        etat = EtatVehicule.LOUE;

    }

    /**
     * Libère la réservation : la moto redevient {@link EtatVehicule#DISPONIBLE}.
     */
    @Override
    public void libererReservation() {
        etat = EtatVehicule.DISPONIBLE;
    }
}
