class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

class Student {
    private final String name;
    private final int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void checkEligibility() throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException(name + " is not eligible because the age is below 18.");
        }
        System.out.println("Student is Eligible");
    }
}

public class StudentEligibility {
    public static void main(String[] args) {
        Student[] students = {new Student("Mira", 19), new Student("Karan", 16)};
        for (Student student : students) {
            try {
                student.checkEligibility();
            } catch (InvalidAgeException exception) {
                System.out.println(exception.getMessage());
            }
        }
    }
}
