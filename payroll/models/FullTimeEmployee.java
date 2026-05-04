package payroll.models;

public class FullTimeEmployee extends Employee {
    private double bonus;
    private double benefits;

    public FullTimeEmployee(int id, String name, double baseSalary, double bonus, double benefits) {
        super(id, name, baseSalary);
        this.bonus = bonus;
        this.benefits = benefits;
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() + bonus + benefits;
    }

    @Override
    public void generatePaySlip() {
        System.out.println("--- Full-Time Pay Slip ---");
        System.out.println("ID: " + getId() + " | Name: " + getName());
        System.out.println("Total Salary: $" + calculateSalary());
    }
}