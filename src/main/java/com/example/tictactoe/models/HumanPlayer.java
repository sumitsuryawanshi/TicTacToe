package com.example.tictactoe.models;

import com.example.tictactoe.validations.MoveValidations;

import java.util.Scanner;

public class HumanPlayer extends Player{

    Scanner scanner=new Scanner(System.in);

    public HumanPlayer(String name, Character c) {
        super(name, new Symbol(c), PlayerType.HUMAN);
    }

    @Override
    public Move makeMove(Board board) {
//        Take the input from the user with scanner, create a move, validate the move and return it.
        Move move=null;
        do{
            System.out.println("It's "+getName()+" 's turn : Please enter the row and column");
            int row=scanner.nextInt();
            int col=scanner.nextInt();
//        Create a move
            move=new Move(new Cell(row,col),this);
//        Validate the move.
        }while(!MoveValidations.validate(move,board));
        return move;
    }
}
