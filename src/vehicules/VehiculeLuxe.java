package vehicules;

/**
 * Voiture haut de gamme, pouvant inclure un chauffeur et des options.
 * <p>
 * Le tarif de location est celui d'une {@link Voiture} majoré de 50 %,
 * auquel s'ajoutent 80 € par jour si un chauffeur est inclus.
 *
 * @author Theo Modicom
 * @version 1.0
 */
public class VehiculeLuxe extends Voiture{
    /** {@code true} si un chauffeur est inclus dans la location. */
    private boolean chauffeurInclus;
    /** Liste des options du véhicule (WiFi, bar...). */
    private String[] options;

    /**
     * Crée un véhicule de luxe.
     *
     * @param immat     immatriculation
     * @param marque    marque
     * @param modele    modèle
     * @param tarif     tarif journalier, en euros
     * @param places    nombre de places
     * @param carburant type de carburant
     * @param auto      {@code true} pour une boîte automatique
     * @param chauffeur {@code true} si un chauffeur est inclus
     * @param options   options proposées avec le véhicule
     */
    public VehiculeLuxe(String immat, String marque, String
                                modele, double tarif, int places, String carburant,
                        boolean auto, boolean chauffeur, String[]
            options){
        super(immat, marque, modele, tarif, places, carburant, auto);
        this.chauffeurInclus = chauffeur;
        this.options = options;
    }

    /**
     * {@inheritDoc}
     *
     * @return {@code "VehiculeLuxe"}
     */
    @Override
    public String getCategorie() {
        return "VehiculeLuxe";
    }

    /**
     * Calcule le tarif de location : tarif d'une voiture × 1,5,
     * plus 80 € par jour si un chauffeur est inclus.
     *
     * @param nbJours durée de la location, en jours
     * @return le montant de la location, en euros
     */
    @Override
    public double calculerTarifLocation(int nbJours) {
        double total = super.calculerTarifLocation(nbJours) * 1.5;
        if (chauffeurInclus) {
            total += 80 * nbJours;
        }
        journaliser("location de " + nbJours + " jour(s) = " + total + " EUR");
        return total;
    }
}
