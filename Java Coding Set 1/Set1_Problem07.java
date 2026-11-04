import java.util.Scanner;

// Set 1 - Problem 7: Sum of Digits of a Number
public class Set1_Problem07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input: ");
        long num = Math.abs(sc.nextLong());

        long sum = 0;
        StringBuilder steps = new StringBuilder();
        String digits = String.valueOf(num);
        for (int i = 0; i < digits.length(); i++) {
            sum += digits.charAt(i) - '0';
            steps.append(digits.charAt(i));
            if (i < digits.length() - 1) steps.append("+");
        }

        System.out.println("Output: " + sum + "  (" + steps + ")");
        sc.close();
    }
}
