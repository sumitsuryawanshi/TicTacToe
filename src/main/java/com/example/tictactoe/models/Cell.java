package com.example.tictactoe.models;

import lombok.Data;

@Data
public class Cell {
    private int r;
    private int c;
    private CellState cellState;
    private Symbol symbol;

    public Cell(int r, int c) {
        this.r = r;
        this.c = c;
        this.cellState = CellState.EMPTY;
    }

    public void display() {
        if(cellState.equals(CellState.EMPTY)){
            System.out.print("| - |");
        }else {
            System.out.print("| "+symbol.getSym()+" |");
        }
    }
}
