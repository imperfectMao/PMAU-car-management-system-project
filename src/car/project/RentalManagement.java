/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package car.project;

import java.util.ArrayList;

/**
 * RentalManagement class manages the agency's collection of vehicles.
 * It provides methods to add, display, search, rent, and return vehicles.
 */
public class RentalManagement {

    // ArrayList used as a dynamic collection of vehicles in the fleet
    private ArrayList<Vehicle> fleet;

    
    public RentalManagement() {
        fleet = new ArrayList<>();

        // ----- Sample data -----
        Vehicle v1 = new Vehicle("Camry", "Toyota");
        v1.setYear(2020);
        v1.setDailyRate(55.0);
        v1.setInsuranceIncluded(true);

        Vehicle v2 = new Vehicle("Taurus", "Ford");
        v2.setYear(2019);
        v2.setDailyRate(45.0);
        v2.setInsuranceIncluded(false);

        Vehicle v3 = new Vehicle("Accord", "Honda");
        v3.setYear(2021);
        v3.setDailyRate(60.0);
        v3.setInsuranceIncluded(true);

        fleet.add(v1);
        fleet.add(v2);
        fleet.add(v3);
    }

    /**
     * Adds a new vehicle to the fleet.
     * Returns true if added successfully, false otherwise.
     */
    public boolean addVehicle(Vehicle vehicle) {
        if (vehicle == null) {
            return false;
        }
        fleet.add(vehicle);
        return true;
    }

    /**
     * Displays all vehicles that are currently available (available == true).
     * If none are available, prints a message.
     */
    public void displayAvailableVehicles() {
        System.out.println("\n--- Available Vehicles ---");
        boolean found = false;
        for (Vehicle v : fleet) {
            if (v.isAvailable()) {
                System.out.println(v);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No vehicles are currently available.");
        }
    }

    /**
     * Rents a vehicle by name and brand.
     * If the vehicle exists and is available, its status is set to false.
     * Returns a message describing the result.
     */
    public String rentVehicle(String name, String brand) {
        Vehicle v = findVehicle(name, brand);
        if (v == null) {
            return "Vehicle not found.";
        }
        if (!v.isAvailable()) {
            return "Vehicle is currently rented and not available.";
        }
        v.setAvailable(false);
        return "You have successfully rented the " + v.getBrand() + " " + v.getName() + ".";
    }

    /**
     * Returns a rented vehicle by name and brand.
     * If the vehicle exists and is currently rented, its status is set to true.
     * Returns a message describing the result.
     */
    public String returnVehicle(String name, String brand) {
        Vehicle v = findVehicle(name, brand);
        if (v == null) {
            return "Vehicle not found.";
        }
        if (v.isAvailable()) {
            return "This vehicle is already available (it was not rented).";
        }
        v.setAvailable(true);
        return "You have successfully returned the " + v.getBrand() + " " + v.getName() + ".";
    }

    /**
     * Searches the fleet by vehicle name (case insensitive, partial match).
     * Prints matching vehicles or a "not found" message.
     */
    public void searchByName(String name) {
        System.out.println("\n--- Search Results (by name: " + name + ") ---");
        boolean found = false;
        for (Vehicle v : fleet) {
            if (v.getName().toLowerCase().contains(name.toLowerCase())) {
                System.out.println(v);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No vehicles found with name \"" + name + "\".");
        }
    }

    /**
     * Searches the fleet by brand (case-insensitive, partial match).
     * Prints matching vehicles or a "not found" message.
     */
    public void searchByBrand(String brand) {
        System.out.println("\n--- Search Results (by brand: " + brand + ") ---");
        boolean found = false;
        for (Vehicle v : fleet) {
            if (v.getBrand().toLowerCase().contains(brand.toLowerCase())) {
                System.out.println(v);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No vehicles found with brand \"" + brand + "\".");
        }
    }

    /**
     * finds a vehicle by exact name and brand (case-insensitive).
     * Returns the Vehicle object or null if not found.
     */
    private Vehicle findVehicle(String name, String brand) {
        for (Vehicle v : fleet) {
            if (v.getName().equalsIgnoreCase(name)
                    && v.getBrand().equalsIgnoreCase(brand)) {
                return v;
            }
        }
        return null;
    }
    /**
     * I wonder if you're actually reading the code/comments.. anyways just
     * wanted to say haiiii prof :D 67676767676767
     */
}