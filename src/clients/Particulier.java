package clients;

/**
 * Client particulier de l'agence.
 * <p>
 * Un particulier bénéficie d'une remise de 5 % sur ses locations.
 *
 * @author Theo Modicom
 * @version 1.0
 */
public class Particulier extends Client{
    /** {@code true} si le particulier est assuré depuis plus d'un an. */
    private boolean estAssurePlusUnAn;

    /**
     * Crée un client particulier.
     *
     * @param nom               nom du client
     * @param prenom            prénom du client
     * @param numeroPermis      numéro de permis de conduire
     * @param telephone         numéro de téléphone
     * @param anneeNaissance    année de naissance
     * @param estAssurePlusUnAn {@code true} si le client est assuré depuis plus d'un an
     */
    public Particulier(String nom, String prenom, String numeroPermis, String telephone,
                       int anneeNaissance, boolean estAssurePlusUnAn) {
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        this.estAssurePlusUnAn = estAssurePlusUnAn;
    }

    /**
     * Retourne le taux de remise accordé aux particuliers.
     *
     * @return 0.05 (5 % de remise)
     */
    public double calculerRemise() {
        return 0.05;
    }

}
