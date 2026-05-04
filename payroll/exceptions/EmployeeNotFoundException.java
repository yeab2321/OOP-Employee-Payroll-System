package payroll.exceptions;

// Custom exception for missing employees
public class EmployeeNotFoundException extends Exception {
    public EmployeeNotFoundException(String message) {
        super(message);
    }
}