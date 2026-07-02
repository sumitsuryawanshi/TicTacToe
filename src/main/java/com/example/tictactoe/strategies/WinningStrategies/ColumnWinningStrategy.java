package com.example.tictactoe.strategies.WinningStrategies;

import com.example.tictactoe.models.Board;
import com.example.tictactoe.models.Move;

import java.util.HashMap;

public class ColumnWinningStrategy implements WinningStrategy{
    HashMap<Integer,HashMap<Character,Integer>> colMap;
    public ColumnWinningStrategy(){
        colMap=new HashMap<>();
    }
    @Override
    public boolean checkWinner(Board board, Move move) {
        int col=move.getCell().getC();
        Character symbol=move.getPlayer().getSymbol().getSym();

        colMap.putIfAbsent(col,new HashMap<>());
        HashMap<Character, Integer> countMap=colMap.get(col);

        countMap.put(symbol, countMap.getOrDefault(symbol,0)+1);
        return countMap.get(symbol)==board.getSize();
    }

    @Override
    public void handleUndo(Move move) {
        int col=move.getCell().getC();
        Character symbol=move.getPlayer().getSymbol().getSym();

        if(colMap.containsKey(col)){
            HashMap<Character,Integer> countMap=colMap.get(col);
            if(countMap.containsKey(symbol)){
                countMap.put(symbol, countMap.get(symbol)-1);
            }
        }
    }
}
