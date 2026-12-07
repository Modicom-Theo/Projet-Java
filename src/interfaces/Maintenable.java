package interfaces;

/**
 * Contrat des éléments nécessitant un entretien périodique basé sur le kilométrage.
 *
 * @author Theo Modicom
 * @version 1.0
 */
public interface Maintenable {
    /** Nombre de kilomètres par défaut entre deux entretiens. */
    int KM_ENTRE_ENTRETIENS = 10000;

    /**
     * Planifie le prochain entretien à un kilométrage donné.
     *
     * @param kmProchainEntretien kilométrage à partir duquel l'entretien sera nécessaire
     */
    void planifierEntretien(int kmProchainEntretien);

    /**
     * Indique si un entretien est nécessaire.
     *
     * @return {@code true} si le kilométrage actuel a atteint ou dépassé
     *         le kilométrage du prochain entretien, {@code false} sinon
     */
    boolean necessiteEntretien();

    /**
     * Effectue l'entretien de l'élément.
     */
    void effectuerEntretien();
}
