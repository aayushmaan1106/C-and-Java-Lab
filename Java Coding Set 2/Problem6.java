import java.util.HashSet;
import java.util.Objects;

// Problem 6: Unique Student Registration Using HashSet
public class Problem6 {

    static class Student {
        private int regNo;
        private String name;

        public Student(int regNo, String name) {
            this.regNo = regNo;
            this.name = name;
        }

        // Two students are equal if they have the same registration number
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Student other = (Student) o;
            return regNo == other.regNo;
        }

        @Override
        public int hashCode() {
            return Objects.hash(regNo);
        }

        @Override
        public String toString() {
            return "Reg No: " + regNo + " | Name: " + name;
        }
    }

    public static void main(String[] args) {
        HashSet<Student> registered = new HashSet<>();

        Student s1 = new Student(101, "Aamir");
        Student s2 = new Student(101, "Aamir Khan");   // same reg no. as s1
        Student s3 = new Student(102, "Sara");

        System.out.println("Add s1: " + registered.add(s1));
        System.out.println("Add s2: " + registered.add(s2));   // false - duplicate
        System.out.println("Add s3: " + registered.add(s3));

        System.out.println("\nRegistered students:");
        for (Student s : registered) System.out.println(s);

        Student check = new Student(101, "Anyone");
        System.out.println("\nIs registration number 101 already registered? " + registered.contains(check));
        System.out.println("Is registration number 999 already registered? "
                + registered.contains(new Student(999, "Unknown")));
    }
}
