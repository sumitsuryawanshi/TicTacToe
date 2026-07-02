package com.example.tictactoe.models;

import com.example.tictactoe.exceptions.InvalidWinningStrategy;
import com.example.tictactoe.strategies.WinningStrategies.ColumnWinningStrategy;
import com.example.tictactoe.strategies.WinningStrategies.DiagonalWinningStrategy;
import com.example.tictactoe.strategies.WinningStrategies.RowWinningStrategy;
import com.example.tictactoe.strategies.WinningStrategies.WinningStrategy;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class Game {
    private Board board;
    private List<Player> players;
    private List<Move> movesHistory;
    private GameStatus gameStatus;
    private int nextPlayerIndex;
    private List<WinningStrategy> winingStrategies;
    private Player winner;

    private Game(Builder builder){
//        Validate size and players.
        this.board=new Board(builder.size);
//        Validate all symbols of the players are unique.
        this.players=builder.players;
        this.movesHistory=new ArrayList<>();
        this.gameStatus=GameStatus.IN_PROGRESS;
        this.nextPlayerIndex=0;
        this.winingStrategies=new ArrayList<>();
        for(WinningStrategyType type: builder.getWinningStrategyTypes()){
            if(type==WinningStrategyType.ROW){
                this.winingStrategies.add(new RowWinningStrategy());
            } else if (type==WinningStrategyType.COLUMN) {
                this.winingStrategies.add(new ColumnWinningStrategy());
            } else if (type==WinningStrategyType.DIAGONAL) {
                this.winingStrategies.add(new DiagonalWinningStrategy());
            }else if(type==WinningStrategyType.CORNER){
                this.winingStrategies.add(new ColumnWinningStrategy());
            }else{
                throw new InvalidWinningStrategy("Invalid winning strategy");
            }
        }
        this.winner=null;
    }

    public static Builder getBuilder(){
        return new Builder();
    }

    public void makeMove() {
//        Fetch the current player
        Player currentPlayer= players.get(nextPlayerIndex);
//        Ask the player to make the move
        Move move=currentPlayer.makeMove(board);
//        Update the board with the move received from the player
        Cell cell=move.getCell();
        board.getGrid().get(cell.getR()).get(cell.getC()).setCellState(CellState.FILLED);
        board.getGrid().get(cell.getR()).get(cell.getC()).setSymbol(currentPlayer.getSymbol());
//        Roll to the next player
        nextPlayerIndex++;
        nextPlayerIndex%=players.size();
//        Update the move history
        movesHistory.add(move);
//        Check the status and update the winner.
        for(WinningStrategy winningStrategy:winingStrategies){
            if(winningStrategy.checkWinner(board,move)){
                setGameStatus(GameStatus.WIN);
                setWinner(currentPlayer);
                return;
            }
        }
        if (movesHistory.size()==board.getSize()* board.getSize()){
            setGameStatus(GameStatus.DRAW);
        }
    }

    public void undo() {
//        Remove and get the last move from the move history.
        Move lastMove=movesHistory.getLast();
        movesHistory.removeLast();
//        Update the board-> remove the move from the board.
        Cell cell=lastMove.getCell();
        board.getGrid().get(cell.getR()).get(cell.getC()).setCellState(CellState.EMPTY);
        board.getGrid().get(cell.getR()).get(cell.getC()).setSymbol(null);
//        Update the status
        setGameStatus(GameStatus.IN_PROGRESS);
        setWinner(null);

//        Update the player index.
        nextPlayerIndex--;
        nextPlayerIndex%= board.getSize();

//        Winning strategy mapCount.
        for(WinningStrategy winningStrategy :winingStrategies){
            winningStrategy.handleUndo(lastMove);
        }

    }

    public static class Builder{
        private int size;
        private List<Player> players;
        private List<WinningStrategyType> winningStrategyTypes;

        public int getSize() {
            return size;
        }

        public Builder setSize(int size) {
            this.size = size;
            return this;
        }

        public List<Player> getPlayers() {
            return players;
        }

        public Builder setPlayers(List<Player> players) {
            this.players = players;
            return this;
        }

        public List<WinningStrategyType> getWinningStrategyTypes() {
            return winningStrategyTypes;
        }

        public Builder setWinningStrategyTypes(List<WinningStrategyType> winningStrategyTypes) {
            this.winningStrategyTypes = winningStrategyTypes;
            return this;
        }

        public Game build(){
            return new Game(this);
        }
    }
}
