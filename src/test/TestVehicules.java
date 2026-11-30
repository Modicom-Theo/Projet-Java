package test;
import java.util.Scanner;
import vehicules.Vehicule;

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

        sc.close();
    }
}