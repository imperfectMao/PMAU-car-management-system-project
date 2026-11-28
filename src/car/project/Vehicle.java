/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package car.project;

/**
 * Vehicle class represents a single vehicle in the rental agency's fleet.
 * It stores the vehicle's identifying information, availability status,
 * manufacturing year, insurance inclusion, and daily rental rate.
 */
public class Vehicle {

    // ----- Attributes -----
    private String name;              // Model/name of the vehicle (e.g., "Camry")
    private String brand;             // Manufacturer/brand (e.g., "Toyota")
    private boolean available;        // true = available for rent, false = rented
    private int year;                 // Manufacturing year
    private boolean insuranceIncluded;// true if insurance is included in price
    private double dailyRate;         // Rental cost per day

    /**
     * initializes name and brand, and automatically
     * sets the vehicle as available (available = true).
     */
    public Vehicle(String name, String brand) {
        this.name = name;
        this.brand = brand;
        this.available = true;   // automatically available when created
    }

    // ----- Getter and Setter methods for each attribute -----

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public boolean isInsuranceIncluded() {
        return insuranceIncluded;
    }

    public void setInsuranceIncluded(boolean insuranceIncluded) {
        this.insuranceIncluded = insuranceIncluded;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public void setDailyRate(double dailyRate) {
        this.dailyRate = dailyRate;
    }

    /**
     * Returns a readable string representation of the vehicle.
     * Used when displaying the list of vehicles to the user.
     */
    @Override
    public String toString() {
        return String.format(
            "%-10s %-10s Year: %-5d Rate: $%-8.2f Insurance: %-3s Available: %s",
            brand, name, year, dailyRate,
            (insuranceIncluded ? "Yes" : "No"),
            (available ? "Yes" : "No")
        );
    }
}