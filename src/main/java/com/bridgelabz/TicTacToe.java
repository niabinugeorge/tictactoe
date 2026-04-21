import java.util.Random;

public class TicTacToe {

    // UC1: Board
    static char[][] board = new char[3][3];

    // Toss UC: Game state variables
    static boolean isHumanTurn;
    static char humanSymbol;
    static char computerSymbol;

    public static void main(String[] args) {

        initializeBoard();        // UC1
        tossAndAssignSymbols();   // Toss UC
        displayTossResult();      // Toss UC
        printBoard();             // UC1
    }

    // UC1: Initialize board
    static void initializeBoard() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                board[row][col] = '-';
            }
        }
    }

    // UC1: Print board
    static void printBoard() {
        System.out.println();
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                System.out.print(board[row][col] + " ");
            }
            System.out.println();
        }
    }

    // Toss UC: Random toss and symbol assignment
    static void tossAndAssignSymbols() {
        Random random = new Random();
        int toss = random.nextInt(2); // 0 or 1

        if (toss == 0) {
            isHumanTurn = true;
            humanSymbol = 'X';
            computerSymbol = 'O';
        } else {
            isHumanTurn = false;
            humanSymbol = 'O';
            computerSymbol = 'X';
        }
    }

    // Toss UC: Display result
    static void displayTossResult() {
        if (isHumanTurn) {
            System.out.println("You won the toss!");
        } else {
            System.out.println("Computer won the toss!");
        }

        System.out.println("Your symbol: " + humanSymbol);
        System.out.println("Computer symbol: " + computerSymbol);
    }
}