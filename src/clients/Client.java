package clients;

public class Client {
    private String nom,prenom,numeroPermis,telephone;
    private int anneeNaissance;

    private String getNom(){return nom;}
    private String getPrenom(){return prenom;}
    private String getNumeroPermis(){return numeroPermis;}
    private String getTelephone(){return telephone;}

    public void setNom(String n){nom=n;}
    
    public Client(){
        System.out.println("Constructeur par défaut appelé");
        this.nom = "N/A";
        this.prenom = "N/A";
        this.numeroPermis = "N/A";
        this.telephone = "N/A";
        this.anneeNaissance = 2000;
    }

    public Client(String nom,String prenom,String numeroPermis,String telephone,int anneeNaissance){
        System.out.println("Constructeur d'initialisation appelé");
        this.nom = nom;
        this.prenom = prenom;
        this.numeroPermis = numeroPermis;
        this.telephone = telephone;
        this.anneeNaissance = anneeNaissance;
    }
    public Client(Client c){
        System.out.println("Constructeur de copie appelé");
        if (c != null) {
            this.nom = c.nom;
            this.prenom = c.prenom;
            this.numeroPermis = c.numeroPermis;
            this.telephone = c.telephone;
            this.anneeNaissance = c.anneeNaissance;
        } else {
            this.nom = "N/A";
            this.prenom = "N/A";
            this.numeroPermis = "N/A";
            this.telephone = "N/A";
            this.anneeNaissance = 2000;
        }
    }
    public int calculerAge(int anneeCourante){
        return anneeCourante-anneeNaissance;
    }
    public void afficherInfos() {
        System.out.println("Client{nom='" + nom
                + "', prenom='" + prenom
                + "', numeroPermis='" + numeroPermis
                + "', telephone='" + telephone
                + "', anneeNaissance=" + anneeNaissance + "}");
    }
}
