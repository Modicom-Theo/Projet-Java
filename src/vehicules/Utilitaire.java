package vehicules;

public class Utilitaire extends Vehicule{
    private double volumeChargement;
    private double capaciteCharge;

    public Utilitaire(String immat, String marque, String
            modele, double tarif, double volume, double
                              capacite){
        super(immat,modele,marque,tarif);
        this.volumeChargement = volume;
        this.capaciteCharge = capacite;
    }
    public boolean peutTransporter(double poidsKg){
        return poidsKg <= capaciteCharge;
    }
}
