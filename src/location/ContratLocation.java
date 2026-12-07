package location;

import clients.Client;
import vehicules.Vehicule;
import java.util.ArrayList;

/**
 * Contrat de location liant un client à un véhicule pour une durée donnée.
 * <p>
 * Le montant est calculé à la création du contrat : le montant brut est fourni
 * par {@link Vehicule#calculerTarifLocation(int)}, puis la remise du client
 * ({@link Client#calculerRemise()}, bornée entre 0 et 1) est appliquée.
 * Chaque contrat reçoit un numéro unique auto-incrémenté.
 *
 * @author Theo Modicom
 * @version 1.0
 */
public class ContratLocation {

    /** Nombre total de contrats créés, utilisé pour numéroter les contrats. */
    private static int compteurContrats = 0;

    /** Numéro unique du contrat. */
    private final int numero;
    /** Client ayant loué le véhicule. */
    private final Client client;
    /** Véhicule loué. */
    private final Vehicule vehicule;
    /** Jour de début de la location. */
    private final int dateDebut;
    /** Durée de la location, en jours. */
    private final int duree;
    /** Montant avant remise, en euros. */
    private final double montantBrut;
    /** Taux de remise appliqué (entre 0 et 1). */
    private final double tauxRemise;
    /** Montant final après remise, en euros. */
    private final double montant;
    /** {@code true} si le contrat est clôturé (véhicule rendu). */
    private boolean cloture;

    /**
     * Crée un contrat de location et calcule son montant.
     *
     * @param client    le client locataire
     * @param vehicule  le véhicule loué
     * @param dateDebut jour de début de la location
     * @param duree     durée de la location, en jours
     * @throws IllegalArgumentException si le client ou le véhicule est {@code null},
     *                                  ou si la durée n'est pas strictement positive
     */
    public ContratLocation(Client client, Vehicule vehicule, int dateDebut, int duree) {
        if (client == null || vehicule == null) {
            throw new IllegalArgumentException("Client et véhicule obligatoires.");
        }
        if (duree <= 0) {
            throw new IllegalArgumentException("La durée doit être strictement positive.");
        }
        this.numero = ++compteurContrats;
        this.client = client;
        this.vehicule = vehicule;
        this.dateDebut = dateDebut;
        this.duree = duree;
        this.cloture = false;

        this.montantBrut = vehicule.calculerTarifLocation(duree);

        double r = client.calculerRemise();
        if (r < 0) r = 0;
        if (r > 1) r = 1;
        this.tauxRemise = r;

        this.montant = montantBrut * (1 - tauxRemise);
    }

    /**
     * Retourne le numéro du contrat.
     *
     * @return le numéro unique du contrat
     */
    public int getNumero(){ return numero; }

    /**
     * Retourne le client locataire.
     *
     * @return le client
     */
    public Client getClient(){ return client; }

    /**
     * Retourne le véhicule loué.
     *
     * @return le véhicule
     */
    public Vehicule getVehicule(){ return vehicule; }

    /**
     * Retourne le jour de début de la location.
     *
     * @return le jour de début
     */
    public int getDateDebut(){ return dateDebut; }

    /**
     * Retourne la durée de la location.
     *
     * @return la durée, en jours
     */
    public int getDuree(){ return duree; }

    /**
     * Retourne le jour de fin de la location (début + durée).
     *
     * @return le jour de fin
     */
    public int getDateFin(){ return dateDebut + duree; }

    /**
     * Retourne le montant avant remise.
     *
     * @return le montant brut, en euros
     */
    public double getMontantBrut(){ return montantBrut; }

    /**
     * Retourne le taux de remise appliqué.
     *
     * @return le taux de remise, entre 0 et 1
     */
    public double getTauxRemise(){ return tauxRemise; }

    /**
     * Retourne le montant final à payer, remise déduite.
     *
     * @return le montant, en euros
     */
    public double getMontant(){ return montant; }

    /**
     * Indique si le contrat est clôturé.
     *
     * @return {@code true} si le véhicule a été rendu
     */
    public boolean estCloture(){ return cloture; }

    /**
     * Retourne le nombre total de contrats créés.
     *
     * @return le nombre de contrats
     */
    public static int getCompteurContrats(){ return compteurContrats; }

    /**
     * Clôture le contrat (à appeler lors du retour du véhicule).
     */
    public void cloturer() {
        cloture = true;
    }

    /**
     * Compare ce contrat à un autre objet. Deux contrats sont égaux
     * s'ils ont le même numéro.
     *
     * @param obj l'objet à comparer
     * @return {@code true} si les deux contrats ont le même numéro
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        return numero == ((ContratLocation) obj).numero;
    }

    /**
     * Retourne le code de hachage du contrat, basé sur son numéro.
     *
     * @return le code de hachage
     */
    @Override
    public int hashCode() {
        return Integer.hashCode(numero);
    }

    /**
     * Retourne une représentation textuelle du contrat : numéro, permis du client,
     * immatriculation, période, montant (et remise éventuelle) et statut.
     *
     * @return la description du contrat
     */
    @Override
    public String toString() {
        String remise = (tauxRemise > 0)
                ? String.format(" (brut %.2f €, remise %.0f %%)", montantBrut, tauxRemise * 100)
                : "";
        return String.format("Contrat n°%d | permis %s | %s | jour %d → %d (%d j) | %.2f €%s | %s",
                numero, client.getNumeroPermis(), vehicule.getImmatriculation(), dateDebut,
                getDateFin(), duree, montant, remise, cloture ? "CLÔTURÉ" : "EN COURS");
    }
}
