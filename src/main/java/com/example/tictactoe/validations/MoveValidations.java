package com.example.tictactoe.validations;

import com.example.tictactoe.exceptions.CellAlreadyOccupiedException;
import com.example.tictactoe.exceptions.InvalidMoveException;
import com.example.tictactoe.models.Board;
import com.example.tictactoe.models.CellState;
import com.example.tictactoe.models.Move;

public class MoveValidations {

    public static boolean validate(Move move, Board board){
        int r=move.getCell().getR();
        int c=move.getCell().getC();
        if(r<0 || r>=board.getSize() || c<0 || c>=board.getSize()){
//            throw new InvalidMoveException("Invalid move");
            System.out.println("Invalid Move, Try again!");
            return false;
        }
        CellState cellState=board.getGrid().get(r).get(c).getCellState();
        if(cellState==CellState.FILLED){
            System.out.println("Cell already occupied, try with different cell!");
//            throw new CellAlreadyOccupiedException("Cell already occupied");
            return false;
        }
        return true;
    }
}
