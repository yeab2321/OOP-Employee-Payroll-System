package payroll.main;

import payroll.models.Employee;
import payroll.exceptions.EmployeeNotFoundException;
import java.util.ArrayList;
import java.util.List;

public class PayrollSystem {
    private List<Employee> employeeList;

    public PayrollSystem() {
        this.employeeList = new ArrayList<>();
    }

    public void addEmployee(Employee employee) {
        employeeList.add(employee);
    }

    public double calculateTotalPayroll() {
        double total = 0;
        for (Employee emp : employeeList) {
            total += emp.calculateSalary();
        }
        return total;
    }

    public void displayAllEmployees() {
        // Check for empty list
        if (employeeList.isEmpty()) {
            System.out.println("\nNo employee records found!!!");
        } else {
            System.out.println("\n--- Current Employee Records ---");
            for (Employee emp : employeeList) {
                System.out.println("ID: " + emp.getId() + " | Name: " + emp.getName() + " | Type: "
                        + emp.getClass().getSimpleName());
            }
        }
    }

    // Method Overloading - by ID
    public void generatePaySlip(int id) throws EmployeeNotFoundException {
        for (Employee emp : employeeList) {
            if (emp.getId() == id) {
                emp.generatePaySlip();
                return;
            }
        }
        throw new EmployeeNotFoundException("Employee with ID " + id + " not found.");
    }

    // Method Overloading - by Name
    public void generatePaySlip(String name) throws EmployeeNotFoundException {
        for (Employee emp : employeeList) {
            if (emp.getName().equalsIgnoreCase(name)) {
                emp.generatePaySlip();
                return;
            }
        }
        throw new EmployeeNotFoundException("Employee with name '" + name + "' not found.");
    }
}