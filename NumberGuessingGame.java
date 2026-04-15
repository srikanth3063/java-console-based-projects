import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int maxAttempts = 5;
        int score = 0;

        
        int numberToGuess = rand.nextInt(100) + 1;

        System.out.println(" Welcome to Number Guessing Game!");
        System.out.println("Guess a number between 1 and 100");
        System.out.println("You have " + maxAttempts + " attempts.\n");

        for (int i = 1; i <= maxAttempts; i++) {
            System.out.print("Attempt " + i + ": Enter your guess: ");
            int userGuess = sc.nextInt();

            if (userGuess == numberToGuess) {
                System.out.println(" Correct! You guessed it!");
                
                // Score based on remaining attempts
                score = (maxAttempts - i + 1) * 10;
                System.out.println("Your Score: " + score);
                break;
            } 
            else if (userGuess > numberToGuess) {
                System.out.println("Too High!");
            } 
            else {
                System.out.println("Too Low!");
            }

            // Last attempt message
            if (i == maxAttempts) {
                System.out.println("\n Game Over!");
                System.out.println("The correct number was: " + numberToGuess);
                System.out.println("Your Score: 0");
            }
        }

        sc.close();
    }
}