package org.example;

public class GameResolver {
    public enum GameState { IN_PROGRESS, X_WON, O_WON }

    public static GameState resolve(int[][] b) {
        for (int i = 0; i < 3; i++) {
            if (b[i][0] != 0 && b[i][0] == b[i][1] && b[i][1] == b[i][2]) return b[i][0] == 1 ? GameState.X_WON : GameState.O_WON;
            if (b[0][i] != 0 && b[0][i] == b[1][i] && b[1][i] == b[2][i]) return b[0][i] == 1 ? GameState.X_WON : GameState.O_WON;
        }
        if (b[0][0] != 0 && b[0][0] == b[1][1] && b[1][1] == b[2][2]) return b[0][0] == 1 ? GameState.X_WON : GameState.O_WON;
        if (b[0][2] != 0 && b[0][2] == b[1][1] && b[1][1] == b[2][0]) return b[0][2] == 1 ? GameState.X_WON : GameState.O_WON;
        return GameState.IN_PROGRESS;
    }
}
