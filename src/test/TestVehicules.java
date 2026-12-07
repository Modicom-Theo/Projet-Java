package test;
import java.util.Scanner;

import interfaces.Maintenable;
import vehicules.*;

/**
 * Programme de test des véhicules : création de voitures, motos et utilitaires,
 * planification des entretiens et détection des véhicules à entretenir.
 *
 * @author Theo Modicom
 * @version 1.0
 */
public class TestVehicules {
    /**
     * Exécute le scénario de test des véhicules.
     *
     * @param args arguments de la ligne de commande (non utilisés)
     */
    static void main(String[] args) {
        //Vehicule v = new Vehicule("AB-123-CD", "Renault", "Clio", 45.0); //erreur Vehicule' is abstract; cannot be instantiated.
        //Scanner sc = new Scanner(System.in);
        //Vehicule v1 = new Vehicule();
        //v1.afficherInfos();

        //System.out.print("Saisir la marque : ");
        //String marque = sc.nextLine();
        //System.out.print("Saisir le modèle : ");
        //String modele = sc.nextLine();

        //Vehicule v2 = new Vehicule("AB-123-CD", marque, modele, 35.0);
        //v2.afficherInfos();

        //Vehicule v3 = new Vehicule(v2);
        //v3.afficherInfos();

        //System.out.print("Avant le trajet : ");
        //v2.afficherInfos();
        //v2.rouler(250);
        //System.out.print("Après 250 km : ");
        //v2.afficherInfos();

        //System.out.print("Copie : ");
        //v3.afficherInfos();

        //System.out.print("Total de vehicules: " + Vehicule.getCompteurVehicules());

        //Vehicule[] vehicules = {
        //        new Vehicule("AB-123-CD", "Renault", "laguna", 35.0),
        //        new Vehicule("AB-345-CD", "BMW", "M2", 45),
        //        new Vehicule("AB-456-CD", "Audi", "A2", 30)
        //};

        //for (Vehicule vehicule : vehicules) {
        //    System.out.println(vehicule);
        //}

        //Vehicule[] flotte = {
        //        new Voiture("AA-111-BB","Peugeot","308",45.0,5,"Essence",false),
        //        new Moto("AA-222-BB","Yamaha","MT-07",30.0,689),
        //        new Utilitaire("AA-333-BB","Renault","Master",60.0,12.0,1200),
        //        new VehiculeLuxe("AA-444-BB","Mercedes","Classe S",250.0,4,"Essence",true,
        //                true, new String[]{"WiFi","Bar"})
        //};
        //for (Vehicule v : flotte) {
        //    System.out.println(v);
        //    if (v instanceof Moto) {
        //        Moto m = (Moto) v;
        //        System.out.println("Permis A2/A requis : " + m.necessitePermisA2OuA());
        //    }
        //}

        //Voiture v1 = new Voiture("AB-123-CD", "Renault", "Clio", 45.0, 5, "Essence", false);
        //Voiture v2 = new Voiture("AB-123-CD", "Peugeot", "208", 50.0, 5, "Diesel", true);
        //System.out.println("v1.equals(v2) : " + v1.equals(v2)); // true
        //sc.close();

        Voiture v1 = new Voiture("AB-123-CD", "Renault", "Clio", 45.0, 5, "Essence", false);
        Moto m1 = new Moto("IJ-789-KL", "Yamaha", "MT-07", 60.0, 689);
        Utilitaire u1 = new Utilitaire("MN-012-OP", "Renault", "Master", 80.0, 12.0, 1500);

        Vehicule[] vehicules = {v1, m1, u1};

        v1.planifierEntretien(15000);
        m1.planifierEntretien(6000);
        u1.planifierEntretien(20000);

        v1.rouler(16000);
        m1.rouler(3000);
        u1.rouler(25000);


        System.out.println("Véhicules à entretenir :");
        for (Vehicule v : vehicules) {
            if (v instanceof Maintenable m && m.necessiteEntretien()) {
                System.out.println("  " + v);
            }
        }
    }
}