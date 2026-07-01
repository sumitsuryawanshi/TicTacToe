package com.example.tictactoe.exceptions;

public class CellAlreadyOccupiedException extends RuntimeException{
    public CellAlreadyOccupiedException(String message){
        super(message);
    }
}
