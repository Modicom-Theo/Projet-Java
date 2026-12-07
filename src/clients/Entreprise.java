package clients;

/**
 * Client professionnel (entreprise) de l'agence.
 * <p>
 * Une entreprise bénéficie d'une remise de 10 % sur ses locations.
 *
 * @author Theo Modicom
 * @version 1.0
 */
public class Entreprise extends Client{
    /** Raison sociale de l'entreprise. */
    private String raisonSociale;
    /** Numéro SIRET de l'entreprise. */
    private String siret;

    /**
     * Crée un client entreprise.
     *
     * @param nom            nom du représentant
     * @param prenom         prénom du représentant
     * @param numeroPermis   numéro de permis du conducteur
     * @param telephone      numéro de téléphone
     * @param anneeNaissance année de naissance du représentant
     * @param raisonSociale  raison sociale de l'entreprise
     * @param siret          numéro SIRET de l'entreprise
     */
    public Entreprise(String nom, String prenom, String numeroPermis, String telephone,
                      int anneeNaissance, String raisonSociale, String siret) {
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        this.raisonSociale = raisonSociale;
        this.siret = siret;
    }

    /**
     * Retourne le taux de remise accordé aux entreprises.
     *
     * @return 0.10 (10 % de remise)
     */
    public double calculerRemise() {
        return 0.10;
    }
}
