import java.util.InputMismatchException;
import java.util.Scanner;

public class MultipleExceptionHandling {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the numerator: ");
            int numerator = scanner.nextInt();
            System.out.print("Enter the denominator: ");
            int denominator = scanner.nextInt();
            System.out.println("Result: " + (numerator / denominator));
        } catch (ArithmeticException exception) {
            System.out.println("Cannot divide by zero.");
        } catch (InputMismatchException exception) {
            System.out.println("Please enter numeric integers.");
        } finally {
            System.out.println("Program Execution Completed");
        }
    }
}
