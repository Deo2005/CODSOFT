import java.util.*;

public class NumberGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int score = 0;
        char playAgain = 'y';

        while (playAgain == 'y' || playAgain == 'Y') {
            int randomNumber = rand.nextInt(100) + 1; 
            int guess;
            int attempts = 0;
            int maxAttempts = 5;
            boolean guessed = false;

            System.out.println("\n--- Number Guessing Game ---");
            System.out.println("Guess a number between 1 and 100");
            System.out.println("You have " + maxAttempts + " attempts.");

            while (attempts < maxAttempts) {
                System.out.print("Enter your guess: ");
                guess = sc.nextInt();
                attempts++;

                if (guess == randomNumber) {
                    System.out.println("Correct! You guessed in " + attempts + " attempts.");
                    score++;
                    guessed = true;
                    break;
                } else if (guess > randomNumber) {
                    System.out.println("Too high!");
                } else {
                    System.out.println("Too low!");
                }
            }

            if (!guessed) {
                System.out.println("Out of attempts! The number was: " + randomNumber);
            }

            System.out.println("Current Score: " + score);

            System.out.print("Do you want to play again? (y/n): ");
            playAgain = sc.next().charAt(0);
        }

        System.out.println("\nFinal Score: " + score);
        System.out.println("Thanks for playing!");

        sc.close();
    }
}