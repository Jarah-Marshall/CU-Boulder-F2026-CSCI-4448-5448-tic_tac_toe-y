package TicTacToe;

import TicTacToe.Grid.Grid;
import TicTacToe.Grid.Square;
import TicTacToe.Player.Player;
import TicTacToe.observers.TicTacToeListener;


import java.util.ArrayList;
import java.util.List;

public class TicTacToe {

    private Grid grid;
    private List<TicTacToeListener> observers = new ArrayList<>();
    private List<Player> players = new ArrayList<>();

    private TicTacToe(){
    }

    private boolean playTurn(Player player){
        Square square = player.doMove(grid);
        square.placeSymbol(player.getSymbol());
        for(TicTacToeListener observer : observers){
            observer.moveMade(player, square);
        }
        if(grid.getWinner().isPresent()) {
            for (TicTacToeListener observer : observers) {
                observer.winnerDetermined(player);
            }
            return true;
        }
        if(grid.isFull()){
            for (TicTacToeListener observer : observers) {
                observer.tieDetermined();
            }
            return true;
        }
        return false;
    }

    public void play(){
        int turnCounter = 0;
        boolean gameOver = false;
        while(!gameOver){
            Player currentPlayer = players.get(turnCounter % players.size());
            gameOver = playTurn(currentPlayer);
            turnCounter++;
        }
    }

    public static Builder getNewBuilder(){
        return new Builder();
    }


    public static class Builder {
        private final TicTacToe game = new TicTacToe();
        private final Grid grid = new Grid();
        private final List<TicTacToeListener> observers = new ArrayList<>();
        private final List<Player> players = new ArrayList<>();
        private final int NUM_PLAYERS = 2;

        public Builder addPlayer(Player player){
            players.add(player);
            return this;
        }

        public Builder addPlayersFromList(List<Player> playerList){
            for (Player player : playerList) {
                addPlayer(player);
            }
            return this;
        }

        public Builder addObserver(TicTacToeListener ticTacToeListener){
                observers.add(ticTacToeListener);
                return this;
        }


        public TicTacToe build(){
            game.observers = observers;
            game.players = players;
            game.grid = grid;

            return game;
        }

    }
}
