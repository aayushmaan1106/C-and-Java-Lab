import java.util.ArrayList;
import java.util.HashMap;

// Problem 8: Course Registration Using ArrayList and HashMap
public class Problem8 {

    static class Course {
        private String code;
        private String name;
        private int maxCapacity;

        public Course(String code, String name, int maxCapacity) {
            this.code = code;
            this.name = name;
            this.maxCapacity = maxCapacity;
        }

        public String getCode()     { return code; }
        public String getName()     { return name; }
        public int getMaxCapacity() { return maxCapacity; }
    }

    static class Student {
        private int id;
        private String name;

        public Student(int id, String name) {
            this.id = id;
            this.name = name;
        }

        public int getId() { return id; }

        @Override
        public String toString() {
            return "ID: " + id + " | Name: " + name;
        }
    }

    static class RegistrationSystem {
        private HashMap<String, Course> courses = new HashMap<>();
        private HashMap<String, ArrayList<Student>> enrolled = new HashMap<>();

        public void addCourse(Course c) {
            if (courses.containsKey(c.getCode())) {
                System.out.println("Course " + c.getCode() + " already exists.");
                return;
            }
            courses.put(c.getCode(), c);
            enrolled.put(c.getCode(), new ArrayList<>());
            System.out.println("Course added: " + c.getCode() + " - " + c.getName());
        }

        public void registerStudent(String courseCode, Student s) {
            Course c = courses.get(courseCode);
            if (c == null) {
                System.out.println("Registration failed: course " + courseCode + " does not exist.");
                return;
            }
            ArrayList<Student> list = enrolled.get(courseCode);

            for (Student existing : list) {
                if (existing.getId() == s.getId()) {
                    System.out.println("Registration failed: student " + s.getId()
                            + " is already registered in " + courseCode + ".");
                    return;
                }
            }
            if (list.size() >= c.getMaxCapacity()) {
                System.out.println("Registration failed: " + courseCode + " is full.");
                return;
            }
            list.add(s);
            System.out.println("Student " + s.getId() + " registered in " + courseCode);
        }

        public void displayStudents(String courseCode) {
            ArrayList<Student> list = enrolled.get(courseCode);
            if (list == null) {
                System.out.println("Course " + courseCode + " does not exist.");
                return;
            }
            System.out.println("Students enrolled in " + courseCode + " (" + list.size() + "/"
                    + courses.get(courseCode).getMaxCapacity() + "):");
            for (Student s : list) System.out.println("  " + s);
        }
    }

    public static void main(String[] args) {
        RegistrationSystem sys = new RegistrationSystem();

        sys.addCourse(new Course("CS101", "Java Programming", 2));
        sys.addCourse(new Course("CS102", "Data Structures", 3));

        Student s1 = new Student(1, "Aamir");
        Student s2 = new Student(2, "Sara");
        Student s3 = new Student(3, "Imran");

        sys.registerStudent("CS101", s1);
        sys.registerStudent("CS101", s1);   // duplicate - rejected
        sys.registerStudent("CS101", s2);
        sys.registerStudent("CS101", s3);   // course full - rejected
        sys.registerStudent("CS102", s1);   // same student, different course - allowed

        System.out.println();
        sys.displayStudents("CS101");
        sys.displayStudents("CS102");
    }
}
