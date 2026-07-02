package com.example.tictactoe;

import com.example.tictactoe.controllers.GameController;
import com.example.tictactoe.models.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {

        Scanner scanner=new Scanner(System.in);
        int size=3;
//        Player controller should be done by using user controller and should return player object.
        Player player1=new HumanPlayer("Sumit", '$');
        Player player2=new BotPlayer("Botty",'B', BotDifficultyLevel.EASY);

        List<Player> players=new ArrayList<>();
        players.add(player1);
        players.add(player2);

        List<WinningStrategyType> winningStrategyTypes=new ArrayList<>();
        winningStrategyTypes.add(WinningStrategyType.ROW);
        winningStrategyTypes.add(WinningStrategyType.COLUMN);
        winningStrategyTypes.add(WinningStrategyType.DIAGONAL);
        winningStrategyTypes.add(WinningStrategyType.CORNER);

        GameController gameController=new GameController();
        Game game1=gameController.startGame(size,players,winningStrategyTypes);

//        gameController.displayBoard(game1);

        while(gameController.getGameStatus(game1).equals(GameStatus.IN_PROGRESS)){
//            Display the board
            gameController.displayBoard(game1);
//            Ask player to make the move
            gameController.makeMove(game1);

            gameController.displayBoard(game1);

            System.out.println("Do you want to undo? [Y/N]");
            String input=scanner.nextLine();
            if(input.equals("Y")){
                gameController.undo(game1);
            }
        }

        if(gameController.getGameStatus(game1).equals(GameStatus.WIN)){
            System.out.println(gameController.getWinner(game1)+ " has won");
        }else {
            System.out.println("Game is draw");
        }
    }
}
