// Mini Tic-Tac-Toe Game
// Human vs. Computer

package Projects.TicTacToe;

import java.util.Scanner;
// Allows the program to receive user input.

public class TicTacToe { // main class.

    public static void main(String[] args) { // Program entry point.

        Scanner input = new Scanner(System.in); // Creates an input object.

        // Creates a 3x3 two-dimensional array.
        char[][] board = new char[3][3];

        // Fill the board with empty spaces.
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                board[row][col] = ' ';
            }
        }

        // Assign a character
        char human = 'X';
        char computer = 'O';

        // Tracks whether the game has ended.
        boolean gameOver = false;

        // Display the game instructions.
        System.out.println("Welcome to Tic-Tac-Toe!");
        System.out.println("You are X. The computer is O.");
        System.out.println("Enter a row and column from 1 to 3.");

        // Continue playing until the game is over.
        while (!gameOver) {

            // Display the current game board.
            printBoard(board);

            // Allow the human to make a move.
            humanMove(board, input, human);

            // Check whether the human has won.
            if (checkWinner(board, human)) {

                printBoard(board); // Display the final board.
                System.out.println("You win!");
                gameOver = true; // End the game.

                // Check whether the board is full.
            } else if (isBoardFull(board)) {

                printBoard(board);
                System.out.println("It's a draw!");
                gameOver = true;

            } else {

                // Allow the computer to make a move.
                computerMove(board, computer);

                // Check whether the computer has won.
                if (checkWinner(board, computer)) {

                    printBoard(board);
                    System.out.println("Computer wins!");
                    gameOver = true;

                    // Check for a draw after the computer's move.
                } else if (isBoardFull(board)) {

                    printBoard(board);
                    System.out.println("It's a draw!");
                    gameOver = true;
                }
            }
        }

        input.close(); // Close the Scanner after the game ends.

        System.out.println("Thanks for playing!");
    }

    // METHOD 1: DISPLAY THE BOARD

    public static void printBoard(char[][] board) {

        // Display column numbers.
        System.out.println("\n    1   2   3");

        // Loop through each row.
        for (int row = 0; row < 3; row++) {

            // Display the row number.
            System.out.print((row + 1) + "   ");

            // Loop through each column.
            for (int col = 0; col < 3; col++) {

                // Print the character stored in the cell.
                System.out.print(board[row][col]);

                // Separate columns with vertical lines.
                if (col < 2) {
                    System.out.print(" | ");
                }
            }

            System.out.println(); // Move to the next line.

            // Separate rows with horizontal lines.
            if (row < 2) {
                System.out.println("   ---+---+---");
            }
        }

        System.out.println(); // Add space below the board.
    }

    // METHOD 2: HUMAN PLAYER MOVE

    public static void humanMove(
            char[][] board, Scanner input, char player) {

        int row; // Stores the selected row.
        int col; // Stores the selected column.

        // Repeat until the player enters a valid move.
        while (true) {

            System.out.print("Enter row (1-3): ");

            // Check that the input is an integer.
            if (!input.hasNextInt()) {
                input.next(); // Discard invalid input.
                System.out.println("Please enter a number.");
                continue; // Restart the loop.
            }

            // Convert user input to an array index.
            row = input.nextInt() - 1;

            System.out.print("Enter column (1-3): ");

            // Check that the column input is an integer.
            if (!input.hasNextInt()) {
                input.next();
                System.out.println("Please enter a number.");
                continue;
            }

            // Convert column input to an array index.
            col = input.nextInt() - 1;

            // Check whether the position is within the board.
            if (row < 0 || row > 2 || col < 0 || col > 2) {

                System.out.println("Invalid position. Try again.");

                // Check whether the position is already occupied.
            } else if (board[row][col] != ' ') {

                System.out.println("This space is occupied.");

            } else {

                // Place the player's symbol in the selected cell.
                board[row][col] = player;

                break; // Exit the loop after a valid move.
            }
        }
    }

    // METHOD 3: COMPUTER PLAYER MOVE

    public static void computerMove(
            char[][] board, char player) {

        int row; // Stores a randomly generated row.
        int col; // Stores a randomly generated column.

        // Repeat until an empty position is found.
        do {

            // Generate a random integer between 0 and 2.
            row = (int) (Math.random() * 3);

            // Generate another random integer between 0 and 2.
            col = (int) (Math.random() * 3);

        } while (board[row][col] != ' ');

        // Place the computer's symbol in the empty cell.
        board[row][col] = player;

        // Display the computer's selected position.
        System.out.println("Computer selected row "
                + (row + 1) + ", column " + (col + 1));
    }

    // METHOD 4: CHECK FOR A WINNER

    public static boolean checkWinner(
            char[][] board, char player) {

        // Check all three horizontal rows.
        for (int row = 0; row < 3; row++) {

            if (board[row][0] == player
                    && board[row][1] == player
                    && board[row][2] == player) {

                return true; // Three matching symbols in a row.
            }
        }

        // Check all three vertical columns.
        for (int col = 0; col < 3; col++) {

            if (board[0][col] == player
                    && board[1][col] == player
                    && board[2][col] == player) {

                return true; // Three matching symbols in a column.
            }
        }

        // Check the diagonal from top-left to bottom-right.
        if (board[0][0] == player
                && board[1][1] == player
                && board[2][2] == player) {

            return true;
        }

        // Check the diagonal from top-right to bottom-left.
        if (board[0][2] == player
                && board[1][1] == player
                && board[2][0] == player) {

            return true;
        }

        // No winning combination was found.
        return false;
    }

    // METHOD 5: CHECK WHETHER THE BOARD IS FULL

    public static boolean isBoardFull(char[][] board) {

        // Examine every row.
        for (int row = 0; row < 3; row++) {

            // Examine every column.
            for (int col = 0; col < 3; col++) {

                // Check whether the current cell is empty.
                if (board[row][col] == ' ') {

                    return false; // At least one move remains.
                }
            }
        }

        // No empty cells remain on the board.
        return true;
    }
}