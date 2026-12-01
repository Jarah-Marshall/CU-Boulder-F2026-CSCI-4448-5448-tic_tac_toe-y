package TicTacToe;

import TicTacToe.Grid.Grid;
import TicTacToe.Player.Player;
import TicTacToe.observers.TestObserver;
import TicTacToe.observers.TicTacToeListener;
import TicTacToe.strategy.FixedMoveStrategy;
import TicTacToe.strategy.IStrategy;
import TicTacToe.strategy.RiggedStrategy;
import org.junit.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class TicTacToeTest {
    @Test
    public void testPlayerXGoingFirstWinsRiggedStrategy(){
        Grid grid = new Grid();
        Player player1 = new Player(SymbolType.X, new RiggedStrategy());
        Player player2 = new Player(SymbolType.O, new RiggedStrategy());
        TicTacToe ticTacToe = new TicTacToe(grid, List.of(player1, player2));
        TestObserver testObserver = new TestObserver();
        ticTacToe.addObserver(testObserver);
        ticTacToe.play();
        assertEquals(Optional.of(SymbolType.X), testObserver.getAnnouncedWinner());
        assertFalse(testObserver.getAnnouncedTie());
        assertEquals(7, testObserver.getMoveCount());
    }

    @Test
    public void testGameResultingInATie(){
        List<Integer> playerXSquarePositions = List.of(1, 2, 6, 7, 9);
        List<Integer> playerOSquarePositions = List.of(3, 4, 5, 8);
        Grid grid = new Grid();
        Player player1 = new Player(SymbolType.X, new FixedMoveStrategy(playerXSquarePositions));
        Player player2 = new Player(SymbolType.O, new FixedMoveStrategy(playerOSquarePositions));
        TicTacToe ticTacToe = new TicTacToe(grid, List.of(player1, player2));
        TestObserver testObserver = new TestObserver();
        ticTacToe.addObserver(testObserver);
        ticTacToe.play();
        assertEquals(Optional.empty(), testObserver.getAnnouncedWinner());
        assertTrue(testObserver.getAnnouncedTie());
        assertEquals(9, testObserver.getMoveCount());
    }

    @Test
    public void testGameResultingInLastPlacementWinning(){
        List<Integer> playerXSquarePositions = List.of(2, 6, 7, 8, 9);
        List<Integer> playerOSquarePositions = List.of(1, 3, 4, 5, 8);
        Grid grid = new Grid();
        Player player1 = new Player(SymbolType.X, new FixedMoveStrategy(playerXSquarePositions));
        Player player2 = new Player(SymbolType.O, new FixedMoveStrategy(playerOSquarePositions));
        TicTacToe ticTacToe = new TicTacToe(grid, List.of(player1, player2));
        TestObserver testObserver = new TestObserver();
        ticTacToe.addObserver(testObserver);
        ticTacToe.play();
        assertEquals(Optional.of(SymbolType.X), testObserver.getAnnouncedWinner());
        assertFalse(testObserver.getAnnouncedTie());
        assertEquals(9, testObserver.getMoveCount());
    }
}
