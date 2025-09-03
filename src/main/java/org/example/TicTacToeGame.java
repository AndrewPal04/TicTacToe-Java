package org.example;

import java.util.Scanner;

public class TicTacToeGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Board board = new Board();
        board.printCurrentBoard();
        while (true) {
            System.out.println("Enter position for X (1-9):");
            int pos = scanner.nextInt();
            while (!board.placePiece(pos, "X")) {
                System.out.println("Invalid or taken. Enter position for X (1-9):");
                pos = scanner.nextInt();
            }
            GameResolver.GameState state = GameResolver.resolve(board.getBoard());
            board.printCurrentBoard();
            if (state == GameResolver.GameState.X_WON) {
                System.out.println("Game over! X won");
                break;
            }
            if (board.isBoardFull()) {
                System.out.println("Game over! It's a draw.");
                break;
            }
            board.placePieceRandomly("O");
            state = GameResolver.resolve(board.getBoard());
            board.printCurrentBoard();
            if (state == GameResolver.GameState.O_WON) {
                System.out.println("Game over! O won");
                break;
            }
            if (board.isBoardFull()) {
                System.out.println("Game over! It's a draw.");
                break;
            }
        }
        scanner.close();
    }
}
