import java.util.Scanner;

// Set 1 - Problem 4: Reverse a Number
public class Set1_Problem04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input: ");
        long num = sc.nextLong();

        boolean negative = num < 0;
        num = Math.abs(num);

        long reversed = 0;
        while (num > 0) {
            reversed = reversed * 10 + num % 10;   // take last digit and append it
            num /= 10;
        }

        System.out.println("Output: " + (negative ? "-" : "") + reversed);
        sc.close();
    }
}
