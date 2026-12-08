package TicTacToe;

import TicTacToe.Player.Player;
import TicTacToe.observers.TestObserver;
import TicTacToe.strategy.FixedMoveStrategy;
import org.junit.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.Assert.*;

public class InteractiveGameTest {
    @Test
    public void manualMovesAlternateAndRejectInvalidSquares(){
        TestObserver observer = new TestObserver();
        TicTacToe game = TicTacToe.getNewBuilder()
                .addPlayer(new Player(SymbolType.X))
                .addPlayer(new Player(SymbolType.O))
                .addObserver(observer)
                .build();

        assertFalse(game.makeMove(0));
        assertFalse(game.makeMove(10));
        assertEquals(SymbolType.X, game.getCurrentPlayer().getSymbol());
        assertTrue(game.makeMove(1));
        assertFalse(game.makeMove(1));
        assertEquals(SymbolType.O, game.getCurrentPlayer().getSymbol());
        assertTrue(game.makeMove(4));
        assertEquals(2, observer.getMoveCount());
    }

    @Test
    public void manualGameStopsAfterWinnerAndNotifiesObservers(){
        TestObserver observer = new TestObserver();
        TicTacToe game = TicTacToe.getNewBuilder()
                .addPlayer(new Player(SymbolType.X))
                .addPlayer(new Player(SymbolType.O))
                .addObserver(observer)
                .build();

        assertTrue(game.makeMove(1));
        assertTrue(game.makeMove(4));
        assertTrue(game.makeMove(2));
        assertTrue(game.makeMove(5));
        assertTrue(game.makeMove(3));
        assertFalse(game.makeMove(9));

        assertTrue(game.isGameOver());
        assertEquals(Optional.of(SymbolType.X), observer.getAnnouncedWinner());
        assertFalse(observer.getAnnouncedTie());
        assertEquals(5, observer.getMoveCount());
    }

    @Test
    public void manualGameCanEndInTie(){
        TicTacToe game = TicTacToe.getNewBuilder()
                .addPlayer(new Player(SymbolType.X))
                .addPlayer(new Player(SymbolType.O))
                .build();
        TestObserver observer = new TestObserver();
        game.addObserver(observer);
        List<Integer> positions = List.of(1, 2, 3, 5, 4, 6, 8, 7, 9);

        for(int position : positions){
            assertTrue(game.makeMove(position));
        }

        assertTrue(game.isGameOver());
        assertEquals(Optional.empty(), observer.getAnnouncedWinner());
        assertTrue(observer.getAnnouncedTie());
        assertEquals(9, observer.getMoveCount());
    }

    @Test
    public void strategyPlayContinuesAfterManualMove(){
        Player playerX = new Player(SymbolType.X, new FixedMoveStrategy(List.of(2, 3)));
        Player playerO = new Player(SymbolType.O, new FixedMoveStrategy(List.of(4, 5)));
        TestObserver observer = new TestObserver();
        TicTacToe game = TicTacToe.getNewBuilder()
                .addPlayersFromList(List.of(playerX, playerO))
                .addObserver(observer)
                .build();

        assertTrue(game.makeMove(1));
        game.play();

        assertEquals(Optional.of(SymbolType.X), observer.getAnnouncedWinner());
        assertEquals(5, observer.getMoveCount());
    }
}
