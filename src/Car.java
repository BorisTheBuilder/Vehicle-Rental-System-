/*
 * Student Name: Boris Gueye
 * Lab Professor: Leanne Seaward
 * Due Date: 04/19/2026
 * Modified: 04/02/2026
 * Description: This code creates the car child class.
 */

/**
 * Represents a Car available for rental.
 *
 * @author Boris Gueye
 */
public class Car extends Vehicle {
    private boolean luxury;

    /**
     * Constructs a Car.
     * @param make the manufacturer
     * @param model the model name
     * @param rentalRate the base cost per day
     * @param luxury whether the car is a luxury vehicle
     */
    public Car(String make, String model, double rentalRate, boolean luxury) {
        super(make, model, rentalRate);
        this.luxury = luxury;
    }

    /** @return true if this is a luxury car */
    public boolean isLuxury() { return luxury; }

    /**
     * Calculates rental cost, adding 15% luxury fee if applicable.
     * @param days number of rental days
     * @return total rental cost
     */
    @Override
    public double calculateRentalCost(int days) {
        double cost = getRentalRate() * days;
        if (luxury) cost *= 1.15;
        return cost;
    }
}