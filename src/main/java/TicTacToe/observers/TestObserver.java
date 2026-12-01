package TicTacToe.observers;

import TicTacToe.Grid.Square;
import TicTacToe.Player.Player;
import TicTacToe.SymbolType;

import java.util.Optional;

public class TestObserver implements TicTacToeListener{
    private int moveCounter = 0;
    private SymbolType announcedWinner;
    private boolean announcedTie;

    @Override
    public void moveMade(Player player, Square square) {
        moveCounter++;
    }

    @Override
    public void winnerDetermined(Player player) {
        announcedWinner = player.getSymbol();
    }

    @Override
    public void tieDetermined() {
        announcedTie = true;
    }

    public int getMoveCount(){
        return moveCounter;
    }

    public Optional<SymbolType> getAnnouncedWinner(){
        return Optional.ofNullable(announcedWinner);
    }

    public boolean getAnnouncedTie(){
        return announcedTie;
    }
}
