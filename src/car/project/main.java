/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package car.project;

import java.util.Scanner;

/**
 * Main class implements the command-line interface (CLI)
 * for the Vehicle Rental Management System.
 * It contains the main menu, agent menu, and client menu,
 * and handles all user input with basic error handling.
 */
public class main {

    // Single shared RentalManagement object for the whole session
    private static RentalManagement rental = new RentalManagement();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean exit = false;

        while (!exit) {
            System.out.println("\n=== Welcome to Vehicle Rental System ===");
            System.out.println("Select your role:");
            System.out.println("1. Agent");
            System.out.println("2. Client");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = readInt();
            switch (choice) {
                case 1:
                    agentMenu();
                    break;
                case 2:
                    clientMenu();
                    break;
                case 3:
                    exit = true;
                    System.out.println("Thank you for using the Vehicle Rental System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1, 2, or 3.");
            }
        }
        scanner.close();
    }

    // ================= AGENT MENU =================
    private static void agentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Agent ---");
            System.out.println("1. Add a New Vehicle");
            System.out.println("2. Display Available Vehicles");
            System.out.println("3. Search for a Vehicle");
            System.out.println("4. Rent a Vehicle");
            System.out.println("5. Return a Vehicle");
            System.out.println("6. Back to Main Menu");
            System.out.print("Enter your choice: ");

            int choice = readInt();
            switch (choice) {
                case 1:
                    addVehicle();
                    break;
                case 2:
                    rental.displayAvailableVehicles();
                    break;
                case 3:
                    searchVehicleMenu();
                    break;
                case 4:
                    rentVehicle();
                    break;
                case 5:
                    returnVehicle();
                    break;
                case 6:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1-6.");
            }
        }
    }

    // ================= CLIENT MENU =================
    private static void clientMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Client ---");
            System.out.println("1. Search for a Vehicle by name");
            System.out.println("2. Search for a Vehicle by brand");
            System.out.println("3. Back to Main Menu");
            System.out.print("Enter your choice: ");

            int choice = readInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter vehicle name: ");
                    rental.searchByName(scanner.nextLine().trim());
                    break;
                case 2:
                    System.out.print("Enter vehicle brand: ");
                    rental.searchByBrand(scanner.nextLine().trim());
                    break;
                case 3:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1-3.");
            }
        }
    }

    // ================= HELPER METHODS =================

    /**
     * Reads an integer from the user with basic error handling.
     * Re-prompts until a valid integer is entered.
     */
    private static int readInt() {
        while (true) {
            try {
                String line = scanner.nextLine().trim();
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
    }

    /**
     * Reads a double from the user with basic error handling.
     */
    private static double readDouble() {
        while (true) {
            try {
                String line = scanner.nextLine().trim();
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number: ");
            }
        }
    }

    /**
     * Reads a yes/no answer from the user and returns true for 'y'/'yes'.
     */
    private static boolean readYesNo() {
        while (true) {
            String line = scanner.nextLine().trim().toLowerCase();
            if (line.equals("y") || line.equals("yes")) return true;
            if (line.equals("n") || line.equals("no")) return false;
            System.out.print("Please enter y or n: ");
        }
    }

    /**
     * Collects data from the agent and adds a new vehicle to the fleet.
     */
    private static void addVehicle() {
        System.out.print("Enter vehicle name (model): ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter vehicle brand: ");
        String brand = scanner.nextLine().trim();

        // Basic validation: name and brand must not be empty
        if (name.isEmpty() || brand.isEmpty()) {
            System.out.println("Error: name and brand cannot be empty.");
            return;
        }

        Vehicle v = new Vehicle(name, brand);

        System.out.print("Enter manufacturing year: ");
        v.setYear(readInt());

        System.out.print("Enter daily rate: ");
        v.setDailyRate(readDouble());

        System.out.print("Is insurance included? (y/n): ");
        v.setInsuranceIncluded(readYesNo());

        if (rental.addVehicle(v)) {
            System.out.println("Vehicle added successfully.");
        } else {
            System.out.println("Error: could not add vehicle.");
        }
    }

    /**
     * Sub-menu for searching by name or brand within the agent menu.
     */
    private static void searchVehicleMenu() {
        System.out.println("Search by:");
        System.out.println("1. Name");
        System.out.println("2. Brand");
        System.out.print("Enter your choice: ");
        int choice = readInt();
        if (choice == 1) {
            System.out.print("Enter vehicle name: ");
            rental.searchByName(scanner.nextLine().trim());
        } else if (choice == 2) {
            System.out.print("Enter vehicle brand: ");
            rental.searchByBrand(scanner.nextLine().trim());
        } else {
            System.out.println("Invalid choice.");
        }
    }

    /**
     * Prompts for a vehicle's name and brand and rents it.
     */
    private static void rentVehicle() {
        System.out.print("Enter vehicle name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter vehicle brand: ");
        String brand = scanner.nextLine().trim();
        System.out.println(rental.rentVehicle(name, brand));
    }

    /**
     * Prompts for a vehicle's name and brand and returns it.
     */
    private static void returnVehicle() {
        System.out.print("Enter vehicle name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter vehicle brand: ");
        String brand = scanner.nextLine().trim();
        System.out.println(rental.returnVehicle(name, brand));
    }
}