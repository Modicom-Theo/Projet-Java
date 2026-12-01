package clients;

public class Entreprise extends Client{
    private String raisonSociale;
    private String siret;

    public double calculerRemise() {
        return 0.10;
    }
}
