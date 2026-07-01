package com.example.tictactoe.strategies.BotPlayingStrategies;

import com.example.tictactoe.models.Board;
import com.example.tictactoe.models.BotPlayer;
import com.example.tictactoe.models.Move;

public interface BotPlayingStrategy {
    public Move makeMove(Board board, BotPlayer botPlayer);
}
