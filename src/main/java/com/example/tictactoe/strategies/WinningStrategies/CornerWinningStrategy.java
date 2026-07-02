package com.example.tictactoe.strategies.WinningStrategies;

import com.example.tictactoe.models.Board;
import com.example.tictactoe.models.Move;

import java.util.HashMap;

public class CornerWinningStrategy implements WinningStrategy{

    private final HashMap<Character,Integer> cornerCount=new HashMap<>();
    private final int boardSize;

    public CornerWinningStrategy(int boardSize){
        this.boardSize=boardSize;
    }

    private boolean isCorner(int row, int col){
        return (row==0 && col==0) || (row==0 && col==boardSize-1) || (row==boardSize-1 && col==0) || (row==boardSize-1 && col==boardSize-1);
    }

    @Override
    public boolean checkWinner(Board board, Move move) {
        int row=move.getCell().getR();
        int col=move.getCell().getC();
        Character symbol=move.getPlayer().getSymbol().getSym();

        if(isCorner(row,col)){
            cornerCount.put(symbol,cornerCount.getOrDefault(symbol,0)+1);
            return cornerCount.get(symbol)==4;
        }
        return false;
    }

    @Override
    public void handleUndo(Move move) {
        int row=move.getCell().getR();
        int col=move.getCell().getC();
        Character symbol=move.getPlayer().getSymbol().getSym();

        if(isCorner(row,col) && cornerCount.containsKey(symbol)){
            cornerCount.put(symbol,cornerCount.get(symbol)-1);
            if(cornerCount.get(symbol)==0){
                cornerCount.remove(symbol);
            }
        }
    }
}
