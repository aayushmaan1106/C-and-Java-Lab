import java.util.ArrayList;

// Set 3 - Problem 6: Employee Payroll with Different Compensation Models
public class Set3_Problem06 {

    static abstract class Employee {
        protected int id;
        protected String name;

        public Employee(int id, String name) {
            this.id = id;
            this.name = name;
        }

        public abstract double calculateSalary();

        public String getName() { return name; }
        public int getId()      { return id; }
    }

    static class PermanentEmployee extends Employee {
        private double basic;

        public PermanentEmployee(int id, String name, double basic) {
            super(id, name);
            this.basic = basic;
        }

        @Override
        public double calculateSalary() {
            return basic + 0.20 * basic + 0.10 * basic;   // basic + HRA + DA
        }

        // Overloaded: salary with an extra bonus
        public double calculateSalary(double bonus) {
            return calculateSalary() + bonus;
        }
    }

    static class ContractEmployee extends Employee {
        private double hourlyRate;
        private int hoursWorked;

        public ContractEmployee(int id, String name, double hourlyRate, int hoursWorked) {
            super(id, name);
            this.hourlyRate = hourlyRate;
            this.hoursWorked = hoursWorked;
        }

        @Override
        public double calculateSalary() {
            return hourlyRate * hoursWorked;
        }
    }

    static class CommissionEmployee extends Employee {
        private double baseSalary;
        private double sales;
        private double commissionRate;

        public CommissionEmployee(int id, String name, double baseSalary, double sales, double commissionRate) {
            super(id, name);
            this.baseSalary = baseSalary;
            this.sales = sales;
            this.commissionRate = commissionRate;
        }

        @Override
        public double calculateSalary() {
            return baseSalary + sales * commissionRate;
        }
    }

    public static void main(String[] args) {
        ArrayList<Employee> staff = new ArrayList<>();
        staff.add(new PermanentEmployee(1, "Aamir", 40000));
        staff.add(new ContractEmployee(2, "Sara", 500, 120));
        staff.add(new CommissionEmployee(3, "Imran", 15000, 200000, 0.05));

        System.out.println("--------- PAYROLL REPORT ---------");
        System.out.printf("%-4s %-10s %12s%n", "ID", "Name", "Salary");
        double total = 0;
        for (Employee e : staff) {
            double sal = e.calculateSalary();      // runtime polymorphism
            total += sal;
            System.out.printf("%-4d %-10s %12.2f%n", e.getId(), e.getName(), sal);
        }
        System.out.println("----------------------------------");
        System.out.printf("%-15s %12.2f%n", "Total payroll:", total);

        PermanentEmployee pe = new PermanentEmployee(4, "Zoya", 50000);
        System.out.printf("%nOverloaded version: Zoya with 8000 bonus = %.2f%n", pe.calculateSalary(8000));

        /*
         * Challenge: why can't an abstract method be invoked on an abstract class instance,
         * yet works through an Employee reference?
         *
         * - 'new Employee(...)' is a compile error: an abstract class cannot be instantiated,
         *   so there is never an object whose calculateSalary() has no body.
         * - An Employee reference can only ever point to an object of a concrete subclass
         *   (PermanentEmployee, ContractEmployee, ...), and each of those has implemented the
         *   method. At runtime the JVM dispatches to that real object's implementation.
         * - So the reference type decides what you may call; the object type decides which
         *   body runs.
         */
    }
}
