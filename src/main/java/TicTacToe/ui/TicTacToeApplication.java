package TicTacToe.ui;

import TicTacToe.SymbolType;
import TicTacToe.TicTacToe;
import TicTacToe.Player.Player;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

//TicTacToe Application and Panel were generated using IntelliJ's Junie with the default model.
//The supplied prompt was: This is a tic tac toe game. Implement a java2d user interface where the user
// can click on a square on their turn and place their symbol

public final class TicTacToeApplication {
    private TicTacToeApplication(){
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(TicTacToeApplication::showGame);
    }

    private static void showGame(){
        TicTacToe game = TicTacToe.getNewBuilder()
                .addPlayer(new Player(SymbolType.X))
                .addPlayer(new Player(SymbolType.O))
                .build();
        JFrame frame = new JFrame("Tic Tac Toe");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(new TicTacToePanel(game));
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
