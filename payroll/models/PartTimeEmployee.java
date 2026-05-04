package payroll.models;

import payroll.exceptions.InvalidHoursException;

public class PartTimeEmployee extends Employee {
    private double hourlyRate;
    private int hoursWorked;

    public PartTimeEmployee(int id, String name, double hourlyRate, int hoursWorked) throws InvalidHoursException {
        super(id, name, 0);
        this.hourlyRate = hourlyRate;
        // to trigger validation logic
        setHoursWorked(hoursWorked);
    }

    // Validation logic
    public void setHoursWorked(int hoursWorked) throws InvalidHoursException {
        if (hoursWorked < 0 || hoursWorked > 40) {
            throw new InvalidHoursException("Invalid hours: " + hoursWorked + ". Hours must be between 0 and 40.");
        }
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateSalary() {
        return hourlyRate * hoursWorked;
    }

    @Override
    public void generatePaySlip() {
        System.out.println("--- Part-Time Pay Slip ---");
        System.out.println("ID: " + getId() + " | Name: " + getName());
        System.out.println("Hours: " + hoursWorked + " | Rate: $" + hourlyRate);
        System.out.println("Total Salary: $" + calculateSalary());
    }
}