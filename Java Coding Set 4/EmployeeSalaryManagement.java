import java.util.Locale;

abstract class Employee {
    protected final String name;
    protected final String employeeId;

    protected Employee(String name, String employeeId) {
        this.name = name;
        this.employeeId = employeeId;
    }

    public abstract double calculateSalary();

    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.printf(Locale.US, "Salary: %.2f%n", calculateSalary());
    }
}

class PermanentEmployee extends Employee {
    private final double basicSalary;
    private final double hra;
    private final double da;

    public PermanentEmployee(String name, String employeeId, double basicSalary, double hra, double da) {
        super(name, employeeId);
        this.basicSalary = basicSalary;
        this.hra = hra;
        this.da = da;
    }

    @Override
    public double calculateSalary() {
        return basicSalary + hra + da;
    }
}

class ContractEmployee extends Employee {
    private final double hoursWorked;
    private final double hourlyRate;

    public ContractEmployee(String name, String employeeId, double hoursWorked, double hourlyRate) {
        super(name, employeeId);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return hoursWorked * hourlyRate;
    }
}

public class EmployeeSalaryManagement {
    public static void main(String[] args) {
        Employee permanent = new PermanentEmployee("Asha", "P101", 50000, 10000, 5000);
        Employee contract = new ContractEmployee("Ravi", "C201", 120, 500);
        permanent.displayDetails();
        System.out.println();
        contract.displayDetails();
    }
}
