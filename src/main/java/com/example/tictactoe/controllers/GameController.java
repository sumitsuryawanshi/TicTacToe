package com.example.tictactoe.controllers;

import com.example.tictactoe.models.Game;
import com.example.tictactoe.models.GameStatus;
import com.example.tictactoe.models.Player;
import com.example.tictactoe.models.WinningStrategyType;

import java.util.List;

public class GameController {
//    APIs
//    Return gameId
    public Game startGame(int size, List<Player> players, List<WinningStrategyType> types){
        return Game.
                getBuilder().
                setSize(size).
                setPlayers(players).
                setWinningStrategyTypes(types).
                build();
    }

    public void displayBoard(Game game) {
        game.getBoard().display();
    }

    public GameStatus getGameStatus(Game game) {
        return game.getGameStatus();
    }

    public void makeMove(Game game) {
        game.makeMove();
    }

    public Player getWinner(Game game) {
        return game.getWinner();
    }

    public void undo(Game game) {
        game.undo();
    }
}
