package test;

import clients.Client;
import location.AgenceLocation;
import vehicules.Vehicule;
import vehicules.Voiture;

/**
 * Programme de test de la classe {@link AgenceLocation} : ajout de véhicules et
 * de clients, locations, retours, statistiques et historique des clients.
 *
 * @author Theo Modicom
 * @version 1.0
 */
public class TestAgence {

    /**
     * Exécute le scénario de test de l'agence.
     *
     * @param args arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args) {

        AgenceLocation agence = new AgenceLocation();

        Vehicule clio = new Voiture("AA-123-AA", "Renault", "Clio", 45.0, 5, "Essence", false);
        Vehicule c3 = new Voiture("BB-456-BB", "Citroen", "C3", 40.0, 5, "Diesel", false);
        Vehicule tesla = new Voiture("CC-789-CC", "Tesla", "Model 3", 90.0, 5, "Electrique", true);

        agence.ajouterVehicule(clio);
        agence.ajouterVehicule(c3);
        agence.ajouterVehicule(tesla);

        Client alice = new Client("Martin", "Alice", "P-1001", "0601020304", 1995);
        Client bob = new Client("Durand", "Bob", "P-1002", "0605060708", 1988);

        agence.ajouterClient(alice);
        agence.ajouterClient(bob);

        System.out.println();
        agence.afficherFlotte();

        System.out.println();
        agence.afficherVehiculesDisponibles();

        System.out.println();
        agence.louerVehicule(alice, clio, 1, 3);
        agence.louerVehicule(bob, tesla, 2, 7);
        agence.louerVehicule(bob, clio, 3, 1);

        System.out.println();
        agence.afficherVehiculesDisponibles();

        System.out.println();
        agence.afficherStatistiques();

        System.out.println();
        agence.retournerVehicule("AA-123-AA");
        agence.retournerVehicule("CC-789-CC");

        System.out.println();
        agence.afficherStatistiques();

        System.out.println();
        agence.afficherHistoriqueClient("P-1001");
        agence.afficherHistoriqueClient("P-1002");
    }
}