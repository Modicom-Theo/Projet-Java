package interfaces;

/**
 * Contrat des éléments pouvant être couverts par une assurance.
 * <p>
 * Une classe implémentant cette interface sait calculer sa prime d'assurance,
 * indiquer si elle est assurée et permettre la souscription d'une assurance
 * avec un montant de franchise.
 *
 * @author Theo Modicom
 * @version 1.0
 */
public interface Assurable {
    /** Taux de base (3 %) appliqué au tarif journalier pour calculer la prime d'assurance. */
    double TAUX_BASE_ASSURANCE = 0.03;

    /**
     * Calcule le montant de la prime d'assurance.
     *
     * @return le montant de la prime d'assurance, en euros
     */
    double calculerPrimeAssurance();

    /**
     * Indique si l'élément est actuellement assuré.
     *
     * @return {@code true} si une assurance a été souscrite, {@code false} sinon
     */
    boolean estAssure();

    /**
     * Souscrit une assurance avec la franchise indiquée.
     *
     * @param montantFranchise montant de la franchise restant à la charge de l'assuré, en euros
     */
    void souscrireAssurance(double montantFranchise);
}
