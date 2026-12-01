package TicTacToe;

import TicTacToe.Grid.Grid;
import TicTacToe.Grid.Square;
import TicTacToe.Player.Player;
import TicTacToe.observers.TicTacToeListener;

import java.util.ArrayList;
import java.util.List;

public class TicTacToe {

    private final Grid grid;
    private final List<TicTacToeListener> observers = new ArrayList<>();
    private final List<Player> players;

    public TicTacToe(Grid grid, List<Player> players){
        this.grid = grid;
        this.players = players;
    }

    public void addObserver(TicTacToeListener ticTacToeListener){
        observers.add(ticTacToeListener);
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
}
