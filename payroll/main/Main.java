package payroll.main;

import java.util.Scanner;
import payroll.models.*;
import payroll.exceptions.*;

public class Main {
    public static void main(String[] args) {
        PayrollSystem system = new PayrollSystem();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=== Employee Payroll System ===");

        while (running) {
            System.out.println("\nSelect an option:");
            System.out.println("1. Add Full-Time Employee");
            System.out.println("2. Add Part-Time Employee");
            System.out.println("3. Display All Employees");
            System.out.println("4. Generate Pay Slip (by ID)");
            System.out.println("5. Generate Pay Slip (by Name)");
            System.out.println("6. Show Total Company Payroll");
            System.out.println("7. Exit");
            System.out.print("Choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter ID: ");
                        int fId = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Enter Name: ");
                        String fName = scanner.nextLine();
                        System.out.print("Enter Base Salary: ");
                        double base = scanner.nextDouble();
                        System.out.print("Enter Bonus: ");
                        double bonus = scanner.nextDouble();
                        System.out.print("Enter Benefits: ");
                        double benefits = scanner.nextDouble();

                        system.addEmployee(new FullTimeEmployee(fId, fName, base, bonus, benefits));
                        System.out.println("Full-time employee added successfully.");
                        break;

                    case 2:
                        System.out.print("Enter ID: ");
                        int pId = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Enter Name: ");
                        String pName = scanner.nextLine();
                        System.out.print("Enter Hourly Rate: ");
                        double rate = scanner.nextDouble();
                        System.out.print("Enter Hours Worked (0-40): ");
                        int hours = scanner.nextInt();

                        // This might throw InvalidHoursException
                        system.addEmployee(new PartTimeEmployee(pId, pName, rate, hours));
                        System.out.println("Part-time employee added successfully.");
                        break;

                    case 3:
                        system.displayAllEmployees();
                        break;

                    case 4:
                        System.out.print("Enter Employee ID to generate slip: ");
                        int searchId = scanner.nextInt();
                        // throw EmployeeNotFoundException
                        system.generatePaySlip(searchId);
                        break;


                    case 5:
                        System.out.print("Enter Employee Name to generate slip: ");
                        String searchName = scanner.nextLine();
                        // This calls the overloaded method: generatePaySlip(String name)
                        system.generatePaySlip(searchName);
                        break;

                    case 6:
                        System.out.println("Total Payroll: $" + system.calculateTotalPayroll());
                        break;

                    case 7:
                        running = false;
                        System.out.println("Exiting system. Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (InvalidHoursException | EmployeeNotFoundException e) {
                System.out.println("\n[ERROR] " + e.getMessage());
            } catch (Exception e) {
                System.out.println("\n[ERROR] An unexpected error occurred: " + e.getMessage());
                scanner.nextLine();
            }
        }
        scanner.close();
    }
}