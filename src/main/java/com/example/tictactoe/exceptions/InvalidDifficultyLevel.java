package com.example.tictactoe.exceptions;

public class InvalidDifficultyLevel extends RuntimeException{
    public InvalidDifficultyLevel(String message){
        super(message);
    }
}
