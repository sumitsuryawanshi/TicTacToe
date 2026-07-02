package com.example.tictactoe.strategies.WinningStrategies;

import com.example.tictactoe.models.Board;
import com.example.tictactoe.models.Move;

import java.util.HashMap;

public class DiagonalWinningStrategy implements WinningStrategy{

    private final HashMap<Character,Integer> mainDigonal=new HashMap<>();
    private final HashMap<Character,Integer> antiDiagonal=new HashMap<>();
    private final int boardSize;

    public DiagonalWinningStrategy(int boardSize) {
        this.boardSize = boardSize;
    }

    @Override
    public boolean checkWinner(Board board, Move move) {
        int row=move.getCell().getR();
        int col=move.getCell().getC();
        Character symbol=move.getPlayer().getSymbol().getSym();

        boolean wonOnMain=false;
        boolean wonOnAnti=false;

//        Check the main diagonal
        if(row==col){
            mainDigonal.put(symbol,mainDigonal.getOrDefault(symbol,0)+1);
            wonOnMain= mainDigonal.get(symbol)==boardSize;
        }
//        Check the anti-diagonal
        if(row+col==boardSize-1){
            antiDiagonal.put(symbol, antiDiagonal.getOrDefault(symbol,0)+1);
            wonOnAnti= antiDiagonal.get(symbol)==boardSize;
        }
        return wonOnMain||wonOnAnti;
    }

    @Override
    public void handleUndo(Move move) {
        int row=move.getCell().getR();
        int col=move.getCell().getC();
        Character symbol=move.getPlayer().getSymbol().getSym();

        if(row==col && mainDigonal.containsKey(symbol)){
            mainDigonal.put(symbol, mainDigonal.get(symbol)-1);
        }

        if(row+col == boardSize-1 && antiDiagonal.containsKey(symbol)){
            antiDiagonal.put(symbol, antiDiagonal.get(symbol)-1);
        }
    }
}
