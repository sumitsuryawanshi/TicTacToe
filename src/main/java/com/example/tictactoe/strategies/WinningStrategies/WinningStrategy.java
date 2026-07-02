package com.example.tictactoe.strategies.WinningStrategies;

import com.example.tictactoe.models.Board;
import com.example.tictactoe.models.Move;

public interface WinningStrategy {
    public boolean checkWinner(Board board, Move move);

    void handleUndo(Move move);
}
