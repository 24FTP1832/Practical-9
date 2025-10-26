package Practical9;

import java.util.Scanner;
import java.util.Random;

public class TicTacToeWithComputer {
    public static void main(String[] args) {
        char[][] board = new char[3][3];
        Scanner input = new Scanner(System.in);
        Random rand = new Random();

        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                board[i][j] = ' ';

        boolean playerTurn = true;
        int moves = 0;

        while (true) {
            printBoard(board);
            if (playerTurn) {
                System.out.println("Player's turn");
                int row, col;
                do {
                    System.out.print("Enter a row (0,1 or 2): ");
                    row = input.nextInt();
                    System.out.print("Enter a column (0,1 or 2): ");
                    col = input.nextInt();
                } while (board[row][col] != ' ');
                board[row][col] = 'X';
            } else {
                int row, col;
                do {
                    row = rand.nextInt(3);
                    col = rand.nextInt(3);
                } while (board[row][col] != ' ');
                board[row][col] = 'O';
                System.out.println("Computer played at (" + row + "," + col + ")");
            }

            moves++;
            if (checkWin(board, playerTurn ? 'X' : 'O')) {
                printBoard(board);
                System.out.println(playerTurn ? "Game ended, Player Win" : "Game ended, CPU Win");
                break;
            } else if (moves == 9) {
                printBoard(board);
                System.out.println("Game ended, Draw");
                break;
            }

            playerTurn = !playerTurn;
        }
    }

    public static void printBoard(char[][] board) {
        System.out.println("-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println("\n-------------");
        }
    }

    public static boolean checkWin(char[][] board, char symbol) {
        for (int i = 0; i < 3; i++)
            if ((board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol) ||
                (board[0][i] == symbol && board[1][i] == symbol && board[2][i] == symbol))
                return true;

        return (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol) ||
               (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol);
    }
}