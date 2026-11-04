import java.util.Scanner;

// Set 1 - Problem 9: Right-Angled Triangle Star Pattern
public class Set1_Problem09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {          // rows
            for (int j = 1; j <= i; j++) {      // stars in this row
                System.out.print("*");
            }
            System.out.println();
        }
        sc.close();
    }
}
