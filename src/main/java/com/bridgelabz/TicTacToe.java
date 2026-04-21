import java.util.Random;
import java.util.Scanner;

public class TicTacToe {

    // UC1: Board
    static char[][] board = new char[3][3];

    // UC2: Toss variables
    static boolean isHumanTurn;
    static char humanSymbol;
    static char computerSymbol;

    // UC3: Scanner for input
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        initializeBoard();        // UC1
        tossAndAssignSymbols();   // UC2
        displayTossResult();      // UC2
        printBoard();             // UC1

        int slot = getUserSlot(); // UC3
        System.out.println("Slot entered: " + slot);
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

    // UC2: Toss logic
    static void tossAndAssignSymbols() {
        Random random = new Random();
        int toss = random.nextInt(2);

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

    // UC2: Display toss result
    static void displayTossResult() {
        if (isHumanTurn) {
            System.out.println("You won the toss!");
        } else {
            System.out.println("Computer won the toss!");
        }

        System.out.println("Your symbol: " + humanSymbol);
        System.out.println("Computer symbol: " + computerSymbol);
    }

    // UC3: Get user slot
    static int getUserSlot() {
        System.out.println("Enter a slot number (1-9): ");
        int slot = scanner.nextInt();
        return slot;
    }
}