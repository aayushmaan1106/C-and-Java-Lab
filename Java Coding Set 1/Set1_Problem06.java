import java.util.Scanner;

// Set 1 - Problem 6: Check if a Number is Prime
public class Set1_Problem06 {
    static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; (long) i * i <= n; i++) {   // only need to test up to sqrt(n)
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input: ");
        int n = sc.nextInt();

        System.out.println("Output: " + (isPrime(n) ? "Prime Number" : "Not a Prime Number"));
        sc.close();
    }
}
