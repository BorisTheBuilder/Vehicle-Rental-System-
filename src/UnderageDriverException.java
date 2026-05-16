/*
 * Student Name: Boris Gueye
 * Lab Professor: Leanne Seaward
 * Due Date: 04/19/2026
 * Modified: 04/02/2026
 * Description: This code handles a scenario where the driver is underage
 */

/**
 * Exception thrown when the driver is under 21 years old.
 *
 * @author Boris Gueye
 */

public class UnderageDriverException extends Exception {
    /**
     * Constructs an UnderageDriverException with a message.
     * @param message the error message
     */
    public UnderageDriverException(String message) {
        super(message);
    }
}