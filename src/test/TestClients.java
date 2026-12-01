package test;

import clients.Client;

public class TestClients {
    public static void main(String[] args){
        int anneeCourante= 2026;
        Client c1 =new Client("Theo","Modicom","B","0600000000",2006);
        c1.afficherInfos();
        System.out.println("Âge : " + c1.calculerAge(anneeCourante) + " ans");

        Client c2 = new Client(c1);
        System.out.println(c2);
        System.out.println("Âge : " + c2.calculerAge(anneeCourante) + " ans");

        System.out.println("Total de clients :"+ Client.getCompteurClients());

    }
}
