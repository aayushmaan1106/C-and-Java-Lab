import java.util.Scanner;

// Set 1 - Problem 5: Factorial of a Number
public class Set1_Problem05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else if (n > 20) {
            System.out.println("Number too large for a long (maximum is 20).");
        } else {
            long fact = 1;
            StringBuilder steps = new StringBuilder();
            for (int i = n; i >= 1; i--) {
                fact *= i;
                steps.append(i);
                if (i > 1) steps.append("x");
            }
            if (n == 0) steps.append("1");   // 0! = 1
            System.out.println("Output: " + fact + "  (" + n + "! = " + steps + ")");
        }
        sc.close();
    }
}
