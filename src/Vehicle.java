/*
 * Student Name: Boris Gueye
 * Lab Professor: Leanne Seaward
 * Due Date: 04/19/2026
 * Modified: 04/02/2026
 * Description: This code creates the vehicle superclass.
 */

/**
 * Abstract base class representing a rentable vehicle.
 *
 * @author Boris Gueye
 */
public abstract class Vehicle {
    private String make;
    private String model;
    private double rentalRate;

    /**
     * Constructs a Vehicle.
     * @param make the manufacturer
     * @param model the model name
     * @param rentalRate the cost per day
     */
    public Vehicle(String make, String model, double rentalRate) {
        this.make = make;
        this.model = model;
        this.rentalRate = rentalRate;
    }

    /** @return the make */
    public String getMake() { return make; }

    /** @return the model */
    public String getModel() { return model; }

    /** @return the rental rate per day */
    public double getRentalRate() { return rentalRate; }

    /**
     * Calculates the total rental cost for a given number of days.
     * @param days number of rental days
     * @return total rental cost
     */
    public abstract double calculateRentalCost(int days);
}