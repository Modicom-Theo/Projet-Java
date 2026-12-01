package test;
import java.util.Scanner;

import vehicules.*;

public class TestVehicules {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Vehicule v1 = new Vehicule();
        v1.afficherInfos();

        System.out.print("Saisir la marque : ");
        String marque = sc.nextLine();
        System.out.print("Saisir le modèle : ");
        String modele = sc.nextLine();

        Vehicule v2 = new Vehicule("AB-123-CD", marque, modele, 35.0);
        v2.afficherInfos();

        Vehicule v3 = new Vehicule(v2);
        v3.afficherInfos();

        System.out.print("Avant le trajet : ");
        v2.afficherInfos();
        v2.rouler(250);
        System.out.print("Après 250 km : ");
        v2.afficherInfos();

        System.out.print("Copie : ");
        v3.afficherInfos();

        System.out.print("Total de vehicules: " + Vehicule.getCompteurVehicules());

        Vehicule[] vehicules = {
                new Vehicule("AB-123-CD", "Renault", "laguna", 35.0),
                new Vehicule("AB-345-CD", "BMW", "M2", 45),
                new Vehicule("AB-456-CD", "Audi", "A2", 30)
        };

        for (Vehicule vehicule : vehicules) {
            System.out.println(vehicule);
        }

        Vehicule[] flotte = {
                new Voiture("AA-111-BB","Peugeot","308",45.0,5,"Essence",false),
                new Moto("AA-222-BB","Yamaha","MT-07",30.0,689),
                new Utilitaire("AA-333-BB","Renault","Master",60.0,12.0,1200),
                new VehiculeLuxe("AA-444-BB","Mercedes","Classe S",250.0,4,"Essence",true,
                        true, new String[]{"WiFi","Bar"})
        };
        for (Vehicule v : flotte) {
            System.out.println(v);
            if (v instanceof Moto) {
                Moto m = (Moto) v;
                System.out.println("Permis A2/A requis : " + m.necessitePermisA2OuA());
            }
        }

        sc.close();
    }
}