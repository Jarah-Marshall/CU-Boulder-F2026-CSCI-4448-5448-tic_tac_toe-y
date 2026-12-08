package TicTacToe;

import TicTacToe.Player.Player;
import TicTacToe.observers.ConsoleObserver;
import TicTacToe.observers.TestObserver;
import TicTacToe.strategy.FixedMoveStrategy;
import TicTacToe.strategy.RiggedStrategy;
import org.junit.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.Assert.*;

public class TicTacToeTest {
    @Test
    public void testPlayerXGoingFirstWinsRiggedStrategy(){
        Player player1 = new Player(SymbolType.X, new RiggedStrategy());
        Player player2 = new Player(SymbolType.O, new RiggedStrategy());
        TestObserver testObserver = new TestObserver();
        ConsoleObserver consoleObserver = new ConsoleObserver();

        TicTacToe ticTacToe = TicTacToe.getNewBuilder()
                .addPlayersFromList(List.of(player1, player2))
                .addObserversFromList(List.of(testObserver, consoleObserver))
                .build();
        ticTacToe.play();

        assertEquals(Optional.of(SymbolType.X), testObserver.getAnnouncedWinner());
        assertFalse(testObserver.getAnnouncedTie());
        assertEquals(7, testObserver.getMoveCount());
    }

    @Test
    public void testGameResultingInATie(){
        List<Integer> playerXSquarePositions = List.of(1, 2, 6, 7, 9);
        List<Integer> playerOSquarePositions = List.of(3, 4, 5, 8);
        Player player1 = new Player(SymbolType.X, new FixedMoveStrategy(playerXSquarePositions));
        Player player2 = new Player(SymbolType.O, new FixedMoveStrategy(playerOSquarePositions));

        TestObserver testObserver = new TestObserver();
        ConsoleObserver consoleObserver = new ConsoleObserver();

        TicTacToe ticTacToe = TicTacToe.getNewBuilder()
                .addPlayersFromList(List.of(player1, player2))
                .addObserversFromList(List.of(testObserver, consoleObserver))
                .build();

        ticTacToe.play();
        assertEquals(Optional.empty(), testObserver.getAnnouncedWinner());
        assertTrue(testObserver.getAnnouncedTie());
        assertEquals(9, testObserver.getMoveCount());
    }

    @Test
    public void testGameResultingInLastPlacementWinning(){
        List<Integer> playerXSquarePositions = List.of(2, 6, 7, 8, 9);
        List<Integer> playerOSquarePositions = List.of(1, 3, 4, 5, 8);
        Player player1 = new Player(SymbolType.X, new FixedMoveStrategy(playerXSquarePositions));
        Player player2 = new Player(SymbolType.O, new FixedMoveStrategy(playerOSquarePositions));
        TestObserver testObserver = new TestObserver();
        ConsoleObserver consoleObserver = new ConsoleObserver();

        TicTacToe ticTacToe = TicTacToe.getNewBuilder()
                .addPlayersFromList(List.of(player1, player2))
                .addObserversFromList(List.of(testObserver, consoleObserver))
                .build();

        ticTacToe.play();
        assertEquals(Optional.of(SymbolType.X), testObserver.getAnnouncedWinner());
        assertFalse(testObserver.getAnnouncedTie());
        assertEquals(9, testObserver.getMoveCount());
    }
}
