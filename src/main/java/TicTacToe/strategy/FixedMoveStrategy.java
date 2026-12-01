package TicTacToe.strategy;

import TicTacToe.Grid.Grid;
import TicTacToe.Grid.Square;

import java.util.List;
import TicTacToe.Grid.Grid;

public class FixedMoveStrategy implements IStrategy{
    private final List<Integer> squarePositions;
    private int indexPosition = 0;

    public FixedMoveStrategy(List<Integer> squarePositions){
        this.squarePositions = squarePositions;
    }

    @Override
    public Square doMove(Grid grid) {
       int squareToBePlaced = squarePositions.get(indexPosition);
       for(Square square: grid.getAvailableSquares()) {
           if (square.getPosition() == squareToBePlaced) {
               indexPosition++;
               return square;
           }
       }
       throw new IllegalStateException("Square " + squareToBePlaced + " Not Available");
    }
}
