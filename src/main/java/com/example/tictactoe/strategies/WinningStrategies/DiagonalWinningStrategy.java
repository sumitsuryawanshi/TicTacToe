package com.example.tictactoe.strategies.WinningStrategies;

import com.example.tictactoe.models.Board;
import com.example.tictactoe.models.Move;

public class DiagonalWinningStrategy implements WinningStrategy{
    @Override
    public boolean checkWinner(Board board, Move move) {
        return false;
    }

    @Override
    public void handleUndo(Move move) {

    }
}
