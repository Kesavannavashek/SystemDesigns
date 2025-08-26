import Entity.Taxi;
import Manager.TaxiManager;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TaxiManager taxiManager = new TaxiManager(5);
        Scanner sc = new Scanner(System.in);

        System.out.println("----------------WELCOME TO TAXI BOOKING SYSTEM------------------");

        while (true) {
            System.out.print("Enter your pickup point (A–F): ");
            Character pickUp = sc.next().toUpperCase().charAt(0);

            System.out.print("Enter your drop point (A–F): ");
            Character drop = sc.next().toUpperCase().charAt(0);

            System.out.print("Enter your pickup time (0–23): ");
            Integer pickUpTime = sc.nextInt();

            // Validation
            if (pickUp < 'A' || pickUp > 'F' || drop < 'A' || drop > 'F') {
                System.out.println("Invalid pickup or drop point. Try again.");
                continue;
            }
            if (pickUpTime < 0 || pickUpTime > 23) {
                System.out.println("Invalid time. Must be between 0 and 23.");
                continue;
            }

            System.out.print("Do you want to choose taxi manually (Y/N): ");
            char option = sc.next().toUpperCase().charAt(0);

            if (option == 'Y') {
                System.out.println("Available taxis:");
                ArrayList<Taxi> taxis =  taxiManager.ListBestTaxis(pickUp, drop, pickUpTime);
                if(taxis.isEmpty())continue;
                System.out.print("Enter your desired taxi ID: ");
                Integer taxiId = sc.nextInt();
                taxiManager.pickSpecificTaxi(taxiId, pickUp, drop, pickUpTime);
            } else {
                taxiManager.bookTaxi(pickUp, drop, pickUpTime);
            }
            taxiManager.printAllTaxiDetails();
            System.out.print("\nDo you want to make another booking? (Y/N): ");
            char again = sc.next().toUpperCase().charAt(0);
            if (again != 'Y') {
                break;
            }
        }

        System.out.println("\nThanks for using the Taxi Booking System!");
        sc.close();
    }

}
