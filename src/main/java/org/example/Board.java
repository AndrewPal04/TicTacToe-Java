package org.example;

import java.util.Random;

public class Board {
    private final int[][] board = new int[3][3];

    public void printCurrentBoard() {
        System.out.println("\n");
        System.out.println(printRow(0));
        System.out.println("---|---|---");
        System.out.println(printRow(1));
        System.out.println("---|---|---");
        System.out.println(printRow(2));
    }

    private String printRow(int row) {
        StringBuilder sb = new StringBuilder();
        for (int col = 0; col < 3; col++) {
            char c = board[row][col] == 1 ? 'X' : board[row][col] == 2 ? 'O' : ' ';
            sb.append(' ').append(c).append(' ');
            if (col < 2) sb.append('|');
        }
        return sb.toString();
    }

    public boolean placePiece(int position, String pieceType) {
        if (position < 1 || position > 9) return false;
        int row = (position - 1) / 3;
        int col = (position - 1) % 3;
        if (board[row][col] != 0) return false;
        board[row][col] = pieceType.equals("X") ? 1 : 2;
        return true;
    }

    public boolean placePieceRandomly(String pieceType) {
        if (isBoardFull()) return false;
        Random r = new Random();
        while (true) {
            int row = r.nextInt(3);
            int col = r.nextInt(3);
            if (board[row][col] == 0) {
                board[row][col] = pieceType.equals("X") ? 1 : 2;
                return true;
            }
        }
    }

    public boolean isBoardFull() {
        for (int[] rows : board) {
            for (int cell : rows) {
                if (cell == 0) return false;
            }
        }
        return true;
    }

    public int[][] getBoard() {
        return board;
    }
}
