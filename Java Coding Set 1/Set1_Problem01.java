import java.util.Scanner;

// Set 1 - Problem 1: Print Numbers from 1 to N
public class Set1_Problem01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input: ");
        int n = sc.nextInt();

        System.out.print("Output: ");
        for (int i = 1; i <= n; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
        sc.close();
    }
}
