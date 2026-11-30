// Project: Number Guessing Game

package Projects.GuessTheNumber; // Matches the folders name

import java.util.Scanner; // Allows keyboard input.

public class GuessTheNumber { // Matches the filename GuessTheNumber.java.

    public static void main(String[] args) { // Program entry point.

        Scanner input = new Scanner(System.in); // Creates a Scanner object.

        String playAgain; // Stores the user's decision to play again.

        // Display the welcome message.
        System.out.println("Welcome to the Number Guessing Game!");

        // Repeat the game if the user wants to play again.
        do {

            playGame(input); // Calls the method that runs the game.

            // Ask whether the user wants another game.
            System.out.print("\nPlay again? (yes/no): ");

            playAgain = input.next(); // Read the user's response.

        } while (playAgain.equalsIgnoreCase("yes"));

        // Display a message when the user exits.
        System.out.println("Thanks for playing!");

        input.close(); // Close the Scanner object.
    }

    // METHOD 1: RUN THE GAME

    public static void playGame(Scanner input) {

        // Generate a random integer between 1 and 100.
        int secretNumber = (int) (Math.random() * 100) + 1;

        int maxAttempts = 7; // Maximum number of allowed guesses.

        int attempts = 0; // Tracks the number of guesses made.

        boolean won = false; // Tracks whether the user has won.

        // Create an array to store previous guesses.
        int[] guesses = new int[maxAttempts];

        // Display the game instructions.
        System.out.println("\n----------------------------");
        System.out.println("    NUMBER GUESSING GAME");
        System.out.println("----------------------------");
        System.out.println("Guess a number between 1 and 100.");
        System.out.println("You have 7 attempts.");

        // Continue until the user wins or runs out of attempts.
        while (attempts < maxAttempts && !won) {

            // Ask the user to enter a number.
            System.out.print("\nEnter your guess: ");

            // Check whether the input is an integer.
            if (!input.hasNextInt()) {

                input.next(); // Discard invalid input.

                System.out.println("Please enter a whole number.");

                continue; // Restart the loop without losing an attempt.
            }

            int guess = input.nextInt(); // Store the user's guess.

            // Check whether the number is within the allowed range.
            if (guess < 1 || guess > 100) {

                System.out.println("Enter a number between 1 and 100.");

                continue; // Invalid numbers do not count as attempts.
            }

            // Store the valid guess in the array.
            guesses[attempts] = guess;

            attempts++; // Increase the attempt counter by one.

            // Compare the guess with the secret number.
            if (guess == secretNumber) {

                System.out.println("Correct! You win!");

                // Display the number of attempts used.
                System.out.println("Attempts used: " + attempts);

                won = true; // Update the game status.

            } else if (guess > secretNumber) {

                // The guessed number is greater than the secret number.
                System.out.println("Too high! Try a smaller number.");

            } else {

                // The guessed number is less than the secret number.
                System.out.println("Too low! Try a larger number.");
            }

            // Calculate the number of remaining attempts.
            int remaining = maxAttempts - attempts;

            // Display remaining attempts if the user has not won.
            if (!won) {

                System.out.println("Attempts remaining: " + remaining);
            }
        }

        // Check whether the user lost the game.
        if (!won) {

            System.out.println("\nGame over!");

            // Reveal the correct number.
            System.out.println("The correct number was: " + secretNumber);
        }

        // Call the method that displays previous guesses.
        printGuesses(guesses, attempts);
    }

    // METHOD 2: DISPLAY PREVIOUS GUESSES

    public static void printGuesses(int[] guesses, int attempts) {

        System.out.print("\nYour previous guesses: ");

        // Loop through the guesses recorded in the array.
        for (int i = 0; i < attempts; i++) {

            System.out.print(guesses[i]); // Print the stored guess.

            // Add a comma between guesses, but not after the last one.
            if (i < attempts - 1) {

                System.out.print(", ");
            }
        }

        System.out.println(); // Move to the next line.
    }
}
