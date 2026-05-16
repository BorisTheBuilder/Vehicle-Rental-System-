/*
 * Student Name: Boris Gueye
 * Lab Professor: Leanne Seaward
 * Due Date: 04/19/2026
 * Modified: 04/02/2026
 * Description: This code runs the program.
 */

import java.util.ArrayList;
import java.util.Scanner;
/**
 * Entry point for the CityRentals vehicle rental system.
 *
 * @author Boris Gueye
 */
public class Main {
    /**
     * Main method — runs the CityRentals menu loop.
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> rentalList = new ArrayList<>();
        double totalCost = 0;

        Car car         = new Car("Toyota", "Camry", 50, false);
        Car luxuryCar   = new Car("BMW", "5 Series", 90, true);
        Truck truck     = new Truck("Ford", "F-150", 70, 4);
        Truck bigTruck  = new Truck("Volvo", "VNX", 120, 8);

        int choice = 0;
        while (choice != 5) {
            System.out.println("\n===== CityRentals Menu =====");
            System.out.println("1. Rent Car");
            System.out.println("2. Rent Luxury Car");
            System.out.println("3. Rent Truck (<= 5 tons)");
            System.out.println("4. Rent Truck (> 5 tons)");
            System.out.println("5. Finish and Print Summary");
            System.out.print("Select an option: ");

            choice = scanner.nextInt();

            if (choice == 5) break;

            if (choice < 1 || choice > 5) {
                System.out.println("Invalid option. Please try again.");
                continue;
            }

            System.out.print("Enter rental days: ");
            int days = scanner.nextInt();
            System.out.print("Enter driver age: ");
            int age = scanner.nextInt();

            Vehicle selected;
            String label;
            switch (choice) {
                case 1: selected = car;      label = "Car Toyota Camry";          break;
                case 2: selected = luxuryCar; label = "Luxury Car BMW 5 Series";  break;
                case 3: selected = truck;    label = "Truck Ford F-150";          break;
                default: selected = bigTruck; label = "Truck Volvo VNX (8.0 tons)"; break;
            }

            try {
                double cost = RentalManager.processRental(selected, days, age);
                String entry = label + " - " + days + " days - $" + cost;
                rentalList.add(entry);
                totalCost += cost;
                System.out.println("Added to rental list!");
            } catch (InvalidRentalDaysException | UnderageDriverException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        System.out.println("\n===== Rental Summary =====");
        if (rentalList.isEmpty()) {
            System.out.println("No rentals were made.");
        } else {
            for (int i = 0; i < rentalList.size(); i++) {
                System.out.println((i + 1) + ". " + rentalList.get(i));
            }
            System.out.printf("Total Amount Due: $%.1f%n", totalCost);
        }
        System.out.println("Thank you for using CityRentals!");
        System.out.println("Program by Boris");

        scanner.close();
    }
}