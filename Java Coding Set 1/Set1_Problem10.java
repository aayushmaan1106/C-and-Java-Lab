import java.util.Scanner;

// Set 1 - Problem 10: GCD using the Euclidean Method
public class Set1_Problem10 {
    static int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            int remainder = a % b;   // replace (a, b) with (b, a mod b)
            a = b;
            b = remainder;
        }
        return a;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input (two numbers): ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Output: " + gcd(a, b));
        sc.close();
    }
}
