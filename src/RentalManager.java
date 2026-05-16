/*
 * Student Name: Boris Gueye
 * Lab Professor: Leanne Seaward
 * Due Date: 04/19/2026
 * Modified: 04/02/2026
 * Description: This code sets the conditions for exception handling.
 */

/**
 * Handles rental validation and cost processing.
 *
 * @author Boris Gueye
 */

public class RentalManager {
    /**
     * Validates the rental request and calculates the cost.
     * @param v the vehicle being rented
     * @param days number of rental days
     * @param age driver's age
     * @return total rental cost
     * @throws InvalidRentalDaysException if days is zero or negative
     * @throws UnderageDriverException if driver is under 21
     */
    public static double processRental(Vehicle v, int days, int age)
            throws InvalidRentalDaysException, UnderageDriverException {
        if (days <= 0) throw new InvalidRentalDaysException("Rental days must be greater than zero.");
        if (age < 21) throw new UnderageDriverException("Driver must be at least 21 years old.");
        return v.calculateRentalCost(days);
    }
}