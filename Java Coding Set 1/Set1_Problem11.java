import java.util.Scanner;

// Set 1 - Problem 11: Major Task - "Guess the Secret Number"
public class Set1_Problem11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String playAgain = "no";
        boolean firstGame = true;

        System.out.println("Welcome to the Number Guessing Game!");

        do {
            int secretNumber = (int) (Math.random() * 100) + 1;   // 1 to 100
            int guess = 0;
            int attempts = 0;

            if (firstGame) {
                System.out.println("I have chosen a number between 1 and 100. Try to guess it!");
                firstGame = false;
            } else {
                System.out.println("\nI have chosen a new number between 1 and 100. Try to guess it!");
            }

            while (guess != secretNumber) {
                System.out.print("\nEnter your guess: ");

                if (!sc.hasNext()) {              // input ended (e.g. no more piped input)
                    System.out.println("\nNo more input. Exiting.");
                    sc.close();
                    return;
                }

                if (sc.hasNextInt()) {            // input validation
                    guess = sc.nextInt();

                    if (guess < 1 || guess > 100) {
                        System.out.println("Please enter a number between 1 and 100.");
                        guess = 0;                // out-of-range guesses are not counted
                        continue;
                    }

                    attempts++;
                    if (guess < secretNumber) {
                        System.out.println("Too low! Try again.");
                    } else if (guess > secretNumber) {
                        System.out.println("Too high! Try again.");
                    } else {
                        System.out.println("Correct! You guessed it in " + attempts
                                + (attempts == 1 ? " attempt." : " attempts."));
                    }
                } else {
                    System.out.println("Invalid input! Please enter an integer.");
                    sc.next();                    // discard the invalid token
                }
            }

            System.out.print("\nDo you want to play again? (yes/no): ");
            playAgain = sc.hasNext() ? sc.next() : "no";

        } while (playAgain.equalsIgnoreCase("yes"));

        System.out.println("Thanks for playing!");
        sc.close();
    }
}
