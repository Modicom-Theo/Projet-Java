package vehicules;

public class Vehicule {
    protected String immatriculation, marque,modele;
    protected int kilometrage;
    protected double tarifJournalier;
    protected boolean disponible;
    private static int compteurVehicules=0;
    public static final String DEVISE = "EUR";

    private String getImmatriculation(){return immatriculation;}
    private String getMarque(){return marque;}
    private String getModele(){return modele;}
    private int getcompteurVehicules(){return compteurVehicules;}

    public void setMarque(String m){marque = m;}
    public void setModele(String mo){modele = mo;}
    public void setKilometrage(int kilometrage){
        if (kilometrage < 0){
            throw new IllegalArgumentException(
                    "Le Kilometrage ne peut pas etre négatif : " + kilometrage
            );
        }
        this.kilometrage = kilometrage;
    }
    public void setTarifJournalier(double tarifJournalier) {
        if (tarifJournalier < 0) {
            throw new IllegalArgumentException(
                    "Le tarif journalier ne peut pas etre négatif : " + tarifJournalier);
        }
        this.tarifJournalier = tarifJournalier;
    }
    public void setDisponible(boolean dispo){disponible = dispo;}

    @Override
    public String toString() {
        return String.format("[%s] %s %s - %d km - %.2f %s/jour - %s",
                immatriculation, marque, modele, kilometrage, tarifJournalier, DEVISE,
                disponible ? "DISPONIBLE" : "INDISPONIBLE");
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Vehicule autre = (Vehicule) obj;
        return this.immatriculation.equals(autre.immatriculation);
    }

    public Vehicule(){
        System.out.println("Constructeur par défaut appelé");
        this.immatriculation = "N/A";
        this.marque = "N/A";
        this.modele = "N/A";
        this.kilometrage = 0;
        this.tarifJournalier = 0.0;
        this.disponible = true;
        compteurVehicules++;
    }

    public Vehicule(String immatriculation,String marque,String modele,double tarifJournalier){
        System.out.println("Constructeur d'initialisation appelé");
        this.immatriculation = immatriculation;
        this.marque = marque;
        this.modele = modele;
        this.tarifJournalier = tarifJournalier;
        this.kilometrage = 0;
        this.disponible = true;
        compteurVehicules++;
    }
    public Vehicule(Vehicule v){
        System.out.println("Constructeur de copie appelé");
        if (v != null) {
            this.immatriculation = v.immatriculation;
            this.marque = v.marque;
            this.modele = v.modele;
            this.kilometrage = v.kilometrage;
            this.tarifJournalier = v.tarifJournalier;
            this.disponible = v.disponible;
            compteurVehicules++;
        } else {
            this.immatriculation = "N/A";
            this.marque = "N/A";
            this.modele = "N/A";
            this.kilometrage = 0;
            this.tarifJournalier = 0.0;
            this.disponible = true;
            compteurVehicules++;
        }
    }

    public void rouler(int km){
        this.kilometrage += km;
    }

    public void afficherInfos(){
        System.out.println("Vehicule{immatriculation='" + immatriculation
                + "', marque='" + marque
                + "', modele='" + modele
                + "', km=" + kilometrage
                + ", tarif=" + tarifJournalier
                + ", disponible=" + disponible + "}");
    }

    public static int getCompteurVehicules(){
        return compteurVehicules;
    }
}
