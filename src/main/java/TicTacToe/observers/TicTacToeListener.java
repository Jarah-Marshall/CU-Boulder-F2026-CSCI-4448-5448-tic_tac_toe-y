package TicTacToe.observers;

import TicTacToe.Grid.Square;
import TicTacToe.Player.Player;

public interface TicTacToeListener {
    void moveMade(Player player, Square square);
    void winnerDetermined(Player player);
    void tieDetermined();
}
