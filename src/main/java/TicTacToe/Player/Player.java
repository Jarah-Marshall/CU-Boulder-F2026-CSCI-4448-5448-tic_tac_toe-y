package TicTacToe.Player;

import TicTacToe.Grid.Square;
import TicTacToe.Grid.Grid;
import TicTacToe.SymbolType;
import TicTacToe.strategy.IStrategy;

public class Player {

    private final SymbolType symbolType;
    private final IStrategy strategy;

    public Player(SymbolType symbolType){
        this(symbolType, null);
    }

    public Player(SymbolType symbolType, IStrategy strategy){
        this.symbolType = symbolType;
        this.strategy = strategy;
    }

    public SymbolType getSymbol(){
        return symbolType;
    }

    public Square doMove(Grid grid){
        if(strategy == null){
            throw new IllegalStateException("A move must be supplied for a human player");
        }
        return this.strategy.doMove(grid);
    }
}
