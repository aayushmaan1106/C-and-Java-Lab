import java.util.Scanner;

// Set 1 - Problem 3: Sum of First N Natural Numbers
public class Set1_Problem03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input: ");
        int n = sc.nextInt();

        long sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }

        System.out.println("Output: " + sum);
        // Formula check: n * (n + 1) / 2
        sc.close();
    }
}
