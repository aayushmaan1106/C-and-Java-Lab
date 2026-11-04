// Problem 3: Employee Salary Management
public class Problem3 {

    static class Employee {
        private int id;
        private String name;
        private double basicSalary;

        public Employee(int id, String name, double basicSalary) {
            this.id = id;
            this.name = name;
            this.basicSalary = basicSalary;
        }

        public String getName() { return name; }

        private double hra()   { return 0.20 * basicSalary; }
        private double da()    { return 0.10 * basicSalary; }
        private double bonus() { return basicSalary > 50000 ? 0.05 * basicSalary : 0; }

        public double calculateGrossSalary() {
            return basicSalary + hra() + da() + bonus();
        }

        // Returns the employee with the higher gross salary
        public static Employee higherEarner(Employee e1, Employee e2) {
            return e1.calculateGrossSalary() >= e2.calculateGrossSalary() ? e1 : e2;
        }

        public void displaySalaryDetails() {
            System.out.println("ID: " + id + " | Name: " + name);
            System.out.printf("  Basic: %.2f%n", basicSalary);
            System.out.printf("  HRA (20%%): %.2f%n", hra());
            System.out.printf("  DA (10%%): %.2f%n", da());
            System.out.printf("  Bonus: %.2f%n", bonus());
            System.out.printf("  Gross Salary: %.2f%n", calculateGrossSalary());
        }
    }

    public static void main(String[] args) {
        Employee e1 = new Employee(1, "Aamir", 40000);
        Employee e2 = new Employee(2, "Sara", 60000);
        Employee e3 = new Employee(3, "Imran", 50000);   // not above 50,000, so no bonus

        e1.displaySalaryDetails();
        e2.displaySalaryDetails();
        e3.displaySalaryDetails();

        Employee top = Employee.higherEarner(e1, e2);
        System.out.println("\nHigher gross salary between Aamir and Sara: " + top.getName());
    }
}
