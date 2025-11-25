package Level2;
import java.util.Scanner;
public class Task_1 {
    static char[][] board = new char[3][3];
    public static void main(String[] args) {
        System.out.println("=== Tic Tac Toe Game ===");

        Scanner sc=new Scanner(System.in);
        while (true) {
            resetBoard();
            playGame(sc);

            System.out.print("Do you want to play again? (y/n): ");
            char again = sc.next().charAt(0);
            if (again != 'y' && again != 'Y') {
                System.out.println("Thanks for playing!");
                break;
            }
        }

        sc.close();
    }


    public static void resetBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
    }


    public static void playGame(Scanner sc) {
        char player = 'X';
        int moves = 0;

        while (true) {
            printBoard();
            System.out.println("Player " + player + ", enter row and column (0-2): ");
            int r = sc.nextInt();
            int c = sc.nextInt();

            if (r < 0 || r > 2 || c < 0 || c > 2) {
                System.out.println("Invalid index! Try again.");
                continue;
            }
            if (board[r][c] != ' ') {
                System.out.println("Cell already taken! Try again.");
                continue;
            }

            board[r][c] = player;
            moves++;

            if (checkWinner(player)) {
                printBoard();
                System.out.println("Player " + player + " wins!");
                return;
            }

            if (moves == 9) {
                printBoard();
                System.out.println("It's a draw!");
                return;
            }

            player = (player == 'X') ? 'O' : 'X';
        }
    }


    public static void printBoard() {
        System.out.println("-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
            System.out.println("-------------");
        }
    }


    public static boolean checkWinner(char p) {


        for (int i = 0; i < 3; i++) {
            if (board[i][0] == p && board[i][1] == p && board[i][2] == p)
                return true;
        }


        for (int j = 0; j < 3; j++) {
            if (board[0][j] == p && board[1][j] == p && board[2][j] == p)
                return true;
        }


        if (board[0][0] == p && board[1][1] == p && board[2][2] == p)
            return true;

        if (board[0][2] == p && board[1][1] == p && board[2][0] == p)
            return true;

        return false;
    }
}

/*
output:
=== Tic Tac Toe Game ===
-------------
|   |   |   |
-------------
|   |   |   |
-------------
|   |   |   |
-------------
Player X, enter row and column (0-2):
0
1
-------------
|   | X |   |
-------------
|   |   |   |
-------------
|   |   |   |
-------------
Player O, enter row and column (0-2):
0
0
-------------
| O | X |   |
-------------
|   |   |   |
-------------
|   |   |   |
-------------
Player X, enter row and column (0-2):

 */
