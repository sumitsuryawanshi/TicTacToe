package com.example.tictactoe.models;

import com.example.tictactoe.strategies.BotPlayingStrategies.BotPlayingStrategy;
import com.example.tictactoe.strategies.BotPlayingStrategies.BotPlayingStrategyFactory;
import lombok.Data;

@Data
public class BotPlayer extends Player{

    private BotDifficultyLevel botDifficultyLevel;

    public BotPlayer(String name, Character c, BotDifficultyLevel botDifficultyLevel) {
        super(name, new Symbol(c), PlayerType.BOT);
        this.botDifficultyLevel = botDifficultyLevel;
    }

    @Override
    public Move makeMove(Board board) {
        System.out.println("It's "+getName()+" 's turn.");
//      Based on the bot difficulty level we should get the bot playing strategy using a simple factory.
        BotPlayingStrategy strategy =BotPlayingStrategyFactory.getStrategy(botDifficultyLevel);
//      Get the move from the strategy,
        return strategy.makeMove(board,this);
    }
}
