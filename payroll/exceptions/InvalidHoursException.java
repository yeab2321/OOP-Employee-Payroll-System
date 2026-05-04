package payroll.exceptions;

// Custom exception for invalid hours
public class InvalidHoursException extends Exception {
    public InvalidHoursException(String message) {
        super(message);
    }
}
