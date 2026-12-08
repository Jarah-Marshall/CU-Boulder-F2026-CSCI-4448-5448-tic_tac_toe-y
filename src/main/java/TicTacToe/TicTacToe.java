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
    private int currentPlayerIndex;
    private boolean gameOver;

    private TicTacToe(){
    }

    private void playTurn(Player player){
        Square square = player.doMove(grid);
        completeMove(player, square);
    }

    private void completeMove(Player player, Square square){
        if(square == null || !grid.getAvailableSquares().contains(square)){
            throw new IllegalStateException("The selected square is not available");
        }
        square.placeSymbol(player.getSymbol());
        boolean hasWinner = grid.getWinner().isPresent();
        boolean isTie = !hasWinner && grid.isFull();
        gameOver = hasWinner || isTie;
        if(!gameOver){
            currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
        }
        for(TicTacToeListener observer : observers){
            observer.moveMade(player, square);
        }
        if(hasWinner) {
            for (TicTacToeListener observer : observers) {
                observer.winnerDetermined(player);
            }
        }
        else if(isTie){
            for (TicTacToeListener observer : observers) {
                observer.tieDetermined();
            }
        }
    }

    public void play(){
        while(!gameOver){
            playTurn(getCurrentPlayer());
        }
    }

    public boolean makeMove(int position){
        if(gameOver){
            return false;
        }
        for(Square square : grid.getAvailableSquares()){
            if(square.getPosition() == position){
                completeMove(getCurrentPlayer(), square);
                return true;
            }
        }
        return false;
    }

    public Player getCurrentPlayer(){
        return players.get(currentPlayerIndex);
    }

    public boolean isGameOver(){
        return gameOver;
    }

    public void addObserver(TicTacToeListener observer){
        observers.add(observer);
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

        public Builder addObserversFromList(List<TicTacToeListener> listeners){
            for (TicTacToeListener listener : listeners) {
                addObserver(listener);
            }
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
