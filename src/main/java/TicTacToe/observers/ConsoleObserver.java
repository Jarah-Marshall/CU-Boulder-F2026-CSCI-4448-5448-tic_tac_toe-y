package TicTacToe.observers;

import TicTacToe.Grid.Square;
import TicTacToe.Player.Player;

public class ConsoleObserver implements TicTacToeListener{
    @Override
    public void moveMade(Player player, Square square) {
        System.out.println("Player " + player.getSymbol() + " chose square " + square.getPosition());
    }

    @Override
    public void winnerDetermined(Player player) {
        System.out.println("Player " + player.getSymbol() + " wins!!");
    }

    @Override
    public void tieDetermined() {
        System.out.println("The grid is filled up, resulting in a tie!");
    }
}
