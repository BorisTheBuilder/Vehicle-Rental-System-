/*
 * Student Name: Boris Gueye
 * Lab Professor: Leanne Seaward
 * Due Date: 04/19/2026
 * Modified: 04/02/2026
 * Description: This code creates the truck child class.
 */

/**
 * Represents a Truck available for rental.
 *
 * @author Boris Gueye
 */

public class Truck extends Vehicle {
    private double loadCapacity;

    /**
     * Constructs a Truck.
     * @param make the manufacturer
     * @param model the model name
     * @param rentalRate the base cost per day
     * @param loadCapacity load capacity in tons
     */
    public Truck(String make, String model, double rentalRate, double loadCapacity) {
        super(make, model, rentalRate);
        this.loadCapacity = loadCapacity;
    }

    /** @return load capacity in tons */
    public double getLoadCapacity() { return loadCapacity; }

    /**
     * Calculates rental cost, adding $50 surcharge if loadCapacity > 5 tons.
     * @param days number of rental days
     * @return total rental cost
     */
    @Override
    public double calculateRentalCost(int days) {
        double cost = getRentalRate() * days;
        if (loadCapacity > 5) cost += 50;
        return cost;
    }
}