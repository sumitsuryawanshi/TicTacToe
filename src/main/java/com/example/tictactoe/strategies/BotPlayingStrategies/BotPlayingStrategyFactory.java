package com.example.tictactoe.strategies.BotPlayingStrategies;

import com.example.tictactoe.exceptions.InvalidDifficultyLevel;
import com.example.tictactoe.models.BotDifficultyLevel;

public class BotPlayingStrategyFactory {
    public static BotPlayingStrategy getStrategy(BotDifficultyLevel botDifficultyLevel){
        if(botDifficultyLevel.equals(BotDifficultyLevel.EASY)){
            return new EasyBotPlayingStrategy();
        }else {
            throw new InvalidDifficultyLevel("Invalid difficulty level");
        }
    }
}
