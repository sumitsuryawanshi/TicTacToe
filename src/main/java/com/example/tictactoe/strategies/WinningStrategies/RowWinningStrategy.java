package com.example.tictactoe.strategies.WinningStrategies;

import com.example.tictactoe.models.Board;
import com.example.tictactoe.models.Move;

import java.util.HashMap;

public class RowWinningStrategy implements WinningStrategy{
    HashMap<Integer, HashMap<Character,Integer>> rowMap;

    public RowWinningStrategy() {
        rowMap=new HashMap<>();
    }

    @Override
    public boolean checkWinner(Board board, Move move) {
//        we need the row  to update hashmap
        int row=move.getCell().getR();
        Character symbol=move.getPlayer().getSymbol().getSym();

        rowMap.putIfAbsent(row,new HashMap<>());
        HashMap<Character,Integer> countMap=rowMap.get(row);

        countMap.put(symbol, countMap.getOrDefault(symbol,0)+1);
        return countMap.get(symbol)==board.getSize();
    }

    @Override
    public void handleUndo(Move move) {
        int row=move.getCell().getR();
        Character symbol=move.getPlayer().getSymbol().getSym();

        if(rowMap.containsKey(row)){
            HashMap<Character,Integer> countMap=rowMap.get(row);
            if(countMap.containsKey(symbol)){
                countMap.put(symbol, countMap.get(symbol)-1);
            }
        }
    }
}
