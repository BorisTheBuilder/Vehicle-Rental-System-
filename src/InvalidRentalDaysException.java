/*
 * Student Name: Boris Gueye
 * Lab Professor: Leanne Seaward
 * Due Date: 04/19/2026
 * Modified: 04/02/2026
 * Description: This code ensures we have valid rental days.
 */

/**
 * Exception thrown when rental days are zero or negative.
 *
 * @author Boris Gueye
 */

public class InvalidRentalDaysException extends Exception {
    /**
     * Constructs an InvalidRentalDaysException with a message.
     * @param message the error message
     */
    public InvalidRentalDaysException(String message) {
        super(message);
    }
}