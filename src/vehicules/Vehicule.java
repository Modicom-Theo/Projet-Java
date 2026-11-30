package vehicules;

public class Vehicule {
    private String immatriculation, marque,modele;
    private int kilometrage;
    private double tarifJournalier;
    private boolean disponible;

    private String getImmatriculation(){return immatriculation;}
    private String getMarque(){return marque;}
    private String getModele(){return modele;}

    public void setMarque(String m){marque = m;}
    public void setModele(String mo){modele = mo;}
    public void setKilometrage(int km){kilometrage=km;}
    public void setTarifJournalier(double TJ){tarifJournalier=TJ;}
    public void setDisponible(boolean dispo){disponible = dispo;}


    public Vehicule(){
        System.out.println("Constructeur par défaut appelé");
        this.immatriculation = "N/A";
        this.marque = "N/A";
        this.modele = "N/A";
        this.kilometrage = 0;
        this.tarifJournalier = 0.0;
        this.disponible = true;
    }

    public Vehicule(String immatriculation,String marque,String modele,double tarifJournalier){
        System.out.println("Constructeur d'initialisation appelé");
        this.immatriculation = immatriculation;
        this.marque = marque;
        this.modele = modele;
        this.tarifJournalier = tarifJournalier;
        this.kilometrage = 0;
        this.disponible = true;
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
        } else {
            this.immatriculation = "N/A";
            this.marque = "N/A";
            this.modele = "N/A";
            this.kilometrage = 0;
            this.tarifJournalier = 0.0;
            this.disponible = true;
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
}
