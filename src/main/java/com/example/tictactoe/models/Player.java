package com.example.tictactoe.models;

import lombok.Data;

@Data
public abstract class Player {
    private String name;
    private Symbol symbol;
    private PlayerType playerType;

    public Player(String name, Symbol symbol, PlayerType playerType) {
        this.name = name;
        this.symbol = symbol;
        this.playerType = playerType;
    }

    public abstract Move makeMove(Board board);
}
