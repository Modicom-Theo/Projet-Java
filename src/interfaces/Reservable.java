package interfaces;
import clients.Client;

/**
 * Contrat des éléments pouvant être réservés par un client.
 *
 * @author Theo Modicom
 * @version 1.0
 * @see clients.Client
 */
public interface Reservable {
    /**
     * Indique si l'élément peut actuellement être réservé.
     *
     * @return {@code true} si une réservation est possible, {@code false} sinon
     */
    boolean estDisponiblePourReservation();

    /**
     * Réserve l'élément pour un client pendant une durée donnée.
     *
     * @param client     le client qui effectue la réservation
     * @param dureeJours durée de la réservation, en jours
     */
    void reserver(Client client, int dureeJours);

    /**
     * Libère la réservation en cours et rend l'élément de nouveau disponible.
     */
    void libererReservation();
}
