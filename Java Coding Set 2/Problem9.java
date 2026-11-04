import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

// Problem 9: Employee Directory with Sorting
public class Problem9 {

    static class Employee {
        private int id;
        private String name;
        private String department;
        private double salary;

        public Employee(int id, String name, String department, double salary) {
            this.id = id;
            this.name = name;
            this.department = department;
            this.salary = salary;
        }

        public String getName()       { return name; }
        public String getDepartment() { return department; }
        public double getSalary()     { return salary; }

        @Override
        public String toString() {
            return "ID: " + id + " | " + name + " | " + department + " | " + salary;
        }
    }

    static void print(List<Employee> list) {
        for (Employee e : list) System.out.println("  " + e);
    }

    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1, "Aamir", "IT", 55000));
        employees.add(new Employee(2, "Sara", "HR", 48000));
        employees.add(new Employee(3, "Imran", "IT", 72000));
        employees.add(new Employee(4, "Zoya", "Finance", 65000));
        employees.add(new Employee(5, "Bilal", "HR", 51000));

        // Sort by salary ascending
        Collections.sort(employees, Comparator.comparingDouble(Employee::getSalary));
        System.out.println("Sorted by salary (ascending):");
        print(employees);

        // Sort by name alphabetically
        employees.sort(Comparator.comparing(Employee::getName));
        System.out.println("\nSorted by name:");
        print(employees);

        // Search by department
        String dept = "IT";
        System.out.println("\nEmployees in " + dept + ":");
        boolean found = false;
        for (Employee e : employees) {
            if (e.getDepartment().equalsIgnoreCase(dept)) {
                System.out.println("  " + e);
                found = true;
            }
        }
        if (!found) System.out.println("  None found.");

        // Top three highest paid (copy, so original order is untouched)
        List<Employee> bySalaryDesc = new ArrayList<>(employees);
        bySalaryDesc.sort(Comparator.comparingDouble(Employee::getSalary).reversed());
        System.out.println("\nTop 3 highest-paid employees:");
        print(bySalaryDesc.subList(0, Math.min(3, bySalaryDesc.size())));
    }
}
