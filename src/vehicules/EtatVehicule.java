package vehicules;

/**
 * États possibles d'un véhicule de la flotte.
 *
 * @author Theo Modicom
 * @version 1.0
 */
public enum EtatVehicule {
    /** Le véhicule est disponible à la location. */
    DISPONIBLE,
    /** Le véhicule est actuellement loué. */
    LOUE,
    /** Le véhicule est en cours d'entretien. */
    EN_MAINTENANCE
}
