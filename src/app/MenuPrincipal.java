package app;

import clients.Client;
import clients.Entreprise;
import clients.Particulier;
import location.AgenceLocation;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.Vehicule;
import vehicules.Voiture;

import java.util.Locale;
import java.util.Scanner;

/**
 * Point d'entrée de l'application AutoLoc Pro : menu interactif en console.
 * <p>
 * Le menu permet de gérer une {@link AgenceLocation} (ajout de véhicules et de
 * clients, locations, retours, entretiens, statistiques). Des données de
 * démonstration sont chargées au démarrage.
 *
 * @author Theo Modicom
 * @version 1.0
 */
public class MenuPrincipal {

    /** Scanner de lecture des saisies clavier (nombres décimaux au format US). */
    private static final Scanner sc = new Scanner(System.in).useLocale(Locale.US);
    /** Agence de location gérée par le menu. */
    private static final AgenceLocation agence = new AgenceLocation();

    /**
     * Lance l'application : charge les données de démonstration puis affiche
     * le menu en boucle jusqu'à ce que l'utilisateur choisisse de quitter (0).
     *
     * @param args arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        chargerDonneesDemo();

        int choix;
        do {
            afficherMenu();
            choix = lireEntier("Votre choix : ");
            System.out.println();

            switch (choix) {
                case 1:
                    ajouterVehicule();
                    break;
                case 2:
                    ajouterClient();
                    break;
                case 3:
                    louerVehicule();
                    break;
                case 4:
                    agence.retournerVehicule(lireTexte("Immatriculation : "));
                    break;
                case 5:
                    agence.afficherFlotte();
                    break;
                case 6:
                    agence.afficherVehiculesDisponibles();
                    break;
                case 7:
                    agence.afficherVehiculesAEntretenir();
                    break;
                case 8:
                    agence.effectuerEntretien(lireTexte("Immatriculation : "));
                    break;
                case 9:
                    agence.afficherStatistiques();
                    break;
                case 10:
                    agence.afficherCatalogueParCategorie();
                    break;
                case 0:
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Choix invalide, entrez un nombre entre 0 et 10.");
            }
            System.out.println();
        } while (choix != 0);

        sc.close();
    }

    /** Affiche les options du menu principal. */
    private static void afficherMenu() {
        System.out.println("========== AUTOLOC PRO ==========");
        System.out.println("1. Ajouter un véhicule");
        System.out.println("2. Ajouter un client");
        System.out.println("3. Louer un véhicule");
        System.out.println("4. Retourner un véhicule");
        System.out.println("5. Afficher la flotte complète");
        System.out.println("6. Afficher les véhicules disponibles");
        System.out.println("7. Afficher les véhicules à entretenir");
        System.out.println("8. Effectuer l'entretien d'un véhicule");
        System.out.println("9. Afficher les statistiques de l'agence");
        System.out.println("10. Afficher le catalogue par catégorie");
        System.out.println("0. Quitter");
    }

    /** Charge un jeu de données de démonstration : 5 véhicules et 2 clients. */
    private static void chargerDonneesDemo() {
        Voiture clio = new Voiture("AA-123-AA", "Renault", "Clio", 45.0, 5, "Essence", false);
        clio.planifierEntretien(15000);
        clio.rouler(18000);

        Voiture tesla = new Voiture("BB-456-BB", "Tesla", "Model 3", 90.0, 5, "Electrique", true);
        tesla.planifierEntretien(15000);

        Utilitaire master = new Utilitaire("CC-789-CC", "Renault", "Master", 80.0, 12.0, 1200.0);
        master.planifierEntretien(20000);

        Utilitaire kangoo = new Utilitaire("DD-012-DD", "Renault", "Kangoo", 55.0, 4.0, 650.0);
        kangoo.planifierEntretien(20000);

        Moto mt07 = new Moto("EE-345-EE", "Yamaha", "MT-07", 35.0, 689);

        agence.ajouterVehicule(clio);
        agence.ajouterVehicule(tesla);
        agence.ajouterVehicule(master);
        agence.ajouterVehicule(kangoo);
        agence.ajouterVehicule(mt07);

        agence.ajouterClient(new Particulier("Martin", "Alice", "P-1001", "0601020304", 1995, true));
        agence.ajouterClient(new Entreprise("Durand", "Bob", "P-1002", "0605060708", 1988,
                "Durand BTP", "12345678900012"));

        System.out.println();
        System.out.println("Données de démonstration chargées : 5 véhicules, 2 clients.");
        System.out.println();
    }

    /** Saisit les informations d'un véhicule (voiture, utilitaire ou moto) et l'ajoute à l'agence. */
    private static void ajouterVehicule() {
        System.out.println("Type : 1. Voiture  2. Utilitaire  3. Moto");
        int type = lireEntier("Votre choix : ");
        if (type < 1 || type > 3) {
            System.out.println("Type invalide.");
            return;
        }

        String immat = lireTexte("Immatriculation : ");
        String marque = lireTexte("Marque : ");
        String modele = lireTexte("Modèle : ");
        double tarif = lireDouble("Tarif journalier (ex : 45.5) : ");

        Vehicule v;
        switch (type) {
            case 1:
                int places = lireEntier("Nombre de places : ");
                String carburant = lireTexte("Carburant : ");
                boolean auto = lireEntier("Boîte automatique (1 = oui, 0 = non) : ") == 1;
                Voiture voiture = new Voiture(immat, marque, modele, tarif, places, carburant, auto);
                voiture.planifierEntretien(15000);
                v = voiture;
                break;
            case 2:
                double volume = lireDouble("Volume de chargement (m³) : ");
                double capacite = lireDouble("Capacité de charge (kg) : ");
                Utilitaire utilitaire = new Utilitaire(immat, marque, modele, tarif, volume, capacite);
                utilitaire.planifierEntretien(20000);
                v = utilitaire;
                break;
            default:
                int cylindree = lireEntier("Cylindrée (cm³) : ");
                v = new Moto(immat, marque, modele, tarif, cylindree);
        }

        if (agence.ajouterVehicule(v)) {
            System.out.println("Véhicule ajouté.");
        }
    }

    /** Saisit les informations d'un client (particulier ou entreprise) et l'ajoute à l'agence. */
    private static void ajouterClient() {
        System.out.println("Type : 1. Particulier  2. Entreprise");
        int type = lireEntier("Votre choix : ");
        if (type != 1 && type != 2) {
            System.out.println("Type invalide.");
            return;
        }

        String nom = lireTexte("Nom : ");
        String prenom = lireTexte("Prénom : ");
        String permis = lireTexte("Numéro de permis : ");
        String telephone = lireTexte("Téléphone : ");
        int annee = lireEntier("Année de naissance : ");

        Client c;
        if (type == 1) {
            boolean assure = lireEntier("Assuré depuis plus d'un an (1 = oui, 0 = non) : ") == 1;
            c = new Particulier(nom, prenom, permis, telephone, annee, assure);
        } else {
            String raisonSociale = lireTexte("Raison sociale : ");
            String siret = lireTexte("SIRET : ");
            c = new Entreprise(nom, prenom, permis, telephone, annee, raisonSociale, siret);
        }

        if (agence.ajouterClient(c)) {
            System.out.println("Client ajouté.");
        }
    }

    /** Saisit un client, un véhicule, un jour de début et une durée, puis enregistre la location. */
    private static void louerVehicule() {
        Client c = agence.rechercherClientParPermis(lireTexte("Numéro de permis du client : "));
        if (c == null) {
            System.out.println("Client introuvable.");
            return;
        }
        Vehicule v = agence.rechercherParImmatriculation(lireTexte("Immatriculation du véhicule : "));
        if (v == null) {
            System.out.println("Véhicule introuvable.");
            return;
        }
        int dateDebut = lireEntier("Jour de début : ");
        int duree = lireEntier("Durée (jours) : ");

        if (agence.louerVehicule(c, v, dateDebut, duree) != null) {
            System.out.println("Location enregistrée.");
        }
    }

    /**
     * Lit un entier au clavier, en redemandant la saisie tant qu'elle est invalide.
     *
     * @param message le message d'invite affiché
     * @return l'entier saisi
     */
    private static int lireEntier(String message) {
        System.out.print(message);
        while (!sc.hasNextInt()) {
            System.out.println("Saisie invalide, entrez un nombre entier.");
            sc.nextLine();
            System.out.print(message);
        }
        int valeur = sc.nextInt();
        sc.nextLine();
        return valeur;
    }

    /**
     * Lit un nombre décimal au clavier, en redemandant la saisie tant qu'elle est invalide.
     *
     * @param message le message d'invite affiché
     * @return le nombre saisi
     */
    private static double lireDouble(String message) {
        System.out.print(message);
        while (!sc.hasNextDouble()) {
            System.out.println("Saisie invalide, entrez un nombre (ex : 45.5).");
            sc.nextLine();
            System.out.print(message);
        }
        double valeur = sc.nextDouble();
        sc.nextLine();
        return valeur;
    }

    /**
     * Lit une ligne de texte non vide au clavier (espaces de début et de fin supprimés).
     *
     * @param message le message d'invite affiché
     * @return le texte saisi
     */
    private static String lireTexte(String message) {
        String texte;
        do {
            System.out.print(message);
            texte = sc.nextLine().trim();
        } while (texte.isEmpty());
        return texte;
    }
}