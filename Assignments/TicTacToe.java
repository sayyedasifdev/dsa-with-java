
import java.util.Scanner;

public class TicTacToe {

    public static void main() {

        Scanner sc = new Scanner(System.in);

        char[][] board = {
            {'1', '2', '3'},
            {'4', '5', '6'},
            {'7', '8', '9'}
        };

        char player = 'X';
        int moves = 0;
        boolean gameOver = false;

        while (!gameOver) {

            // Display board
            System.out.println("\nTic-Tac-Toe\n");

            for (int i = 0; i < 3; i++) {
                System.out.println(" " + board[i][0] + " | "
                        + board[i][1] + " | " + board[i][2]);

                if (i < 2) {
                    System.out.println("---+---+---");
                }
            }

            // Player input
            System.out.print("\nPlayer " + player
                    + ", enter position (1-9): ");

            int position = sc.nextInt();

            if (position < 1 || position > 9) {
                System.out.println("Invalid position!");
                continue;
            }

            int row = (position - 1) / 3;
            int col = (position - 1) % 3;

            // Check position
            if (board[row][col] == 'X' || board[row][col] == 'O') {
                System.out.println("Position already occupied!");
                continue;
            }

            board[row][col] = player;
            moves++;

            // Check winning condition
            if (
                (board[row][0] == player &&
                 board[row][1] == player &&
                 board[row][2] == player) ||

                (board[0][col] == player &&
                 board[1][col] == player &&
                 board[2][col] == player) ||

                (board[0][0] == player &&
                 board[1][1] == player &&
                 board[2][2] == player) ||

                (board[0][2] == player &&
                 board[1][1] == player &&
                 board[2][0] == player)
            ) {
                gameOver = true;
                System.out.println("Player " + player + " Wins!");
            }

            // Check draw
            else if (moves == 9) {
                gameOver = true;
                System.out.println("Game Draw!");
            }

            // Switch player
            else {
                player = (player == 'X') ? 'O' : 'X';
            }
        }

        // Final board
        System.out.println("\nFinal Board:");

        for (int i = 0; i < 3; i++) {
            System.out.println(" " + board[i][0] + " | "
                    + board[i][1] + " | " + board[i][2]);

            if (i < 2) {
                System.out.println("---+---+---");
            }
        }

        sc.close();
    }
}