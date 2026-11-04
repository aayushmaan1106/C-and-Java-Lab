// Set 3 - Problem 1: Multilevel Inheritance with Constructor Chaining
public class Set3_Problem01 {

    static class Person {
        protected String name;
        protected int age;

        public Person(String name, int age) {
            System.out.println("Person constructor executed");
            this.name = name;
            this.age = age;
        }
    }

    static class Employee extends Person {
        protected int empId;
        protected double salary;

        public Employee(String name, int age, int empId, double salary) {
            super(name, age);                       // must be the first statement
            System.out.println("Employee constructor executed");
            this.empId = empId;
            this.salary = salary;
        }
    }

    static class Developer extends Employee {
        private String language;
        private String project;

        public Developer(String name, int age, int empId, double salary,
                         String language, String project) {
            super(name, age, empId, salary);
            System.out.println("Developer constructor executed");
            this.language = language;
            this.project = project;
        }

        public void display() {
            System.out.println("\n--- Developer Details ---");
            System.out.println("Name: " + name);
            System.out.println("Age: " + age);
            System.out.println("Employee ID: " + empId);
            System.out.println("Salary: " + salary);
            System.out.println("Programming Language: " + language);
            System.out.println("Project: " + project);
        }
    }

    public static void main(String[] args) {
        System.out.println("Creating a Developer object...\n");
        Developer d = new Developer("Aamir", 24, 501, 60000, "Java", "Inventory System");
        d.display();

        /*
         * Challenge: What if super() is not the first statement in a constructor?
         *
         * It is a compile-time error ("call to super must be first statement in constructor").
         * The parent part of the object must be fully built before the subclass touches
         * anything, so the superclass constructor has to run first. If you write no
         * super() call, the compiler silently inserts super() as the first statement
         * (and that fails to compile if the parent has no no-arg constructor).
         *
         * Constructor execution order is therefore: Person -> Employee -> Developer
         * (top of the hierarchy down), as the output above shows.
         */
    }
}
